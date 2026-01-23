package com.udla.campusqueue.modelo;

import javax.persistence.*;
import javax.validation.constraints.*;

import org.openxava.annotations.*;

@Entity
public class Usuario {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Required
    @NotBlank(message = "El código institucional es obligatorio")
    @Size(min = 3, max = 32, message = "El código institucional debe tener entre 3 y 32 caracteres")
    @Pattern(regexp = "^[A-Za-z0-9._-]+$", message = "Código institucional inválido (solo letras, números, . _ -)")
    @Column(length = 32, unique = true, nullable = false)
    private String codigoInstitucional;

    @Required
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 120, message = "El nombre debe tener entre 3 y 120 caracteres")
    @Column(length = 120, nullable = false)
    private String nombre;

    @Required
    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Correo inválido")
    @Size(max = 160, message = "El correo no puede superar 160 caracteres")
    @Column(length = 160, nullable = false)
    private String correo;

    @Enumerated(EnumType.STRING)
    @Required
    @NotNull(message = "El tipo de usuario es obligatorio")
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
