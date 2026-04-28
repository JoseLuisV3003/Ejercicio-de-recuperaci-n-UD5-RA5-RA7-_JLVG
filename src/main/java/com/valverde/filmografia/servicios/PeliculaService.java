// José Luis Valverde Gallego
// Recuperación UD5 - EJERCICIO CONSULTA DIRECTORES CINE CON SPRING Y MVC

package com.valverde.filmografia.servicios;

import com.valverde.filmografia.modelos.Pelicula;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que define las operaciones relacionadas con las pelis
 */
public interface PeliculaService {

    /**
     * Busca películas por director
     *
     * @param director nombre del director
     * @return lista de películas encontradas
     */
    List<Pelicula> buscarPorDirector(String director);

    /**
     * Obtiene todas las películas.
     *
     * @return lista de películas
     */
    List<Pelicula> listarTodas();

    /**
     * Guarda una película
     *
     * @param pelicula película a guardar
     * @return película guardada
     */
    Pelicula guardar(Pelicula pelicula);

    /**
     * Busca una película por su id
     *
     * @param id id de la película
     * @return película encontrada o vacia si no existe
     */
    Optional<Pelicula> buscarPorId(Integer id);

    /**
     * Elimina una película por su id
     *
     * @param id id de la película
     */
    void borrarPorId(Integer id);
}