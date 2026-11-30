package com.fitmetrics.api.exception;

/**
 * Excepción lanzada al intentar registrar un usuario con un correo electrónico ya existente.
 */
public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(String message) {
        super(message);
    }
}
