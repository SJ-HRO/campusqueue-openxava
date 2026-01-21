package com.udla.campusqueue.modelo;

import javax.persistence.*;

import org.openxava.annotations.*;

@Entity
public class Servicio {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Required
    @Column(length = 120, nullable = false, unique = true)
    private String nombre;

    @Stereotype("MEMO")
    private String descripcion;

    @Column(length = 120)
    private String ubicacion;

    @Enumerated(EnumType.STRING)
    @Required
    private EstadoServicio estado = EstadoServicio.ACTIVO;

    @Required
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

