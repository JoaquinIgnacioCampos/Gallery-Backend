package com.uade.tpo.grupo11.gallery;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.cloudinary.Cloudinary;
import com.cloudinary.Uploader;
import com.uade.tpo.grupo11.gallery.services.almacenamiento.AlmacenamientoServiceImpl;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

// Aca si se simula Cloudinary: es un servicio externo y no se puede borrar una foto real para probarlo.
class FotosDeDemoTest {

    private final Uploader uploader = mock(Uploader.class);

    private AlmacenamientoServiceImpl almacenamiento(String carpetaDeVisitantes) {
        Cloudinary cloudinary = mock(Cloudinary.class);
        when(cloudinary.uploader()).thenReturn(uploader);
        AlmacenamientoServiceImpl servicio = new AlmacenamientoServiceImpl("", carpetaDeVisitantes);
        ReflectionTestUtils.setField(servicio, "cloudinary", cloudinary);
        return servicio;
    }

    @Test
    @DisplayName("En la demo no se borran las fotos originales, solo las de los visitantes")
    void enLaDemo() throws Exception {
        AlmacenamientoServiceImpl servicio = almacenamiento("visitas");

        servicio.borrar("gallery/obras/original");
        servicio.borrar("visitas/gallery/obras/nueva");

        verify(uploader, never()).destroy(eq("gallery/obras/original"), any());
        verify(uploader).destroy(eq("visitas/gallery/obras/nueva"), any());
    }

    @Test
    @DisplayName("Una URL de Cloudinary mal escrita no deja la clave en el mensaje de error")
    void urlInvalida() {
        assertThatThrownBy(() -> new AlmacenamientoServiceImpl("cloudinary://<123>:<clave-secreta>@nube", ""))
                .isInstanceOf(IllegalStateException.class)
                .hasNoCause()
                .hasMessageNotContaining("clave-secreta");
    }

    @Test
    @DisplayName("Fuera de la demo se borra cualquier foto, como siempre")
    void fueraDeLaDemo() throws Exception {
        almacenamiento("").borrar("gallery/obras/original");

        verify(uploader).destroy(eq("gallery/obras/original"), any());
    }
}
