package org.poligonosur.api.service;

import org.poligonosur.api.entity.Categoria;
import org.poligonosur.api.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Operaciones con las categorías usando el repositorio
@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    // Devuelve todas las categorías
    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    // Busca una categoría por su id. Si no existe, el Optional viene vacío
    public Optional<Categoria> buscarPorId(Integer id) {
        return categoriaRepository.findById(id);
    }

    // Inserta una categoría nueva. El id lo pone la base de datos
    public Categoria guardar(Categoria categoria) {
        categoria.setIdCategoria(null);
        return categoriaRepository.save(categoria);
    }

    // Cambia los datos de una categoría que ya existe. Si no existe, devuelve el Optional vacío
    public Optional<Categoria> actualizar(Integer id, Categoria datos) {
        Optional<Categoria> buscada = categoriaRepository.findById(id);
        if (buscada.isEmpty()) {
            return Optional.empty();
        }
        Categoria categoria = buscada.get();
        categoria.setNombre(datos.getNombre());
        categoria.setColor(datos.getColor());
        return Optional.of(categoriaRepository.save(categoria));
    }

    // Borra una categoría. Devuelve false si no existía.
    // Sus servicios se quedan sin categoría (ON DELETE SET NULL en la tabla)
    public boolean borrar(Integer id) {
        if (!categoriaRepository.existsById(id)) {
            return false;
        }
        categoriaRepository.deleteById(id);
        return true;
    }
}
