//José Luis Valverde Gallego
//Recuperación UD5 - EJERCICIO CONSULTA DIRECTORES CINE CON SPRING Y MVC

package com.valverde.filmografia.modelos;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entidad JPA de las peliculas
 */
@Entity
@Table(name = "peliculas")
public class Pelicula {

    /**
     * Identificador único de la película.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * Nombre del director de la película.
     */
    private String director;
    
    /**
     * Título de la película.
     */
    private String titulo;
    
    /**
     * Fecha de estreno de la pelicula.
     */
    private LocalDateTime fecha;

    /**
     * Constructor por defecto.
     */
    public Pelicula() {
    }

    /**
     * Obtiene el id único de la película.
     * 
     * @return el id de la película
     */
    public Integer getId() {
        return id;
    }

    /**
     * Establece el id único de la película.
     * 
     * @param id el id a asignar
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del director de la película.
     * 
     * @return el nombre del director
     */
    public String getDirector() {
        return director;
    }

    /**
     * Establece el nombre del director de la película.
     * 
     * @param director el nombre del director a asignar
     */
    public void setDirector(String director) {
        this.director = director;
    }

    /**
     * Obtiene el título de la película.
     * 
     * @return el título de la película
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Establece el título de la película.
     * 
     * @param titulo el título a asignar
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Obtiene la fecha y hora de estreno de la película.
     * 
     * @return la fecha y hora de estreno
     */
    public LocalDateTime getFecha() {
        return fecha;
    }

    /**
     * Establece la fecha y hora de estreno a asignar de la película.
     * 
     * @param fecha la fecha y hora a asignar
     */
    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}