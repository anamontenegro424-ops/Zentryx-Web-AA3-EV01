package com.zentryx;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Controlador REST para consultar y registrar visitantes.
@RestController
@RequestMapping("/api/visitantes")
public class VisitanteApiController {

    private final VisitanteRepository visitanteRepository;

    // Recibe el repositorio para trabajar con los visitantes.
    public VisitanteApiController(VisitanteRepository visitanteRepository) {
        this.visitanteRepository = visitanteRepository;
    }

    // Consulta todos los visitantes registrados.
    @GetMapping
    public List<Visitante> listarVisitantes() {
        return visitanteRepository.findAll();
    }

    // Busca un visitante por tipo y número de documento.
    @GetMapping("/buscar")
    public ResponseEntity<?> buscarVisitante(
            @RequestParam String tipoDocumento,
            @RequestParam String documento) {

        Visitante visitante =
                visitanteRepository.findByTipoDocumentoAndDocumento(
                        tipoDocumento.trim(), documento.trim());

        // Informa cuando no se encuentra el visitante.
        if (visitante == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("mensaje", "Visitante no encontrado."));
        }

        return ResponseEntity.ok(visitante);
    }

    // Registra un nuevo visitante utilizando datos JSON.
    @PostMapping
    public ResponseEntity<?> registrarVisitante(
            @RequestBody Visitante solicitud) {

        // Valida que los campos obligatorios estén completos.
        if (solicitud.getNombre() == null
                || solicitud.getNombre().isBlank()
                || solicitud.getDocumento() == null
                || solicitud.getDocumento().isBlank()
                || solicitud.getTipoDocumento() == null
                || solicitud.getTipoDocumento().isBlank()) {

            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", "Todos los campos son obligatorios."));
        }

        String documento = solicitud.getDocumento().trim();

        // Evita registrar documentos duplicados.
        if (visitanteRepository.existsByDocumento(documento)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("mensaje", "El documento ya está registrado."));
        }

        // Construye y guarda el nuevo visitante.
        Visitante nuevoVisitante = new Visitante(
                solicitud.getNombre().trim(),
                documento,
                solicitud.getTipoDocumento().trim(),
                null
        );

        Visitante guardado = visitanteRepository.save(nuevoVisitante);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of(
                        "mensaje", "Visitante registrado correctamente.",
                        "id", guardado.getId()
                ));
    }
}