package com.udla.campusqueue.modelo;

import java.util.*;

import javax.persistence.*;

import org.openxava.annotations.*;

@Entity
public class Turno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @Required
    private Cola cola;

    @ManyToOne(optional = false)
    @Required
    private Usuario usuarioSolicita;

    @ManyToOne
    private Usuario usuarioAtendio;

    @ReadOnly
    @Column(length = 30)
    private String numeroTurno;

    @Enumerated(EnumType.STRING)
    @Required
    private EstadoTurno estado;

    @Required
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaLlamado;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAtencion;

    @ReadOnly
    private int estimacionEsperaMin;

    public void initFecha() {
        if (fechaCreacion == null) {
            fechaCreacion = new Date();
        }
        if (estado == null) {
            estado = EstadoTurno.EN_ESPERA;
        }
    }

    @PrePersist
    public void onCreate() {
        initFecha();

        if (numeroTurno == null || numeroTurno.trim().isEmpty()) {
            String pref = "T";
            if (cola != null && cola.getServicio() != null && cola.getServicio().getNombre() != null) {
                String n = cola.getServicio().getNombre().trim();
                if (!n.isEmpty()) pref = n.substring(0, 1).toUpperCase();
            }
            numeroTurno = pref + "-" + System.currentTimeMillis();
        }

        if (cola != null) {
            estimacionEsperaMin = cola.getTiempoPromedioAtencionMin();
        }
    }

    public Long getId() { return id; }
    public Cola getCola() { return cola; }
    public void setCola(Cola v) { this.cola = v; }
    public Usuario getUsuarioSolicita() { return usuarioSolicita; }
    public void setUsuarioSolicita(Usuario v) { this.usuarioSolicita = v; }
    public Usuario getUsuarioAtendio() { return usuarioAtendio; }
    public void setUsuarioAtendio(Usuario v) { this.usuarioAtendio = v; }
    public String getNumeroTurno() { return numeroTurno; }
    public void setNumeroTurno(String v) { this.numeroTurno = v; }
    public EstadoTurno getEstado() { return estado; }
    public void setEstado(EstadoTurno v) { this.estado = v; }
    public Date getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(Date v) { this.fechaCreacion = v; }
    public Date getFechaLlamado() { return fechaLlamado; }
    public void setFechaLlamado(Date v) { this.fechaLlamado = v; }
    public Date getFechaAtencion() { return fechaAtencion; }
    public void setFechaAtencion(Date v) { this.fechaAtencion = v; }
    public int getEstimacionEsperaMin() { return estimacionEsperaMin; }
    public void setEstimacionEsperaMin(int v) { this.estimacionEsperaMin = v; }
}
