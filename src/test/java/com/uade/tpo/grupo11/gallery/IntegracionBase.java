package com.uade.tpo.grupo11.gallery;

import com.jayway.jsonpath.JsonPath;
import com.uade.tpo.grupo11.gallery.entities.Obra;
import com.uade.tpo.grupo11.gallery.entities.PerfilArtista;
import com.uade.tpo.grupo11.gallery.entities.TamanioLienzo;
import com.uade.tpo.grupo11.gallery.entities.Usuario;
import com.uade.tpo.grupo11.gallery.entities.Variante;
import com.uade.tpo.grupo11.gallery.entities.enums.Rol;
import com.uade.tpo.grupo11.gallery.repositories.ObraRepository;
import com.uade.tpo.grupo11.gallery.repositories.PerfilArtistaRepository;
import com.uade.tpo.grupo11.gallery.repositories.TamanioLienzoRepository;
import com.uade.tpo.grupo11.gallery.repositories.UsuarioRepository;
import com.uade.tpo.grupo11.gallery.repositories.VarianteRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.List;
import java.util.ArrayList;

// Base de los tests: la aplicacion completa contra un PostgreSQL real, llamada por HTTP (MockMvc) con tokens reales.
// Cada test crea sus propios usuarios y obras con nombres unicos, asi que no hace falta limpiar la base entre tests.
@SpringBootTest
@AutoConfigureMockMvc
@Import(ContenedorPostgres.class)
abstract class IntegracionBase {

    // Quien hace los pedidos: su mail, su token y su id.
    record Cuenta(String email, String token, Long id) {
    }

    @Autowired
    protected MockMvc mvc;
    @Autowired
    protected UsuarioRepository usuarios;
    @Autowired
    protected PerfilArtistaRepository artistas;
    @Autowired
    protected ObraRepository obras;
    @Autowired
    protected VarianteRepository variantes;
    @Autowired
    protected TamanioLienzoRepository tamanios;

    // ---- Cuentas ----

    protected Cuenta cliente() throws Exception {
        String email = "t" + UUID.randomUUID().toString().replace("-", "") + "@test.local";
        String cuerpo = enviar(HttpMethod.POST, "/api/v1/auth/register", null, """
                {"nombre_usuario":"%s","contrasenia_usuario":"Clave123!","nombre_persona":"Test","apellido_persona":"Test",
                 "email_usuario":"%s"}""".formatted(email.substring(0, 20), email))
                .andReturn().getResponse().getContentAsString();
        String token = JsonPath.read(cuerpo, "$.access_token");
        return new Cuenta(email, token, usuarios.findByEmail(email).orElseThrow().getId());
    }

    // Un cliente que ademas crea su perfil de artista (pasa a ARTISTA_CLIENTE).
    protected Cuenta artista() throws Exception {
        Cuenta cuenta = cliente();
        enviar(HttpMethod.POST, "/api/usuarios/me/perfil-artista", cuenta,
                "{\"nombre_artistico\":\"Artista " + UUID.randomUUID() + "\",\"acepta_encargos\":true}")
                .andReturn();
        return cuenta;
    }

    protected Cuenta admin() throws Exception {
        Cuenta cuenta = cliente();
        Usuario usuario = usuarios.findById(cuenta.id()).orElseThrow();
        usuario.setRol_usuario(Rol.ADMIN);
        usuarios.save(usuario);
        return cuenta;
    }

    // ---- Datos de prueba, creados directo en la base ----

    protected PerfilArtista perfilDe(Cuenta artista) {
        return artistas.findByUsuarioId(artista.id()).orElseThrow();
    }

    protected TamanioLienzo tamanio() {
        TamanioLienzo t = new TamanioLienzo();
        t.setNombre_tamanio("T" + UUID.randomUUID().toString().substring(0, 8));
        t.setAncho_lienzo(30.0);
        t.setLargo_lienzo(40.0);
        return tamanios.save(t);
    }

    protected Obra obra(PerfilArtista artista) {
        return obras.save(Obra.builder()
                .nombre_obra("Obra " + UUID.randomUUID())
                .descripcion_obra("Descripcion")
                .en_venta(true)
                .artista(artista)
                .build());
    }

    protected Variante variante(Obra obra, String precio, int stock, Integer descuento, LocalDate descuentoHasta) {
        return variantes.save(Variante.builder()
                .obra(obra)
                .tamanio(tamanio())
                .precio_variante(new BigDecimal(precio))
                .stock_variante(stock)
                .porcentaje_descuento(descuento)
                .descuento_hasta(descuentoHasta)
                .build());
    }

    protected Variante variante(PerfilArtista artista, String precio, int stock) {
        return variante(obra(artista), precio, stock, null, null);
    }

    protected void alCarrito(Cuenta cliente, Variante variante, int cantidad) throws Exception {
        String carrito = enviar(HttpMethod.GET, "/api/carritos/me", cliente, null).andReturn().getResponse().getContentAsString();
        Number carritoId = JsonPath.read(carrito, "$.id");
        enviar(HttpMethod.POST, "/api/items-carrito", cliente,
                "{\"carrito_id\":%d,\"variante_id\":%d,\"cantidad\":%d}".formatted(carritoId.longValue(), variante.getId(), cantidad));
    }

    // ---- Pedidos HTTP ----

    protected ResultActions enviar(HttpMethod metodo, String url, Cuenta cuenta, String json) throws Exception {
        MockHttpServletRequestBuilder pedido = MockMvcRequestBuilders.request(metodo, url);
        if (cuenta != null) {
            pedido.header("Authorization", "Bearer " + cuenta.token());
        }
        if (json != null) {
            pedido.contentType(MediaType.APPLICATION_JSON).content(json);
        }
        return mvc.perform(pedido);
    }

    protected int estado(HttpMethod metodo, String url, Cuenta cuenta, String json) throws Exception {
        return enviar(metodo, url, cuenta, json).andReturn().getResponse().getStatus();
    }

    // Lanza los mismos pedidos a la vez (todos arrancan juntos) y devuelve el codigo HTTP de cada uno.
    protected List<Integer> enParalelo(int cantidad, Callable<Integer> pedido) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(cantidad);
        CountDownLatch salida = new CountDownLatch(1);
        List<Future<Integer>> resultados = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            resultados.add(pool.submit(() -> {
                salida.await();
                return pedido.call();
            }));
        }
        salida.countDown();
        List<Integer> codigos = new ArrayList<>();
        for (Future<Integer> r : resultados) {
            codigos.add(r.get());
        }
        pool.shutdown();
        return codigos;
    }
}
