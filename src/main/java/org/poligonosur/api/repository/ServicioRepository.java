package org.poligonosur.api.repository;

import org.poligonosur.api.entity.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Acceso a la tabla servicio
@Repository
public interface ServicioRepository extends JpaRepository<Servicio, Integer> {
}
