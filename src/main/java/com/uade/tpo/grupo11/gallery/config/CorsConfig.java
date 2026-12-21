package com.uade.tpo.grupo11.gallery.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

// Permiso para que el frontend, que corre en otro puerto, pueda llamar a esta API.
// Sin esto el navegador bloquea las peticiones aunque el backend responda bien.
@Configuration
public class CorsConfig {

    // Origenes extra permitidos, separados por coma (variable CORS_ALLOWED_ORIGINS). En produccion es la URL del front
    // desplegado, por ejemplo https://mi-front.vercel.app. Vacio: solo localhost.
    @Value("${app.cors.allowed-origins:}")
    private List<String> origenesPermitidos;

    // Declara desde que origenes, con que metodos y con que headers se acepta una peticion.
    // Siempre se habilita localhost en cualquier puerto (el front en desarrollo) mas los origenes configurados.
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();

        List<String> origenes = new ArrayList<>(List.of(
                "http://localhost:[*]",
                "http://127.0.0.1:[*]"));
        origenesPermitidos.stream().map(String::trim).filter(o -> !o.isEmpty()).forEach(origenes::add);
        config.setAllowedOriginPatterns(origenes);

        config.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));

        // Authorization tiene que estar permitido o el token nunca llega al backend.
        config.setAllowedHeaders(List.of("*"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
