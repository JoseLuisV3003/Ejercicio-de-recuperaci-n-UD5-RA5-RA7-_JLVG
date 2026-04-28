//José Luis Valverde Gallego
//Recuperación UD5 - EJERCICIO CONSULTA DIRECTORES CINE CON SPRING Y MVC

package com.valverde.filmografia.servicios;

import com.valverde.filmografia.modelos.Pelicula;
import com.valverde.filmografia.repositorios.RepositorioPelicula;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementación del servicio de películas
 */
@Service
public class PeliculaServiceImpl implements PeliculaService {

    /** Repositorio de acceso a datos de películas */
    private final RepositorioPelicula repositorioPelicula;

    /**
     * Constructor del servicio
     *
     * @param repositorioPelicula repositorio de películas
     */
    public PeliculaServiceImpl(RepositorioPelicula repositorioPelicula) {
        this.repositorioPelicula = repositorioPelicula;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Pelicula> buscarPorDirector(String director) {
        return repositorioPelicula.findByDirectorContainingIgnoreCase(director);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Pelicula> listarTodas() {
        return repositorioPelicula.findAll();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Pelicula guardar(Pelicula pelicula) {
        return repositorioPelicula.save(pelicula);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Pelicula> buscarPorId(Integer id) {
        return repositorioPelicula.findById(id);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void borrarPorId(Integer id) {
        repositorioPelicula.deleteById(id);
    }
}