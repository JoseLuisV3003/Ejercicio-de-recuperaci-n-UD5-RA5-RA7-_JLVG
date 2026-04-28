//José Luis Valverde Gallego
//Recuperación UD5 - EJERCICIO CONSULTA DIRECTORES CINE CON SPRING Y MVC

package com.valverde.filmografia.controladores;

import com.valverde.filmografia.modelos.Pelicula;
import com.valverde.filmografia.servicios.PeliculaService;
import com.valverde.filmografia.servicios.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;

/**
 * Controlador principal de la aplicación.
 */
@Controller
public class HomeController {

    /** Servicio para la gestión de usuarios */
    private final UsuarioService usuarioService;

    /** Servicio para la gestión de películas */
    private final PeliculaService peliculaService;

    /**
     * Constructor del controlador.
     *
     * @param usuarioService servicio de usuarios
     * @param peliculaService servicio de películas
     */
    public HomeController(UsuarioService usuarioService, PeliculaService peliculaService) {
        this.usuarioService = usuarioService;
        this.peliculaService = peliculaService;
    }

    /**
     * Muestra la página principal.
     *
     * @return vista "index"
     */
    @GetMapping("/")
    public String index() {
        return "index";
    }

    /**
     * Muestra la página de información.
     *
     * @return vista "info"
     */
    @GetMapping("/info")
    public String info() {
        return "info";
    }

    /**
     * Muestra el formulario de login.
     *
     * @return vista "login"
     */
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    /**
     * Procesa el inicio de sesión del usuario y si existe el usuario y la contraseña correctas, guarda el
     * usuario y va a logged
     *
     * @param usuario nombre de usuario
     * @param password contraseña del usuario
     * @param session sesión para almacenar los datos del usuario
     * @param model modelo
     * @return redirección a logged o a error
     */
    @PostMapping("/login")
    public String procesarLogin(
            @RequestParam String usuario,
            @RequestParam String password,
            HttpSession session,
            Model model
    ) {
        boolean loginCorrecto = usuarioService.loginCorrecto(usuario, password);

        if (loginCorrecto) {
            session.setAttribute("usuarioLogueado", usuario);
            session.setAttribute("passwordLogueada", password);
            return "redirect:/logged";
        }

        return "error";
    }

    /**
     * Muestra logged
     *
     * @return vista "logged"
     */
    @GetMapping("/logged")
    public String logged() {
        return "logged";
    }

    /**
     * Registra un nuevo usuario.
     *
     * @param nuevoUsuario nombre del nuevo usuario
     * @param nuevaPassword contraseña del nuevo usuario
     * @param redirectAttributes atributos para redirección
     * @return redirección a logged
     */
    @PostMapping("/registrar")
    public String registrarUsuario(
            @RequestParam String nuevoUsuario,
            @RequestParam String nuevaPassword,
            RedirectAttributes redirectAttributes
    ) {
        if (usuarioService.existeUsuario(nuevoUsuario)) {
            redirectAttributes.addFlashAttribute("mensajeError", "El usuario ya existe");
            return "redirect:/logged";
        }

        usuarioService.registrarUsuario(nuevoUsuario, nuevaPassword);

        redirectAttributes.addFlashAttribute("mensajeExito", "Usuario registrado correctamente");

        return "redirect:/logged";
    }

    /**
     * Muestra la vista de mantenimiento de películas y carga la lista de peliculas para mantenimiento
     *
     * @param model modelo para enviar datos
     * @return mantenimiento
     */
    @GetMapping("/mantenimiento")
    public String mantenimiento(Model model) {
        model.addAttribute("lista", peliculaService.listarTodas());
        return "mantenimiento";
    }

    /**
     * Inserta una nueva película.
     *
     * @param director nombre del director
     * @param titulo título de la película
     * @param fecha fecha de la película
     * @param session sesión para mensajes
     * @return redirección a mantenimiento
     */
    @PostMapping("/mantenimiento/insertar")
    public String insertarPelicula(
            @RequestParam String director,
            @RequestParam String titulo,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") LocalDateTime fecha,
            HttpSession session
    ) {
        Pelicula pelicula = new Pelicula();
        pelicula.setDirector(director);
        pelicula.setTitulo(titulo);
        pelicula.setFecha(fecha);

        peliculaService.guardar(pelicula);

        session.setAttribute("mensaje", "Película insertada correctamente");
        session.setAttribute("tipoMensaje", "exito");

        return "redirect:/mantenimiento";
    }

    /**
     * Edita una película existente
     *
     * @param id id de la pelicula
     * @param director nuevo director
     * @param titulo nuevo título
     * @param fecha nueva fecha
     * @param session sesión para mensajes
     * @return redirección a mantenimiento
     */
    @PostMapping("/mantenimiento/editar")
    public String editarPelicula(
            @RequestParam Integer id,
            @RequestParam String director,
            @RequestParam String titulo,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") LocalDateTime fecha,
            HttpSession session
    ) {
        Pelicula pelicula = peliculaService.buscarPorId(id).orElse(null);

        if (pelicula == null) {
            session.setAttribute("mensaje", "No se ha encontrado la película");
            session.setAttribute("tipoMensaje", "error");
            return "redirect:/mantenimiento";
        }

        pelicula.setDirector(director);
        pelicula.setTitulo(titulo);
        pelicula.setFecha(fecha);

        peliculaService.guardar(pelicula);

        session.setAttribute("mensaje", "Película editada correctamente");
        session.setAttribute("tipoMensaje", "exito");

        return "redirect:/mantenimiento";
    }

    /**
     * Elimina una película.
     *
     * @param id id de la película
     * @param session sesión para mensajes
     * @return redirección a mantenimiento
     */
    @PostMapping("/mantenimiento/borrar")
    public String borrarPelicula(
            @RequestParam Integer id,
            HttpSession session
    ) {
        peliculaService.borrarPorId(id);

        session.setAttribute("mensaje", "Película borrada correctamente");
        session.setAttribute("tipoMensaje", "exito");

        return "redirect:/mantenimiento";
    }
}