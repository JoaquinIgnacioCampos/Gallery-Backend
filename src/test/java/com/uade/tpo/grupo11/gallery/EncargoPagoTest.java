package com.uade.tpo.grupo11.gallery;

import static org.assertj.core.api.Assertions.assertThat;

import com.uade.tpo.grupo11.gallery.entities.Encargo;
import com.uade.tpo.grupo11.gallery.entities.Marco;
import com.uade.tpo.grupo11.gallery.entities.enums.EstadoEncargo;
import com.uade.tpo.grupo11.gallery.repositories.EncargoRepository;
import com.uade.tpo.grupo11.gallery.repositories.FacturaRepository;
import com.uade.tpo.grupo11.gallery.repositories.MarcoRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

class EncargoPagoTest extends IntegracionBase {

    @Autowired
    EncargoRepository encargos;
    @Autowired
    FacturaRepository facturas;
    @Autowired
    MarcoRepository marcos;

    private Encargo encargoDe(Cuenta cliente) {
        return encargos.findByUsuarioId(cliente.id()).get(0);
    }

    // Lleva un encargo hasta TERMINADO, listo para pagar: pedido, precio del artista, aceptacion del cliente
    // y los dos estados que mueve el artista.
    private Encargo encargoTerminado(Cuenta cliente, Cuenta artista) throws Exception {
        Marco marco = marcos.save(Marco.builder().nombre_marco("Marco " + UUID.randomUUID())
                .color_marco("Negro").precio_marco(new BigDecimal("500.00")).build());
        enviar(HttpMethod.POST, "/api/encargos", cliente, """
                {"artista_id":%d,"tamanio_id":%d,"marco_id":%d,"tipo_pintura":"OLEO","tipo_lienzo":"LIENZO",
                 "descripcion_encargo":"Un retrato"}""".formatted(perfilDe(artista).getId(), tamanio().getId(), marco.getId()));
        Long id = encargoDe(cliente).getId();
        assertThat(estado(HttpMethod.PATCH, "/api/encargos/" + id + "/precio", artista, "{\"precio_acordado\":5000}")).isEqualTo(200);
        assertThat(estado(HttpMethod.POST, "/api/encargos/" + id + "/aceptar-precio", cliente, "{\"precio_acordado\":5000}")).isEqualTo(200);
        estado(HttpMethod.PATCH, "/api/encargos/" + id + "/estado", artista, "{\"nuevoEstado\":\"EN_PROCESO\"}");
        estado(HttpMethod.PATCH, "/api/encargos/" + id + "/estado", artista, "{\"nuevoEstado\":\"TERMINADO\"}");
        assertThat(encargoDe(cliente).getEstado_encargo()).isEqualTo(EstadoEncargo.TERMINADO);
        return encargoDe(cliente);
    }

    @Test
    @DisplayName("Pagar un encargo terminado lo pasa a PAGADO y emite su factura")
    void pagoEmiteFactura() throws Exception {
        Cuenta cliente = cliente();
        Cuenta artista = artista();
        Encargo encargo = encargoTerminado(cliente, artista);

        assertThat(estado(HttpMethod.POST, "/api/encargos/" + encargo.getId() + "/pagar", cliente, null)).isEqualTo(200);

        assertThat(encargoDe(cliente).getEstado_encargo()).isEqualTo(EstadoEncargo.PAGADO);
        assertThat(facturas.findByArtistaId(perfilDe(artista).getId())).hasSize(1);
    }

    @Test
    @DisplayName("Pagar dos veces seguidas no emite una segunda factura")
    void pagoRepetido() throws Exception {
        Cuenta cliente = cliente();
        Cuenta artista = artista();
        Encargo encargo = encargoTerminado(cliente, artista);

        estado(HttpMethod.POST, "/api/encargos/" + encargo.getId() + "/pagar", cliente, null);
        int segundo = estado(HttpMethod.POST, "/api/encargos/" + encargo.getId() + "/pagar", cliente, null);

        assertThat(segundo).isEqualTo(409);
        assertThat(facturas.findByArtistaId(perfilDe(artista).getId())).hasSize(1);
    }

    @Test
    @DisplayName("Dos pagos simultaneos (doble clic): uno paga y el otro se rechaza, con una sola factura")
    void pagoSimultaneo() throws Exception {
        Cuenta cliente = cliente();
        Cuenta artista = artista();
        Encargo encargo = encargoTerminado(cliente, artista);

        List<Integer> codigos = enParalelo(2,
                () -> estado(HttpMethod.POST, "/api/encargos/" + encargo.getId() + "/pagar", cliente, null));

        assertThat(codigos).containsExactlyInAnyOrder(200, 409);
        assertThat(facturas.findByArtistaId(perfilDe(artista).getId())).hasSize(1);
    }

    @Test
    @DisplayName("El cliente solo puede aceptar el precio que vio: si cambio, se rechaza")
    void precioVistoDistinto() throws Exception {
        Cuenta cliente = cliente();
        Cuenta artista = artista();
        Marco marco = marcos.save(Marco.builder().nombre_marco("Marco " + UUID.randomUUID())
                .color_marco("Negro").precio_marco(new BigDecimal("500.00")).build());
        enviar(HttpMethod.POST, "/api/encargos", cliente, """
                {"artista_id":%d,"tamanio_id":%d,"marco_id":%d,"tipo_pintura":"OLEO","tipo_lienzo":"LIENZO",
                 "descripcion_encargo":"Un retrato"}""".formatted(perfilDe(artista).getId(), tamanio().getId(), marco.getId()));
        Long id = encargoDe(cliente).getId();
        estado(HttpMethod.PATCH, "/api/encargos/" + id + "/precio", artista, "{\"precio_acordado\":5000}");

        int respuesta = estado(HttpMethod.POST, "/api/encargos/" + id + "/aceptar-precio", cliente, "{\"precio_acordado\":4000}");

        assertThat(respuesta).isEqualTo(409);
        assertThat(encargoDe(cliente).getEstado_encargo()).isEqualTo(EstadoEncargo.PENDIENTE);
    }

    @Test
    @DisplayName("Solo quien pidio el encargo puede pagarlo")
    void pagoDeOtroCliente() throws Exception {
        Cuenta cliente = cliente();
        Cuenta artista = artista();
        Encargo encargo = encargoTerminado(cliente, artista);

        int respuesta = estado(HttpMethod.POST, "/api/encargos/" + encargo.getId() + "/pagar", cliente(), null);

        assertThat(respuesta).isEqualTo(403);
        assertThat(encargoDe(cliente).getEstado_encargo()).isEqualTo(EstadoEncargo.TERMINADO);
    }
}
