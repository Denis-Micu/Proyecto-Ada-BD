package org.poligonosur.api.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

// Entidad de la tabla servicio. Pertenece a una categoría y tiene muchas suscripciones
@Entity
@Table(name = "servicio")
public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_servicio")
    private Integer idServicio;

    // Id de la categoría (puede ser null). Es el que se envía en el JSON al crear o modificar
    @Column(name = "id_categoria")
    private Integer idCategoria;

    private String nombre;

    private String url;

    private String logo;

    // Lado "hijo": no sale en el JSON para no volver a la categoría y entrar en bucle.
    // Solo es de lectura, la columna se guarda con idCategoria
    @ManyToOne
    @JoinColumn(name = "id_categoria", insertable = false, updatable = false)
    @JsonBackReference
    private Categoria categoria;

    // Lado "padre" de la relación con suscripcion
    @OneToMany(mappedBy = "servicio")
    @JsonManagedReference
    private List<Suscripcion> suscripciones;

    // Constructor vacío
    public Servicio() {
    }

    // Constructor con las columnas de la tabla
    public Servicio(Integer idServicio, Integer idCategoria, String nombre, String url, String logo) {
        this.idServicio = idServicio;
        this.idCategoria = idCategoria;
        this.nombre = nombre;
        this.url = url;
        this.logo = logo;
    }

    // Getters y setters

    public Integer getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(Integer idServicio) {
        this.idServicio = idServicio;
    }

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

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public List<Suscripcion> getSuscripciones() {
        return suscripciones;
    }

    public void setSuscripciones(List<Suscripcion> suscripciones) {
        this.suscripciones = suscripciones;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
