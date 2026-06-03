package com.hotel.reservas.exception;

/**
 * Excepción personalizada para errores de reglas de negocio (HTTP 400).
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }
}
