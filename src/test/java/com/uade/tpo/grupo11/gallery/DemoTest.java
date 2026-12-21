package com.uade.tpo.grupo11.gallery;

import static org.assertj.core.api.Assertions.assertThat;

import com.uade.tpo.grupo11.gallery.services.demo.ReinicioDeDemo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.test.context.ActiveProfiles;

@ActiveProfiles("demo")
class DemoTest extends IntegracionBase {

    @Autowired
    ReinicioDeDemo reinicio;

    private int login(String email) throws Exception {
        return estado(HttpMethod.POST, "/api/v1/auth/authenticate", null,
                "{\"email_usuario\":\"%s\",\"contrasenia_usuario\":\"Demo1234!\"}".formatted(email));
    }

    @Test
    @DisplayName("La demo arranca con obras y con cuentas de cliente y artista; la del admin no es publica")
    void datosDeEjemplo() throws Exception {
        assertThat(estado(HttpMethod.GET, "/api/obras", null, null)).isEqualTo(200);
        assertThat(login("cliente1@gallery.com")).isEqualTo(200);
        assertThat(login("artista1@gallery.com")).isEqualTo(200);
        assertThat(login("admin@gallery.com")).isEqualTo(401);
    }

    @Test
    @DisplayName("El reinicio descarta lo que hicieron los visitantes y vuelve a cargar los datos")
    void reinicio() throws Exception {
        long usuariosIniciales = usuarios.count();
        long obrasIniciales = obras.count();
        Cuenta visitante = artista();
        obra(perfilDe(visitante));

        reinicio.reiniciar();

        assertThat(usuarios.count()).isEqualTo(usuariosIniciales);
        assertThat(obras.count()).isEqualTo(obrasIniciales);
        assertThat(usuarios.findByEmail(visitante.email())).isEmpty();
        // Las secuencias quedaron bien: se puede volver a registrar gente.
        assertThat(cliente().id()).isNotNull();
        reinicio.reiniciar();
    }
}
