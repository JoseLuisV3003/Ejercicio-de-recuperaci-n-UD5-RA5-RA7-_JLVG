//José Luis Valverde Gallego
//Recuperación UD5 - EJERCICIO CONSULTA DIRECTORES CINE CON SPRING Y MVC

package com.valverde.filmografia.repositorios;

import com.valverde.filmografia.modelos.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio para realizar operaciones CRUD sobre la entidad Usuario.
 */
@Repository
public interface RepositorioUsuario extends JpaRepository<Usuario, String> {

    /**
     * Busca un usuario por su nombre de usuario.
     * 
     * @param usuario el nombre de usuario a buscar
     * @return un Optional que contiene el usuario si existe y si no, vacio
     */
    Optional<Usuario> findByUsuario(String usuario);
}