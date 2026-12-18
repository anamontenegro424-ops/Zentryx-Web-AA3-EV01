package com.zentryx;

import org.springframework.data.jpa.repository.JpaRepository;

// Repositorio encargado de gestionar los registros de visitantes.
public interface VisitanteRepository extends JpaRepository<Visitante, Long> {

    // Buscar un visitante por tipo y número de documento.
    Visitante findByTipoDocumentoAndDocumento(
            String tipoDocumento, String documento);
            boolean existsByDocumento(String documento);
}