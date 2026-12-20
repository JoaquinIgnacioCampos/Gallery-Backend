package com.uade.tpo.grupo11.gallery.services.estilo;

import com.uade.tpo.grupo11.gallery.controllers.estilo.EstiloRequest;
import com.uade.tpo.grupo11.gallery.entities.Estilo;
import com.uade.tpo.grupo11.gallery.entities.TamanioLienzo;
import com.uade.tpo.grupo11.gallery.exceptions.EstiloDuplicadoException;
import com.uade.tpo.grupo11.gallery.exceptions.EstiloNotFoundException;
import com.uade.tpo.grupo11.gallery.exceptions.ListaVaciaException;
import com.uade.tpo.grupo11.gallery.repositories.EstiloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import com.uade.tpo.grupo11.gallery.exceptions.RecursoEnUsoException;
import com.uade.tpo.grupo11.gallery.repositories.ObraRepository;
import com.uade.tpo.grupo11.gallery.repositories.PerfilArtistaRepository;

// Logica de negocio de los estilos: valida, resuelve las relaciones y coordina los repositorios.
@Service
public class EstiloServiceImpl implements EstiloService {

    @Autowired
    private EstiloRepository estiloRepository;

    // Busca el estilo por id. Si no existe, se lanza la excepcion y el handler responde 404.
    @Override
    public Estilo obtenerPorId(Long id) {
        return estiloRepository.findById(id)
                .orElseThrow(() -> new EstiloNotFoundException(id));
    }

    // Devuelve los estilos.
    @Override
    public List<Estilo> obtenerTodos() {
        List<Estilo> estilo = estiloRepository.findAll();

        if (estilo.isEmpty()) {
            throw new ListaVaciaException("No se cargaron Estilos");
        }

        return estilo;
    }

    // Crea el estilo con los datos del request. Las relaciones llegan como ids y se resuelven en el service.
    @Override
    public Estilo crearEstilo(EstiloRequest request) {
        estiloRepository.findByNombreEstiloIgnoreCase(request.getNombre_estilo())
                .ifPresent(e -> {
                    throw new EstiloDuplicadoException(request.getNombre_estilo());
                });

        Estilo estilo = new Estilo();
        estilo.setNombreEstilo(request.getNombre_estilo());

        return estiloRepository.save(estilo);
    }

    @Autowired
    private ObraRepository obraRepository;

    @Autowired
    private PerfilArtistaRepository perfilArtistaRepository;

    @Override
    public Estilo actualizarEstilo(
            Long id,
            EstiloRequest request
    ) {

        Estilo estilo = estiloRepository
                .findById(id)
                .orElseThrow(() ->
                        new EstiloNotFoundException(id)
                );

        estiloRepository
                .findByNombreEstiloIgnoreCase(request.getNombre_estilo())
                .ifPresent(existente -> {

                    if (!existente.getId().equals(id)) {
                        throw new EstiloDuplicadoException(
                                request.getNombre_estilo()
                        );
                    }
                });

        estilo.setNombreEstilo(
                request.getNombre_estilo()
        );

        return estiloRepository.save(estilo);
    }

    @Override
    public void eliminarEstilo(Long id) {

        Estilo estilo = estiloRepository
                .findById(id)
                .orElseThrow(() ->
                        new EstiloNotFoundException(id)
                );

        if (
                obraRepository.existsByEstilosId(id) ||
                        perfilArtistaRepository.existsByEstilosId(id)
        ) {
            throw new RecursoEnUsoException(
                    "No se puede eliminar el estilo porque está siendo utilizado."
            );
        }

        estiloRepository.delete(estilo);
    }
}