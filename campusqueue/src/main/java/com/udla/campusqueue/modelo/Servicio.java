package com.udla.campusqueue.modelo;

import javax.persistence.*;
import javax.validation.constraints.*;

import org.openxava.annotations.*;

@Entity
public class Servicio {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Required
    @NotBlank(message = "El nombre del servicio es obligatorio")
    @Size(min = 3, max = 120, message = "El nombre del servicio debe tener entre 3 y 120 caracteres")
    @Column(length = 120, nullable = false, unique = true)
    private String nombre;

    @Stereotype("MEMO")
    private String descripcion;

    @Size(max = 120, message = "La ubicación no puede superar 120 caracteres")
    @Column(length = 120)
    private String ubicacion;

    @Enumerated(EnumType.STRING)
    @Required
    @NotNull(message = "El estado del servicio es obligatorio")
    private EstadoServicio estado = EstadoServicio.ACTIVO;

    @Required
    @Min(value = 1, message = "El tiempo promedio debe ser >= 1 minuto")
    @Max(value = 120, message = "El tiempo promedio debe ser <= 120 minutos")
    private int tiempoPromedioAtencionMin = 10;

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String v) { this.ubicacion = v; }
    public EstadoServicio getEstado() { return estado; }
    public void setEstado(EstadoServicio v) { this.estado = v; }
    public int getTiempoPromedioAtencionMin() { return tiempoPromedioAtencionMin; }
    public void setTiempoPromedioAtencionMin(int v) { this.tiempoPromedioAtencionMin = v; }
}


