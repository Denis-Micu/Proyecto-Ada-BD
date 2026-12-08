package org.poligonosur.api.service;

import org.poligonosur.api.entity.Servicio;
import org.poligonosur.api.repository.CategoriaRepository;
import org.poligonosur.api.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Operaciones con los servicios usando el repositorio
@Service
public class ServicioService {

    @Autowired
    private ServicioRepository servicioRepository;

    // Hace falta para comprobar que la categoría del servicio existe
    @Autowired
    private CategoriaRepository categoriaRepository;

    // Devuelve todos los servicios
    public List<Servicio> listar() {
        return servicioRepository.findAll();
    }

    // Busca un servicio por su id. Si no existe, el Optional viene vacío
    public Optional<Servicio> buscarPorId(Integer id) {
        return servicioRepository.findById(id);
    }

    // Inserta un servicio nuevo. El id lo pone la base de datos
    public Servicio guardar(Servicio servicio) {
        servicio.setIdServicio(null);
        return servicioRepository.save(servicio);
    }

    // Cambia los datos de un servicio que ya existe. Si no existe, devuelve el Optional vacío
    public Optional<Servicio> actualizar(Integer id, Servicio datos) {
        Optional<Servicio> buscado = servicioRepository.findById(id);
        if (buscado.isEmpty()) {
            return Optional.empty();
        }
        Servicio servicio = buscado.get();
        servicio.setIdCategoria(datos.getIdCategoria());
        servicio.setNombre(datos.getNombre());
        servicio.setUrl(datos.getUrl());
        servicio.setLogo(datos.getLogo());
        return Optional.of(servicioRepository.save(servicio));
    }

    // Borra un servicio. Devuelve false si no existía.
    // Si tiene suscripciones la base de datos no deja borrarlo (ON DELETE RESTRICT)
    public boolean borrar(Integer id) {
        if (!servicioRepository.existsById(id)) {
            return false;
        }
        servicioRepository.deleteById(id);
        return true;
    }

    // Comprueba que la categoría existe. Un servicio sin categoría (null) también vale
    public boolean existeCategoria(Integer idCategoria) {
        return idCategoria == null || categoriaRepository.existsById(idCategoria);
    }
}
