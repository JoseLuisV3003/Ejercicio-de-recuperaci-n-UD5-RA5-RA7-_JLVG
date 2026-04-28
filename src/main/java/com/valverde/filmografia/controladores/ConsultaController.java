//José Luis Valverde Gallego
//Recuperación UD5 - EJERCICIO CONSULTA DIRECTORES CINE CON SPRING Y MVC

package com.valverde.filmografia.controladores;

import com.valverde.filmografia.modelos.Pelicula;
import com.valverde.filmografia.servicios.PeliculaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Controlador que gestiona la consulta de películas por director
 */
@Controller
public class ConsultaController {

    /** Servicio que gestiona las operaciones relacionadas con películas */
    private final PeliculaService service;

    /**
     * Constructor del controlador
     *
     * @param service servicio de películas encargado de la lógica de negocio
     */
    public ConsultaController(PeliculaService service) {
        this.service = service;
    }

    /**
     * Muestra el formulario de consulta.
     *
     * @param session sesión HTTP del usuario
     * @return nombre de la vista "consulta"
     */
    @GetMapping("/consulta")
    public String mostrarFormulario(Model model, HttpSession session) {

        if (session.getAttribute("directoresConsultados") == null) {
            session.setAttribute("directoresConsultados", new ArrayList<String>());
        }

        model.addAttribute("mostrarFormulario", true);
        return "consulta";
    }

    /**
     * Busca películas por el nombre de un director
     *
     * @param director nombre del director a buscar
     * @param model modelo para enviar los resultados
     * @param session sesión HTTP del usuario
     * @return nombre de la vista "consulta"
     */
    @GetMapping("/consulta/buscar")
    public String buscarPorDirector(
            @RequestParam String director,
            Model model,
            HttpSession session
    ) {
        List<Pelicula> peliculas = service.buscarPorDirector(director);

        List<String> directores = (List<String>) session.getAttribute("directoresConsultados");

        if (directores == null) {
            directores = new ArrayList<>();
        }

        directores.add(director);

        session.setAttribute("directoresConsultados", directores);

        model.addAttribute("director", director);
        model.addAttribute("peliculas", peliculas);
        model.addAttribute("mostrarResultados", true);
        model.addAttribute("preguntarContinuar", true);

        return "consulta";
    }

    /**
     * Finaliza la consulta y muestra un resumen.
     *
     * @param model modelo para enviar datos
     * @param session sesión HTTP
     * @return nombre de la vista "consulta"
     */
    @GetMapping("/consulta/finalizar")
    public String finalizarConsulta(Model model, HttpSession session) {

        List<String> directores = (List<String>) session.getAttribute("directoresConsultados");

        model.addAttribute("directores", directores);
        model.addAttribute("mostrarResumen", true);

        session.invalidate();

        return "consulta";
    }
}