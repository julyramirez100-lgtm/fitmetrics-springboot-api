package com.fitmetrics.api.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entidad JPA mapeada a la tabla {@code usuarios} de la base de datos {@code fit_metrics_db}.
 * Almacena los datos de identificación y credenciales de acceso para autenticación.
 */
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer idUsuario;

    @Column(name = "nombre", nullable = false, length = 60)
    private String nombre;

    @Column(name = "apellido", nullable = false, length = 60)
    private String apellido;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    /** Hash SHA-256 de la contraseña del usuario (nunca se almacena en texto plano). */
    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "estado", nullable = false)
    private String estado = "ACTIVO";

    @Column(name = "creado_en", nullable = false)
    private LocalDateTime creadoEn = LocalDateTime.now();

    /** Rol por defecto (1 = ATLETA) requerido por la llave foránea id_rol_fk en MySQL. */
    @Column(name = "id_rol_fk", nullable = false)
    private Integer idRolFk = 1;

    public Usuario() {
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getCreadoEn() {
        return creadoEn;
    }

    public void setCreadoEn(LocalDateTime creadoEn) {
        this.creadoEn = creadoEn;
    }

    public Integer getIdRolFk() {
        return idRolFk;
    }

    public void setIdRolFk(Integer idRolFk) {
        this.idRolFk = idRolFk;
    }
}
