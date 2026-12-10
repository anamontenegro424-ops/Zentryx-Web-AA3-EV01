package com.zentryx;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
// Controlador encargado de gestionar el registro de visitantes.
@Controller
// Constructor que recibe el repositorio mediante inyección de dependencias.
public class RegistroController {
// Repositorio utilizado para guardar la información en MySQL.
    private final VisitanteRepository visitanteRepository;

    public RegistroController(VisitanteRepository visitanteRepository) {
        this.visitanteRepository = visitanteRepository;
    }
// Recibe los datos enviados desde el formulario de registro.
    @PostMapping("/registrar")
    @ResponseBody
    public String registrar(
            @RequestParam String nombre,
            @RequestParam String documento,
            @RequestParam(required = false) String placa) {
// Crea un nuevo visitante con los datos recibidos.
        Visitante visitante = new Visitante(nombre, documento, placa);
// Guarda el registro del visitante en la base de datos.
        visitanteRepository.save(visitante);

        return "Visitante registrado correctamente: "
                + nombre
                + " - Documento: " + documento
                + " - Placa: " + placa;
    }
}