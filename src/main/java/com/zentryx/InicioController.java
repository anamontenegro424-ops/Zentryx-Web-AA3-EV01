package com.zentryx;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
// Controlador encargado de gestionar el acceso a la página de inicio.
@Controller
public class InicioController {
// Atiende las solicitudes para ingresar a la página principal.
    @GetMapping("/")
    public String inicio() {
        // Redirige al usuario a la página principal del sistema.
        return "redirect:/index.html";
    }
}