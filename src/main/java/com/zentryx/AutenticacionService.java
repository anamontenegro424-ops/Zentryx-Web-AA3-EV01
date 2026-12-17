package com.zentryx;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

// Contiene la lógica para registrar usuarios y autenticar sus credenciales.
@Service
public class AutenticacionService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    // Recibe las herramientas necesarias para trabajar con usuarios y contraseñas.
    public AutenticacionService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Registra un usuario nuevo en la base de datos.
    public String registrarUsuario(RegistroUsuarioRequest solicitud) {

        // Verifica que los datos obligatorios estén completos.
        if (solicitud == null
                || solicitud.getNombre() == null || solicitud.getNombre().isBlank()
                || solicitud.getApellido() == null || solicitud.getApellido().isBlank()
                || solicitud.getDocumento() == null || solicitud.getDocumento().isBlank()
                || solicitud.getCorreo() == null || solicitud.getCorreo().isBlank()
                || solicitud.getContrasena() == null || solicitud.getContrasena().isBlank()) {
            throw new IllegalArgumentException("Todos los campos son obligatorios.");
        }

        String correo = solicitud.getCorreo().trim().toLowerCase();
        String documento = solicitud.getDocumento().trim();

        // Evita registrar correos o documentos que ya existen.
        if (usuarioRepository.existsByCorreo(correo)) {
            throw new IllegalArgumentException("El correo ya está registrado.");
        }

        if (usuarioRepository.existsByDocumento(documento)) {
            throw new IllegalArgumentException("El documento ya está registrado.");
        }

        // Construye el nuevo usuario con los datos recibidos.
        Usuario usuario = new Usuario();
        usuario.setNombre(solicitud.getNombre().trim());
        usuario.setApellido(solicitud.getApellido().trim());
        usuario.setDocumento(documento);
        usuario.setCorreo(correo);

        // Protege la contraseña antes de guardarla.
        usuario.setContrasena(passwordEncoder.encode(solicitud.getContrasena()));

        // Asigna el rol Vigilante como rol inicial.
        usuario.setIdRol(1);

        usuarioRepository.save(usuario);

        return "Usuario registrado correctamente.";
    }

    // Comprueba si el correo y la contraseña corresponden a un usuario registrado.
    public String iniciarSesion(LoginRequest solicitud) {

        // Verifica que se hayan recibido las credenciales.
        if (solicitud == null
                || solicitud.getCorreo() == null || solicitud.getCorreo().isBlank()
                || solicitud.getContrasena() == null || solicitud.getContrasena().isBlank()) {
            throw new IllegalArgumentException("Error en la autenticación.");
        }

        String correo = solicitud.getCorreo().trim().toLowerCase();

        // Busca el usuario y comprueba la contraseña protegida.
        Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() ->
                        new IllegalArgumentException("Error en la autenticación."));

        if (!passwordEncoder.matches(
                solicitud.getContrasena(), usuario.getContrasena())) {
            throw new IllegalArgumentException("Error en la autenticación.");
        }

        return "Autenticación satisfactoria.";
    }
}