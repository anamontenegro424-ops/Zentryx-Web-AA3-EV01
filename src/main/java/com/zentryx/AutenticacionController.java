package com.zentryx;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Expone los servicios web para el registro y la autenticación.
@RestController
@RequestMapping("/api/auth")
public class AutenticacionController {

    private final AutenticacionService autenticacionService;

    // Recibe el servicio encargado de procesar las credenciales.
    public AutenticacionController(AutenticacionService autenticacionService) {
        this.autenticacionService = autenticacionService;
    }

    // Recibe los datos y registra un usuario nuevo.
    @PostMapping("/registro")
    public ResponseEntity<Map<String, String>> registrar(
            @RequestBody RegistroUsuarioRequest solicitud) {

        try {
            String mensaje = autenticacionService.registrarUsuario(solicitud);

            return ResponseEntity.ok(Map.of("mensaje", mensaje));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("mensaje", e.getMessage()));
        }
    }

    // Recibe el correo y la contraseña para iniciar sesión.
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> iniciarSesion(
            @RequestBody LoginRequest solicitud) {

        try {
            String mensaje = autenticacionService.iniciarSesion(solicitud);

            return ResponseEntity.ok(Map.of("mensaje", mensaje));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("mensaje", e.getMessage()));
        }
    }
}