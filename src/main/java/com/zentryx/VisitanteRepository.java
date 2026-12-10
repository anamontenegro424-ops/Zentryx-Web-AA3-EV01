package com.zentryx;

import org.springframework.data.jpa.repository.JpaRepository;
// Repositorio encargado de gestionar los registros de visitantes.
public interface VisitanteRepository extends JpaRepository<Visitante, Long> {
    // JpaRepository proporciona operaciones para guardar, consultar y eliminar visitantes.
}
