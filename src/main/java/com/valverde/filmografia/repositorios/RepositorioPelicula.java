//José Luis Valverde Gallego
//Recuperación UD5 - EJERCICIO CONSULTA DIRECTORES CINE CON SPRING Y MVC


package com.valverde.filmografia.repositorios;

import com.valverde.filmografia.modelos.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para realizar operaciones CRUD sobre la entidad Pelicula.
 */
@Repository
public interface RepositorioPelicula extends JpaRepository<Pelicula, Integer> {
    
    /**
     * Busca todas las películas cuyo director se haya buscado
     * 
     * @param director el texto a buscar en el nombre del director
     * @return una lista de películas que coinciden con el criterio de búsqueda
     */
    List<Pelicula> findByDirectorContainingIgnoreCase(String director);
}