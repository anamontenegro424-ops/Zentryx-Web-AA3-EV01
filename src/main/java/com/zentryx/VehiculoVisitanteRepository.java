package com.zentryx;

import org.springframework.data.jpa.repository.JpaRepository;

// Repositorio para gestionar los vehículos de visitantes.
public interface VehiculoVisitanteRepository
        extends JpaRepository<VehiculoVisitante, Long> {
}