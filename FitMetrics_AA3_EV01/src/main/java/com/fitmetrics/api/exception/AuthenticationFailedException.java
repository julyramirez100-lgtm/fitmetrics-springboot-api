package com.fitmetrics.api.exception;

/**
 * Excepción lanzada cuando las credenciales de inicio de sesión son incorrectas
 * o el usuario no se encuentra activo.
 */
public class AuthenticationFailedException extends RuntimeException {
    public AuthenticationFailedException(String message) {
        super(message);
    }
}
