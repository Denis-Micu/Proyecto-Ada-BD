package org.poligonosur.api.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

// Entidad de la tabla categoria. Una categoría tiene muchos servicios
@Entity
@Table(name = "categoria")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria")
    private Integer idCategoria;

    private String nombre;

    private String color;

    // Lado "padre" de la relación: se muestra en el JSON con sus servicios.
    // Con @JsonManagedReference y @JsonBackReference en Servicio se evita el bucle infinito al pasar a JSON
    @OneToMany(mappedBy = "categoria")
    @JsonManagedReference
    private List<Servicio> servicios;

    // Constructor vacío
    public Categoria() {
    }

    // Constructor con las columnas de la tabla
    public Categoria(Integer idCategoria, String nombre, String color) {
        this.idCategoria = idCategoria;
        this.nombre = nombre;
        this.color = color;
    }

    // Getters y setters

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public List<Servicio> getServicios() {
        return servicios;
    }

    public void setServicios(List<Servicio> servicios) {
        this.servicios = servicios;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
