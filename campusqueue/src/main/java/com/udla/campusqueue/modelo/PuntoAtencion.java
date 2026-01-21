package com.udla.campusqueue.modelo;

import javax.persistence.*;

import org.openxava.annotations.*;

@Entity
public class PuntoAtencion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @Required
    private Servicio servicio;

    @Required
    @Column(length = 20, nullable = false, unique = true)
    private String codigo;

    @Column(length = 120)
    private String ubicacion;

    @Enumerated(EnumType.STRING)
    @Required
    private EstadoPunto estado = EstadoPunto.DISPONIBLE;

    public Long getId() { return id; }
    public Servicio getServicio() { return servicio; }
    public void setServicio(Servicio v) { this.servicio = v; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String v) { this.codigo = v; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String v) { this.ubicacion = v; }
    public EstadoPunto getEstado() { return estado; }
    public void setEstado(EstadoPunto v) { this.estado = v; }
}
