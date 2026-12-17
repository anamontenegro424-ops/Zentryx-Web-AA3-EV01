package com.zentryx;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

// Gestiona las consultas de usuarios en la base de datos.
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    // Busca un usuario mediante su correo electrónico.
    Optional<Usuario> findByCorreo(String correo);

    // Comprueba si el correo ya está registrado.
    boolean existsByCorreo(String correo);

    // Comprueba si el documento ya está registrado.
    boolean existsByDocumento(String documento);
}