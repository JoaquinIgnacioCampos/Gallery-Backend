package com.uade.tpo.grupo11.gallery.services.demo;

import com.uade.tpo.grupo11.gallery.services.almacenamiento.AlmacenamientoService;

import org.flywaydb.core.Flyway;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

// Devuelve la demo publica a su estado inicial una vez por dia: lo que cambian los visitantes se ve en el momento y
// despues se descarta. BORRA TODA LA BASE, por eso existe solo con el perfil demo.
@Component
@Profile("demo")
@EnableScheduling
public class ReinicioDeDemo {

    private static final Logger log = LoggerFactory.getLogger(ReinicioDeDemo.class);

    @Autowired
    private Flyway flyway;

    @Autowired
    private AlmacenamientoService almacenamiento;

    @Scheduled(cron = "${app.demo.reinicio-cron}", zone = "America/Argentina/Buenos_Aires")
    public void reiniciar() {
        flyway.clean();
        flyway.migrate();
        almacenamiento.borrarFotosDeVisitantes();
        log.info("La demo volvio a su estado inicial");
    }
}
