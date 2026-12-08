package org.poligonosur.api.controller;

import org.poligonosur.api.entity.Suscripcion;
import org.poligonosur.api.service.SuscripcionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

// Rutas de la API para la tabla suscripcion
@RestController
@RequestMapping("/gestor/suscripciones")
public class SuscripcionController {

    @Autowired
    private SuscripcionService suscripcionService;

    // GET /gestor/suscripciones -> todas las suscripciones (200)
    @GetMapping
    public ResponseEntity<List<Suscripcion>> listar() {
        return ResponseEntity.ok(suscripcionService.listar());
    }

    // GET /gestor/suscripciones/{id} -> una suscripción (200) o 404 si no existe
    @GetMapping("/{id}")
    public ResponseEntity<Object> buscar(@PathVariable Integer id) {
        Optional<Suscripcion> suscripcion = suscripcionService.buscarPorId(id);
        if (suscripcion.isEmpty()) {
            return error(HttpStatus.NOT_FOUND, "No existe la suscripción con id " + id);
        }
        return ResponseEntity.ok(suscripcion.get());
    }

    // POST /gestor/suscripciones -> crea una suscripción (201) o 400 si los datos están mal
    @PostMapping
    public ResponseEntity<Object> crear(@RequestBody Suscripcion suscripcion) {
        String fallo = validar(suscripcion);
        if (fallo != null) {
            return error(HttpStatus.BAD_REQUEST, fallo);
        }
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(suscripcionService.guardar(suscripcion));
        } catch (DataIntegrityViolationException e) {
            // Lo único que no se comprueba antes es el usuario (su tabla no está en la API)
            return error(HttpStatus.BAD_REQUEST, "No existe el usuario con id " + suscripcion.getIdUsuario());
        }
    }

    // PUT /gestor/suscripciones/{id} -> modifica una suscripción (200), 404 si no existe o 400 si los datos están mal
    @PutMapping("/{id}")
    public ResponseEntity<Object> actualizar(@PathVariable Integer id, @RequestBody Suscripcion suscripcion) {
        String fallo = validar(suscripcion);
        if (fallo != null) {
            return error(HttpStatus.BAD_REQUEST, fallo);
        }
        try {
            Optional<Suscripcion> actualizada = suscripcionService.actualizar(id, suscripcion);
            if (actualizada.isEmpty()) {
                return error(HttpStatus.NOT_FOUND, "No existe la suscripción con id " + id);
            }
            return ResponseEntity.ok(actualizada.get());
        } catch (DataIntegrityViolationException e) {
            return error(HttpStatus.BAD_REQUEST, "No existe el usuario con id " + suscripcion.getIdUsuario());
        }
    }

    // DELETE /gestor/suscripciones/{id} -> borra la suscripción y sus pagos (204) o 404 si no existe
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> borrar(@PathVariable Integer id) {
        if (!suscripcionService.borrar(id)) {
            return error(HttpStatus.NOT_FOUND, "No existe la suscripción con id " + id);
        }
        return ResponseEntity.noContent().build();
    }

    // Comprueba los datos antes de guardar. Devuelve el mensaje de error o null si está todo bien
    private String validar(Suscripcion s) {
        if (s.getIdUsuario() == null) {
            return "El idUsuario es obligatorio";
        }
        if (!suscripcionService.existeServicio(s.getIdServicio())) {
            return "No existe el servicio con id " + s.getIdServicio();
        }
        if (s.getImporte() == null || s.getImporte().compareTo(BigDecimal.ZERO) < 0) {
            return "El importe es obligatorio y no puede ser negativo";
        }
        if (s.getPeriodicidad() == null || !List.of("MENSUAL", "TRIMESTRAL", "SEMESTRAL", "ANUAL").contains(s.getPeriodicidad())) {
            return "La periodicidad tiene que ser MENSUAL, TRIMESTRAL, SEMESTRAL o ANUAL";
        }
        if (s.getFechaInicio() == null || s.getProximoPago() == null) {
            return "La fechaInicio y el proximoPago son obligatorios (formato AAAA-MM-DD)";
        }
        // Si no mandan estado ni días de aviso se ponen los de por defecto, igual que en la tabla
        if (s.getEstado() == null) {
            s.setEstado("ACTIVA");
        }
        if (!List.of("ACTIVA", "PAUSADA", "CANCELADA").contains(s.getEstado())) {
            return "El estado tiene que ser ACTIVA, PAUSADA o CANCELADA";
        }
        if (s.getDiasAviso() == null) {
            s.setDiasAviso(7);
        }
        if (s.getDiasAviso() < 0) {
            return "Los días de aviso no pueden ser negativos";
        }
        return null;
    }

    // Respuesta de error en JSON: {"error": "mensaje"}
    private ResponseEntity<Object> error(HttpStatus estado, String mensaje) {
        return ResponseEntity.status(estado).body(Map.of("error", mensaje));
    }
}
