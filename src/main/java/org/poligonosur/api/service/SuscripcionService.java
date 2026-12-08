package org.poligonosur.api.service;

import org.poligonosur.api.entity.Suscripcion;
import org.poligonosur.api.repository.ServicioRepository;
import org.poligonosur.api.repository.SuscripcionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Operaciones con las suscripciones usando el repositorio
@Service
public class SuscripcionService {

    @Autowired
    private SuscripcionRepository suscripcionRepository;

    // Hace falta para comprobar que el servicio de la suscripción existe
    @Autowired
    private ServicioRepository servicioRepository;

    // Devuelve todas las suscripciones
    public List<Suscripcion> listar() {
        return suscripcionRepository.findAll();
    }

    // Busca una suscripción por su id. Si no existe, el Optional viene vacío
    public Optional<Suscripcion> buscarPorId(Integer id) {
        return suscripcionRepository.findById(id);
    }

    // Inserta una suscripción nueva. El id lo pone la base de datos
    public Suscripcion guardar(Suscripcion suscripcion) {
        suscripcion.setIdSuscripcion(null);
        return suscripcionRepository.save(suscripcion);
    }

    // Cambia los datos de una suscripción que ya existe. Si no existe, devuelve el Optional vacío
    public Optional<Suscripcion> actualizar(Integer id, Suscripcion datos) {
        Optional<Suscripcion> buscada = suscripcionRepository.findById(id);
        if (buscada.isEmpty()) {
            return Optional.empty();
        }
        Suscripcion suscripcion = buscada.get();
        suscripcion.setIdUsuario(datos.getIdUsuario());
        suscripcion.setIdServicio(datos.getIdServicio());
        suscripcion.setImporte(datos.getImporte());
        suscripcion.setPeriodicidad(datos.getPeriodicidad());
        suscripcion.setFechaInicio(datos.getFechaInicio());
        suscripcion.setProximoPago(datos.getProximoPago());
        suscripcion.setEstado(datos.getEstado());
        suscripcion.setDiasAviso(datos.getDiasAviso());
        suscripcion.setNotas(datos.getNotas());
        return Optional.of(suscripcionRepository.save(suscripcion));
    }

    // Borra una suscripción. Devuelve false si no existía.
    // Sus pagos se borran también (ON DELETE CASCADE en la tabla pago)
    public boolean borrar(Integer id) {
        if (!suscripcionRepository.existsById(id)) {
            return false;
        }
        suscripcionRepository.deleteById(id);
        return true;
    }

    // Comprueba que el servicio existe
    public boolean existeServicio(Integer idServicio) {
        return idServicio != null && servicioRepository.existsById(idServicio);
    }
}
