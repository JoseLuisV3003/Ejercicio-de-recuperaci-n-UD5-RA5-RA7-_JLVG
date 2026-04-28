//José Luis Valverde Gallego
//Recuperación UD5 - EJERCICIO CONSULTA DIRECTORES CINE CON SPRING Y MVC

package com.valverde.filmografia.servicios;

/**
 * Servicio para gestionar las operaciones relacionadas con usuarios.
 */
public interface UsuarioService {

    /**
     * Comprueba si el usuario y contraseña de un usuario son correctas.
     *
     * @param nombreUsuario nombre del usuario
     * @param password contraseña del usuario
     * @return verdadero si las credenciales son válidas, falso en caso contrario
     */
    boolean loginCorrecto(String nombreUsuario, String password);

    /**
     * Comprueba si un usuario ya existe en el sistema.
     *
     * @param nombreUsuario nombre del usuario a comprobar
     * @return verdadero si el usuario existe, falso si no existe
     */
    boolean existeUsuario(String nombreUsuario);

    /**
     * Registra un nuevo usuario en el sistema.
     *
     * @param nombreUsuario nombre del nuevo usuario
     * @param password contraseña del nuevo usuario
     */
    void registrarUsuario(String nombreUsuario, String password);
}