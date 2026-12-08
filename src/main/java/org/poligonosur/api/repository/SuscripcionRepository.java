package org.poligonosur.api.repository;

import org.poligonosur.api.entity.Suscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Acceso a la tabla suscripcion
@Repository
public interface SuscripcionRepository extends JpaRepository<Suscripcion, Integer> {
}
