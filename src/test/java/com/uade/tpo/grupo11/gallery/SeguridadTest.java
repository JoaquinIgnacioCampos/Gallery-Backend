package com.uade.tpo.grupo11.gallery;

import static org.assertj.core.api.Assertions.assertThat;

import com.uade.tpo.grupo11.gallery.entities.Compra;
import com.uade.tpo.grupo11.gallery.entities.Obra;
import com.uade.tpo.grupo11.gallery.entities.enums.Rol;
import com.uade.tpo.grupo11.gallery.repositories.CompraRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

class SeguridadTest extends IntegracionBase {

    @Autowired
    CompraRepository compras;

    @Test
    @DisplayName("Sin token, una ruta privada responde 401")
    void sinToken() throws Exception {
        assertThat(estado(HttpMethod.GET, "/api/usuarios/me", null, null)).isEqualTo(401);
        assertThat(estado(HttpMethod.POST, "/api/checkout", null, "{\"tipo_entrega\":\"RETIRO_LOCAL\"}")).isEqualTo(401);
    }

    @Test
    @DisplayName("Con un token invalido tambien responde 401")
    void tokenInvalido() throws Exception {
        Cuenta falsa = new Cuenta("x@test.local", "esto.no.es.un.token", 0L);
        assertThat(estado(HttpMethod.GET, "/api/usuarios/me", falsa, null)).isEqualTo(401);
    }

    @Test
    @DisplayName("El catalogo es publico: se puede mirar sin iniciar sesion")
    void catalogoPublico() throws Exception {
        int codigo = estado(HttpMethod.GET, "/api/obras", null, null);
        assertThat(codigo).isIn(200, 204);
    }

    @Test
    @DisplayName("CORS acepta localhost y el front configurado, y rechaza cualquier otro origen")
    void origenesPermitidos() throws Exception {
        assertThat(codigoDesde("http://localhost:5173")).isIn(200, 204);
        assertThat(codigoDesde("https://front.test.local")).isIn(200, 204);
        assertThat(codigoDesde("https://otro-sitio.test")).isEqualTo(403);
    }

    private int codigoDesde(String origen) throws Exception {
        return mvc.perform(MockMvcRequestBuilders.get("/api/obras").header("Origin", origen))
                .andReturn().getResponse().getStatus();
    }

    @Test
    @DisplayName("Con el rol incorrecto responde 403")
    void rolIncorrecto() throws Exception {
        Cuenta cliente = cliente();
        Cuenta admin = admin();

        assertThat(estado(HttpMethod.POST, "/api/estilos", cliente, "{\"nombre_estilo\":\"Pop\"}")).isEqualTo(403);
        assertThat(estado(HttpMethod.GET, "/api/usuarios", cliente, null)).isEqualTo(403);
        assertThat(estado(HttpMethod.GET, "/api/admin/metricas", cliente, null)).isEqualTo(403);
        assertThat(estado(HttpMethod.POST, "/api/obras", cliente,
                "{\"nombre_obra\":\"X\",\"descripcion_obra\":\"d\",\"en_venta\":true,\"estilo_ids\":[]}")).isEqualTo(403);
        assertThat(estado(HttpMethod.GET, "/api/usuarios", admin, null)).isIn(200, 204);
    }

    @Test
    @DisplayName("Un cliente no puede ver la compra de otro cliente")
    void compraAjena() throws Exception {
        Cuenta duenio = cliente();
        Cuenta otro = cliente();
        Compra compra = compras.save(Compra.builder()
                .usuario(usuarios.findById(duenio.id()).orElseThrow())
                .fecha_compra(LocalDateTime.now())
                .total_compra(BigDecimal.ZERO)
                .build());

        assertThat(estado(HttpMethod.GET, "/api/compras/" + compra.getId(), otro, null)).isEqualTo(403);
        assertThat(estado(HttpMethod.GET, "/api/compras/" + compra.getId(), duenio, null)).isEqualTo(200);
    }

    @Test
    @DisplayName("Un artista no puede modificar ni borrar la obra de otro artista")
    void obraAjena() throws Exception {
        Cuenta duenio = artista();
        Cuenta otro = artista();
        Obra obra = obra(perfilDe(duenio));
        String cuerpo = "{\"nombre_obra\":\"Robada\",\"descripcion_obra\":\"d\",\"en_venta\":true,\"estilo_ids\":[]}";

        assertThat(estado(HttpMethod.PUT, "/api/obras/" + obra.getId(), otro, cuerpo)).isEqualTo(403);
        assertThat(estado(HttpMethod.DELETE, "/api/obras/" + obra.getId(), otro, null)).isEqualTo(403);
        assertThat(obras.findById(obra.getId()).orElseThrow().getNombre_obra()).isEqualTo(obra.getNombre_obra());
        assertThat(obras.findById(obra.getId()).orElseThrow().isEliminada()).isFalse();
    }

    @Test
    @DisplayName("Al registrarse no se puede elegir el rol: siempre se empieza como CLIENTE")
    void registroNoPermiteElegirRol() throws Exception {
        String email = "r" + UUID.randomUUID().toString().replace("-", "") + "@test.local";

        enviar(HttpMethod.POST, "/api/v1/auth/register", null, """
                {"nombre_usuario":"%s","contrasenia_usuario":"Clave123!","nombre_persona":"A","apellido_persona":"B",
                 "email_usuario":"%s","rol_usuario":"ADMIN"}""".formatted(email.substring(0, 20), email));

        assertThat(usuarios.findByEmail(email).orElseThrow().getRol_usuario()).isEqualTo(Rol.CLIENTE);
    }

    @Test
    @DisplayName("El mail y el usuario no se pueden repetir cambiando mayusculas")
    void duplicadosSinDistinguirMayusculas() throws Exception {
        Cuenta existente = cliente();
        String cuerpo = """
                {"nombre_usuario":"%s","contrasenia_usuario":"Clave123!","nombre_persona":"A","apellido_persona":"B",
                 "email_usuario":"%s"}""".formatted("otro" + UUID.randomUUID().toString().substring(0, 8), existente.email().toUpperCase());

        assertThat(estado(HttpMethod.POST, "/api/v1/auth/register", null, cuerpo)).isEqualTo(400);
    }
}
