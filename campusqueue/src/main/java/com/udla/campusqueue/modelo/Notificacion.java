package com.udla.campusqueue.modelo;

import java.util.*;

import javax.persistence.*;

import org.openxava.annotations.*;

@Entity
public class Notificacion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @Required
    private Turno turno;

    @Enumerated(EnumType.STRING)
    @Required
    private CanalNotificacion canal = CanalNotificacion.EMAIL;

    @Required
    @Column(length = 160)
    private String destinatario;

    @Required
    @Stereotype("MEMO")
    private String mensaje;

    @Required
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEnvio = new Date();

    @Enumerated(EnumType.STRING)
    @Required
    private EstadoNotificacion estadoEnvio = EstadoNotificacion.PENDIENTE;

    public Long getId() { return id; }
    public Turno getTurno() { return turno; }
    public void setTurno(Turno v) { this.turno = v; }
    public CanalNotificacion getCanal() { return canal; }
    public void setCanal(CanalNotificacion v) { this.canal = v; }
    public String getDestinatario() { return destinatario; }
    public void setDestinatario(String v) { this.destinatario = v; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String v) { this.mensaje = v; }
    public Date getFechaEnvio() { return fechaEnvio; }
    public void setFechaEnvio(Date v) { this.fechaEnvio = v; }
    public EstadoNotificacion getEstadoEnvio() { return estadoEnvio; }
    public void setEstadoEnvio(EstadoNotificacion v) { this.estadoEnvio = v; }
}
