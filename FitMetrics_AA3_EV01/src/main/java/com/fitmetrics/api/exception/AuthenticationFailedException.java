package com.fitmetrics.api.exception;

// Excepcion lanzada cuando fallan las credenciales o el usuario esta inactivo
public class AuthenticationFailedException extends RuntimeException {
    public AuthenticationFailedException(String message) {
        super(message);
    }
}
