package org.poligonosur.api.controller;

import org.poligonosur.api.entity.Servicio;
import org.poligonosur.api.service.ServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

// Rutas de la API para la tabla servicio
@RestController
@RequestMapping("/gestor/servicios")
public class ServicioController {

    @Autowired
    private ServicioService servicioService;

    // GET /gestor/servicios -> todos los servicios (200)
    @GetMapping
    public ResponseEntity<List<Servicio>> listar() {
        return ResponseEntity.ok(servicioService.listar());
    }

    // GET /gestor/servicios/{id} -> un servicio (200) o 404 si no existe
    @GetMapping("/{id}")
    public ResponseEntity<Object> buscar(@PathVariable Integer id) {
        Optional<Servicio> servicio = servicioService.buscarPorId(id);
        if (servicio.isEmpty()) {
            return error(HttpStatus.NOT_FOUND, "No existe el servicio con id " + id);
        }
        return ResponseEntity.ok(servicio.get());
    }

    // POST /gestor/servicios -> crea un servicio (201) o 400 si los datos están mal
    @PostMapping
    public ResponseEntity<Object> crear(@RequestBody Servicio servicio) {
        String fallo = validar(servicio);
        if (fallo != null) {
            return error(HttpStatus.BAD_REQUEST, fallo);
        }
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(servicioService.guardar(servicio));
        } catch (DataIntegrityViolationException e) {
            // El nombre es UNIQUE en la tabla
            return error(HttpStatus.BAD_REQUEST, "Ya existe un servicio con ese nombre");
        }
    }

    // PUT /gestor/servicios/{id} -> modifica un servicio (200), 404 si no existe o 400 si los datos están mal
    @PutMapping("/{id}")
    public ResponseEntity<Object> actualizar(@PathVariable Integer id, @RequestBody Servicio servicio) {
        String fallo = validar(servicio);
        if (fallo != null) {
            return error(HttpStatus.BAD_REQUEST, fallo);
        }
        try {
            Optional<Servicio> actualizado = servicioService.actualizar(id, servicio);
            if (actualizado.isEmpty()) {
                return error(HttpStatus.NOT_FOUND, "No existe el servicio con id " + id);
            }
            return ResponseEntity.ok(actualizado.get());
        } catch (DataIntegrityViolationException e) {
            return error(HttpStatus.BAD_REQUEST, "Ya existe un servicio con ese nombre");
        }
    }

    // DELETE /gestor/servicios/{id} -> borra el servicio (204), 404 si no existe
    // o 400 si tiene suscripciones (la tabla no deja borrarlo)
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> borrar(@PathVariable Integer id) {
        try {
            if (!servicioService.borrar(id)) {
                return error(HttpStatus.NOT_FOUND, "No existe el servicio con id " + id);
            }
            return ResponseEntity.noContent().build();
        } catch (DataIntegrityViolationException e) {
            return error(HttpStatus.BAD_REQUEST, "No se puede borrar el servicio porque tiene suscripciones");
        }
    }

    // Comprueba los datos antes de guardar. Devuelve el mensaje de error o null si está todo bien
    private String validar(Servicio servicio) {
        if (servicio.getNombre() == null || servicio.getNombre().isBlank()) {
            return "El nombre es obligatorio";
        }
        if (!servicioService.existeCategoria(servicio.getIdCategoria())) {
            return "No existe la categoría con id " + servicio.getIdCategoria();
        }
        return null;
    }

    // Respuesta de error en JSON: {"error": "mensaje"}
    private ResponseEntity<Object> error(HttpStatus estado, String mensaje) {
        return ResponseEntity.status(estado).body(Map.of("error", mensaje));
    }
}
