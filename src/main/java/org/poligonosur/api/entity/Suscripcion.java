package org.poligonosur.api.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

// Entidad de la tabla suscripcion. Cada suscripción es de un servicio
@Entity
@Table(name = "suscripcion")
public class Suscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_suscripcion")
    private Integer idSuscripcion;

    // La tabla usuario no está en la API, así que solo se guarda su id
    @Column(name = "id_usuario")
    private Integer idUsuario;

    // Id del servicio. Es el que se envía en el JSON al crear o modificar
    @Column(name = "id_servicio")
    private Integer idServicio;

    // BigDecimal porque en la tabla es DECIMAL(10,2)
    private BigDecimal importe;

    // MENSUAL, TRIMESTRAL, SEMESTRAL o ANUAL
    private String periodicidad;

    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;

    @Column(name = "proximo_pago")
    private LocalDate proximoPago;

    // ACTIVA, PAUSADA o CANCELADA
    private String estado;

    @Column(name = "dias_aviso")
    private Integer diasAviso;

    private String notas;

    // Lado "hijo": no sale en el JSON para no entrar en bucle con el servicio.
    // Solo es de lectura, la columna se guarda con idServicio
    @ManyToOne
    @JoinColumn(name = "id_servicio", insertable = false, updatable = false)
    @JsonBackReference
    private Servicio servicio;

    // Constructor vacío
    public Suscripcion() {
    }

    // Constructor con las columnas de la tabla
    public Suscripcion(Integer idSuscripcion, Integer idUsuario, Integer idServicio, BigDecimal importe,
                       String periodicidad, LocalDate fechaInicio, LocalDate proximoPago, String estado,
                       Integer diasAviso, String notas) {
        this.idSuscripcion = idSuscripcion;
        this.idUsuario = idUsuario;
        this.idServicio = idServicio;
        this.importe = importe;
        this.periodicidad = periodicidad;
        this.fechaInicio = fechaInicio;
        this.proximoPago = proximoPago;
        this.estado = estado;
        this.diasAviso = diasAviso;
        this.notas = notas;
    }

    // Getters y setters

    public Integer getIdSuscripcion() {
        return idSuscripcion;
    }

    public void setIdSuscripcion(Integer idSuscripcion) {
        this.idSuscripcion = idSuscripcion;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Integer getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(Integer idServicio) {
        this.idServicio = idServicio;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    public void setImporte(BigDecimal importe) {
        this.importe = importe;
    }

    public String getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(String periodicidad) {
        this.periodicidad = periodicidad;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getProximoPago() {
        return proximoPago;
    }

    public void setProximoPago(LocalDate proximoPago) {
        this.proximoPago = proximoPago;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Integer getDiasAviso() {
        return diasAviso;
    }

    public void setDiasAviso(Integer diasAviso) {
        this.diasAviso = diasAviso;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }

    @Override
    public String toString() {
        return "Suscripción " + idSuscripcion;
    }
}
