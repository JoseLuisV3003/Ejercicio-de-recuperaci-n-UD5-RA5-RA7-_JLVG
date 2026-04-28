//José Luis Valverde Gallego
//Recuperación UD5 - EJERCICIO CONSULTA DIRECTORES CINE CON SPRING Y MVC


package com.valverde.filmografia.modelos;

import jakarta.persistence.*;

/**
 * Entidad JPA de los usuarios
 */
@Entity
@Table(name = "usuarios")
public class Usuario {

    /**
     * Nombre de usuario
     */
    @Id
    @Column(nullable = false, unique = true)
    private String usuario;

    /**
     * Contraseña del usuario.
     */
    @Column(nullable = false)
    private String password;

    /**
     * Constructor por defecto
     */
    public Usuario() {
    }

    /**
     * Constructor para crear un usuari
     * 
     * @param usuario el nombre de usuario
     * @param password la contraseña del usuario
     */
    public Usuario(String usuario, String password) {
        this.usuario = usuario;
        this.password = password;
    }

    /**
     * Obtiene el nombre de usuario.
     * 
     * @return el nombre de usuario
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * Establece el nombre de usuario.
     * 
     * @param usuario el nombre de usuario a asignar
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     * Obtiene la contraseña del usuario.
     * 
     * @return la contraseña del usuario
     */
    public String getPassword() {
        return password;
    }

    /**
     * Establece la contraseña del usuario.
     * 
     * @param password la contraseña a asignar
     */
    public void setPassword(String password) {
        this.password = password;
    }
}