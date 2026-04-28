//José Luis Valverde Gallego
//Recuperación UD5 - EJERCICIO CONSULTA DIRECTORES CINE CON SPRING Y MVC

package com.valverde.filmografia.servicios;

import com.valverde.filmografia.modelos.Usuario;
import com.valverde.filmografia.repositorios.RepositorioUsuario;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Implementación del servicio de usuarios.
 */
@Service
public class UsuarioServiceImpl implements UsuarioService {

    /** Repositorio de acceso a datos de usuarios */
    private final RepositorioUsuario usuarioRepository;

    /**
     * Constructor del servicio de usuarios.
     *
     * @param usuarioRepository repositorio de usuarios
     */
    public UsuarioServiceImpl(RepositorioUsuario usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean loginCorrecto(String nombreUsuario, String password) {
        Optional<Usuario> usuarioOptional = usuarioRepository.findByUsuario(nombreUsuario);

        if (usuarioOptional.isEmpty()) {
            return false;
        }

        Usuario usuario = usuarioOptional.get();

        return usuario.getPassword().equals(password);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existeUsuario(String nombreUsuario) {
        return usuarioRepository.findByUsuario(nombreUsuario).isPresent();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void registrarUsuario(String nombreUsuario, String password) {
        Usuario usuario = new Usuario(nombreUsuario, password);
        usuarioRepository.save(usuario);
    }
}