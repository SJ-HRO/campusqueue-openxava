package com.udla.campusqueue.modelo;

import javax.persistence.*;

import org.openxava.annotations.*;

@Entity
public class Usuario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Required
    @Column(length = 32, unique = true, nullable = false)
    private String codigoInstitucional;

    @Required
    @Column(length = 120, nullable = false)
    private String nombre;

    @Required
    @Column(length = 160, nullable = false)
    private String correo;

    @Enumerated(EnumType.STRING)
    @Required
    private TipoUsuario tipoUsuario;

    @Required
    private boolean activo = true;

    public Long getId() { return id; }
    public String getCodigoInstitucional() { return codigoInstitucional; }
    public void setCodigoInstitucional(String v) { this.codigoInstitucional = v; }
    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
    public String getCorreo() { return correo; }
    public void setCorreo(String v) { this.correo = v; }
    public TipoUsuario getTipoUsuario() { return tipoUsuario; }
    public void setTipoUsuario(TipoUsuario v) { this.tipoUsuario = v; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean v) { this.activo = v; }
}
