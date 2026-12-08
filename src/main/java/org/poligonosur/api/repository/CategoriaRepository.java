package org.poligonosur.api.repository;

import org.poligonosur.api.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Acceso a la tabla categoria. JpaRepository ya trae findAll, findById, save, deleteById...
@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}
