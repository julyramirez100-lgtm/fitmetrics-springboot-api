package com.fitmetrics.api.exception;

// Excepcion lanzada cuando se intenta registrar un correo ya existente
public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(String message) {
        super(message);
    }
}
