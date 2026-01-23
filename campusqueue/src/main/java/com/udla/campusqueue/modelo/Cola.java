package com.udla.campusqueue.modelo;

import javax.persistence.*;
import javax.validation.constraints.*;

import org.openxava.annotations.*;

@Entity
public class Cola {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @Required
    private Servicio servicio;

    @Required
    @NotBlank(message = "El nombre de la cola es obligatorio")
    @Size(min = 3, max = 120, message = "El nombre de la cola debe tener entre 3 y 120 caracteres")
    @Column(length = 120, nullable = false)
    private String nombreCola;

    @Enumerated(EnumType.STRING)
    @Required
    @NotNull(message = "El estado de la cola es obligatorio")
    private EstadoCola estado = EstadoCola.ABIERTA;

    @Required
    @Min(value = 1, message = "El tiempo promedio debe ser >= 1 minuto")
    @Max(value = 120, message = "El tiempo promedio debe ser <= 120 minutos")
    private int tiempoPromedioAtencionMin = 10;

    public Long getId() { return id; }
    public Servicio getServicio() { return servicio; }
    public void setServicio(Servicio v) { this.servicio = v; }
    public String getNombreCola() { return nombreCola; }
    public void setNombreCola(String v) { this.nombreCola = v; }
    public EstadoCola getEstado() { return estado; }
    public void setEstado(EstadoCola v) { this.estado = v; }
    public int getTiempoPromedioAtencionMin() { return tiempoPromedioAtencionMin; }
    public void setTiempoPromedioAtencionMin(int v) { this.tiempoPromedioAtencionMin = v; }
}
