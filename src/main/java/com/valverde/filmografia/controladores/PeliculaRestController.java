//José Luis Valverde Gallego
//Recuperación UD5 - EJERCICIO CONSULTA DIRECTORES CINE CON SPRING Y MVC

package com.valverde.filmografia.controladores;

import com.valverde.filmografia.modelos.Pelicula;
import com.valverde.filmografia.servicios.PeliculaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de películas
 */
@RestController
@RequestMapping("/api/peliculas")
public class PeliculaRestController {

    /** Servicio que gestiona las operaciones sobre películas */
    private final PeliculaService peliculaService;

    /**
     * Constructor del controlador REST
     *
     * @param peliculaService servicio de películas
     */
    public PeliculaRestController(PeliculaService peliculaService) {
        this.peliculaService = peliculaService;
    }

    /**
     * Obtiene todas las películas
     *
     * @return lista de películas
     */
    @GetMapping
    public ResponseEntity<List<Pelicula>> listarTodas() {
        List<Pelicula> peliculas = peliculaService.listarTodas();
        return ResponseEntity.ok(peliculas);
    }

    /**
     * Busca una película por el id
     *
     * @param id id de la pelicula
     * @return película encontrada si existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> buscarPorId(@PathVariable Integer id) {
        return peliculaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Busca películas por el nombre del director
     *
     * @param director nombre del director
     * @return lista de películas
     */
    @GetMapping("/director/{director}")
    public ResponseEntity<List<Pelicula>> buscarPorDirector(@PathVariable String director) {
        List<Pelicula> peliculas = peliculaService.buscarPorDirector(director);

        if (peliculas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(peliculas);
    }

    /**
     * Inserta una nueva película
     *
     * @param pelicula objeto película
     * @return película guardada
     */
    @PostMapping
    public ResponseEntity<Pelicula> insertar(@RequestBody Pelicula pelicula) {
        Pelicula peliculaGuardada = peliculaService.guardar(pelicula);
        return ResponseEntity.ok(peliculaGuardada);
    }

    /**
     * Modifica peliculas existentes
     *
     * <p>Busca la película por su id, actualiza y la guarda</p>
     *
     * @param id identificador de la película
     * @param pelicula datos actualizados
     * @return película actualizada
     */
    @PutMapping("/{id}")
    public ResponseEntity<Pelicula> modificar(
            @PathVariable Integer id,
            @RequestBody Pelicula pelicula
    ) {
        return peliculaService.buscarPorId(id)
                .map(peliculaExistente -> {
                    peliculaExistente.setDirector(pelicula.getDirector());
                    peliculaExistente.setTitulo(pelicula.getTitulo());
                    peliculaExistente.setFecha(pelicula.getFecha());

                    Pelicula peliculaActualizada = peliculaService.guardar(peliculaExistente);

                    return ResponseEntity.ok(peliculaActualizada);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Elimina una película
     *
     * @param id identificador de la película
     * @return correctamente eliminada
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable Integer id) {
        return peliculaService.buscarPorId(id)
                .map(pelicula -> {
                    peliculaService.borrarPorId(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}