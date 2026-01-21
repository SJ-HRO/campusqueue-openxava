package com.udla.campusqueue.modelo;

import javax.persistence.*;

import org.openxava.annotations.*;

@Entity
public class Cola {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @Required
    private Servicio servicio;

    @Required
    @Column(length = 120, nullable = false)
    private String nombreCola;

    @Enumerated(EnumType.STRING)
    @Required
    private EstadoCola estado = EstadoCola.ABIERTA;

    @Required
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
