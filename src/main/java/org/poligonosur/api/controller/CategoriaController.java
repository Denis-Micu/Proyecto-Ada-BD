package org.poligonosur.api.controller;

import org.poligonosur.api.entity.Categoria;
import org.poligonosur.api.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

// Rutas de la API para la tabla categoria
@RestController
@RequestMapping("/gestor/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    // GET /gestor/categorias -> todas las categorías (200)
    @GetMapping
    public ResponseEntity<List<Categoria>> listar() {
        return ResponseEntity.ok(categoriaService.listar());
    }

    // GET /gestor/categorias/{id} -> una categoría (200) o 404 si no existe
    @GetMapping("/{id}")
    public ResponseEntity<Object> buscar(@PathVariable Integer id) {
        Optional<Categoria> categoria = categoriaService.buscarPorId(id);
        if (categoria.isEmpty()) {
            return error(HttpStatus.NOT_FOUND, "No existe la categoría con id " + id);
        }
        return ResponseEntity.ok(categoria.get());
    }

    // POST /gestor/categorias -> crea una categoría (201) o 400 si los datos están mal
    @PostMapping
    public ResponseEntity<Object> crear(@RequestBody Categoria categoria) {
        String fallo = validar(categoria);
        if (fallo != null) {
            return error(HttpStatus.BAD_REQUEST, fallo);
        }
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(categoriaService.guardar(categoria));
        } catch (DataIntegrityViolationException e) {
            // El nombre es UNIQUE en la tabla
            return error(HttpStatus.BAD_REQUEST, "Ya existe una categoría con ese nombre");
        }
    }

    // PUT /gestor/categorias/{id} -> modifica una categoría (200), 404 si no existe o 400 si los datos están mal
    @PutMapping("/{id}")
    public ResponseEntity<Object> actualizar(@PathVariable Integer id, @RequestBody Categoria categoria) {
        String fallo = validar(categoria);
        if (fallo != null) {
            return error(HttpStatus.BAD_REQUEST, fallo);
        }
        try {
            Optional<Categoria> actualizada = categoriaService.actualizar(id, categoria);
            if (actualizada.isEmpty()) {
                return error(HttpStatus.NOT_FOUND, "No existe la categoría con id " + id);
            }
            return ResponseEntity.ok(actualizada.get());
        } catch (DataIntegrityViolationException e) {
            return error(HttpStatus.BAD_REQUEST, "Ya existe una categoría con ese nombre");
        }
    }

    // DELETE /gestor/categorias/{id} -> borra la categoría (204) o 404 si no existe
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> borrar(@PathVariable Integer id) {
        if (!categoriaService.borrar(id)) {
            return error(HttpStatus.NOT_FOUND, "No existe la categoría con id " + id);
        }
        return ResponseEntity.noContent().build();
    }

    // Comprueba los datos antes de guardar. Devuelve el mensaje de error o null si está todo bien
    private String validar(Categoria categoria) {
        if (categoria.getNombre() == null || categoria.getNombre().isBlank()) {
            return "El nombre es obligatorio";
        }
        // Si no mandan color se pone el gris por defecto, igual que en la tabla
        if (categoria.getColor() == null) {
            categoria.setColor("#808080");
        }
        if (!categoria.getColor().matches("^#[0-9A-Fa-f]{6}$")) {
            return "El color tiene que tener el formato #RRGGBB, por ejemplo #FF0000";
        }
        return null;
    }

    // Respuesta de error en JSON: {"error": "mensaje"}
    private ResponseEntity<Object> error(HttpStatus estado, String mensaje) {
        return ResponseEntity.status(estado).body(Map.of("error", mensaje));
    }
}
