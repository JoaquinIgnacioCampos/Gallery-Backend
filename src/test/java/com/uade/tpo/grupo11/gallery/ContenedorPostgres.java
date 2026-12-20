package com.uade.tpo.grupo11.gallery;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.postgresql.PostgreSQLContainer;

// Una base PostgreSQL real y descartable para los tests. Spring la arranca una sola vez, se la conecta
// a la aplicacion sola (@ServiceConnection) y la apaga al terminar.
@TestConfiguration(proxyBeanMethods = false)
class ContenedorPostgres {

    @Bean
    @ServiceConnection
    PostgreSQLContainer postgres() {
        return new PostgreSQLContainer("postgres:17-alpine");
    }
}
