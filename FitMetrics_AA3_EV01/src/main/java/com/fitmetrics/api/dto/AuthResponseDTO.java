package com.fitmetrics.api.dto;

// Datos de respuesta para los endpoints de registro e inicio de sesion
public class AuthResponseDTO {

    private boolean autenticado;
    private String mensaje;
    private Integer idUsuario;
    private String nombreCompleto;
    private String email;
    private String tokenSesion;

    public AuthResponseDTO(
            boolean autenticado,
            String mensaje,
            Integer idUsuario,
            String nombreCompleto,
            String email,
            String tokenSesion) {
        this.autenticado = autenticado;
        this.mensaje = mensaje;
        this.idUsuario = idUsuario;
        this.nombreCompleto = nombreCompleto;
        this.email = email;
        this.tokenSesion = tokenSesion;
    }

    public boolean isAutenticado() {
        return autenticado;
    }

    public String getMensaje() {
        return mensaje;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getEmail() {
        return email;
    }

    public String getTokenSesion() {
        return tokenSesion;
    }
}
