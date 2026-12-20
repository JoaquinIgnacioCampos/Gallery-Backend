package com.uade.tpo.grupo11.gallery;

import static org.assertj.core.api.Assertions.assertThat;

import com.uade.tpo.grupo11.gallery.entities.Compra;
import com.uade.tpo.grupo11.gallery.entities.Factura;
import com.uade.tpo.grupo11.gallery.entities.ItemFactura;
import com.uade.tpo.grupo11.gallery.entities.Variante;
import com.uade.tpo.grupo11.gallery.repositories.CarritoRepository;
import com.uade.tpo.grupo11.gallery.repositories.CompraRepository;
import com.uade.tpo.grupo11.gallery.repositories.FacturaRepository;
import com.uade.tpo.grupo11.gallery.repositories.ItemCarritoRepository;
import com.uade.tpo.grupo11.gallery.repositories.ItemFacturaRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

class CheckoutTest extends IntegracionBase {

    private static final String RETIRO = "{\"tipo_entrega\":\"RETIRO_LOCAL\"}";

    @Autowired
    CompraRepository compras;
    @Autowired
    FacturaRepository facturas;
    @Autowired
    ItemFacturaRepository itemsFactura;
    @Autowired
    CarritoRepository carritos;
    @Autowired
    ItemCarritoRepository itemsCarrito;

    private int stockDe(Variante v) {
        return variantes.findById(v.getId()).orElseThrow().getStock_variante();
    }

    private int itemsEnElCarrito(Cuenta cliente) {
        Long carritoId = carritos.findByUsuarioId(cliente.id()).orElseThrow().getId();
        return itemsCarrito.findByCarritoId(carritoId).size();
    }

    @Test
    @DisplayName("Comprar descuenta el stock, vacia el carrito y emite una compra con su factura")
    void compraExitosa() throws Exception {
        Cuenta cliente = cliente();
        Variante v = variante(perfilDe(artista()), "1000.00", 5);
        alCarrito(cliente, v, 2);

        assertThat(estado(HttpMethod.POST, "/api/checkout", cliente, RETIRO)).isEqualTo(201);

        assertThat(stockDe(v)).isEqualTo(3);
        assertThat(itemsEnElCarrito(cliente)).isZero();
        List<Compra> hechas = compras.findByUsuarioId(cliente.id());
        assertThat(hechas).hasSize(1);
        assertThat(hechas.get(0).getTotal_compra()).isEqualByComparingTo("2000.00");
        assertThat(facturas.findByCompraId(hechas.get(0).getId())).hasSize(1);
    }

    @Test
    @DisplayName("Un carrito con obras de dos artistas genera una compra y una factura por artista")
    void unaFacturaPorArtista() throws Exception {
        Cuenta cliente = cliente();
        Variante deAna = variante(perfilDe(artista()), "1000.00", 5);
        Variante deBruno = variante(perfilDe(artista()), "2500.00", 5);
        alCarrito(cliente, deAna, 1);
        alCarrito(cliente, deBruno, 1);

        assertThat(estado(HttpMethod.POST, "/api/checkout", cliente, RETIRO)).isEqualTo(201);

        Compra compra = compras.findByUsuarioId(cliente.id()).get(0);
        List<Factura> emitidas = facturas.findByCompraId(compra.getId());
        assertThat(emitidas).hasSize(2);
        assertThat(emitidas).extracting(f -> f.getPrecio_total_factura().intValue())
                .containsExactlyInAnyOrder(1000, 2500);
    }

    @Test
    @DisplayName("Sin stock suficiente se rechaza con 409 y no cambia nada")
    void stockInsuficiente() throws Exception {
        Cuenta cliente = cliente();
        Variante v = variante(perfilDe(artista()), "1000.00", 1);
        alCarrito(cliente, v, 1);
        // Otro cliente se llevo la ultima unidad mientras este tenia el producto en el carrito.
        v.setStock_variante(0);
        variantes.save(v);

        assertThat(estado(HttpMethod.POST, "/api/checkout", cliente, RETIRO)).isEqualTo(409);

        assertThat(stockDe(v)).isZero();
        assertThat(compras.findByUsuarioId(cliente.id())).isEmpty();
        assertThat(itemsEnElCarrito(cliente)).isEqualTo(1);
    }

    @Test
    @DisplayName("El precio de la factura queda congelado aunque despues cambie el de la obra")
    void precioCongelado() throws Exception {
        Cuenta cliente = cliente();
        Variante v = variante(perfilDe(artista()), "1000.00", 5);
        alCarrito(cliente, v, 2);
        estado(HttpMethod.POST, "/api/checkout", cliente, RETIRO);

        v = variantes.findById(v.getId()).orElseThrow();
        v.setPrecio_variante(new BigDecimal("99999.00"));
        variantes.save(v);

        Compra compra = compras.findByUsuarioId(cliente.id()).get(0);
        Factura factura = facturas.findByCompraId(compra.getId()).get(0);
        ItemFactura item = itemsFactura.findByFacturaId(factura.getId()).get(0);
        assertThat(item.getTotal_item()).isEqualByComparingTo("2000.00");
        assertThat(factura.getPrecio_total_factura()).isEqualByComparingTo("2000.00");
    }

    @Test
    @DisplayName("El descuento rige si no vencio; vencido se cobra el precio de lista")
    void descuentoVigenteYVencido() throws Exception {
        Cuenta cliente = cliente();
        var artista = perfilDe(artista());
        Variante conDescuento = variante(obra(artista), "1000.00", 5, 10, LocalDate.now().plusDays(1));
        Variante vencido = variante(obra(artista), "1000.00", 5, 10, LocalDate.now().minusDays(1));
        alCarrito(cliente, conDescuento, 1);
        alCarrito(cliente, vencido, 1);

        assertThat(estado(HttpMethod.POST, "/api/checkout", cliente, RETIRO)).isEqualTo(201);

        Compra compra = compras.findByUsuarioId(cliente.id()).get(0);
        Factura factura = facturas.findByCompraId(compra.getId()).get(0);
        // 900 (con 10% de descuento) + 1000 (descuento vencido)
        assertThat(factura.getPrecio_total_factura()).isEqualByComparingTo("1900.00");
    }

    @Test
    @DisplayName("Dos pagos a la vez del mismo carrito: uno compra y el otro encuentra el carrito vacio")
    void checkoutSimultaneo() throws Exception {
        Cuenta cliente = cliente();
        Variante v = variante(perfilDe(artista()), "1000.00", 5);
        alCarrito(cliente, v, 1);

        List<Integer> codigos = enParalelo(2, () -> estado(HttpMethod.POST, "/api/checkout", cliente, RETIRO));

        assertThat(codigos).containsExactlyInAnyOrder(201, 409);
        assertThat(compras.findByUsuarioId(cliente.id())).hasSize(1);
        assertThat(stockDe(v)).isEqualTo(4);
    }
}
