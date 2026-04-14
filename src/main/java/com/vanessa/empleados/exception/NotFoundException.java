package com.vanessa.empleados.exception;

/**
 * Excepción de negocio para indicar que un recurso no fue encontrado.
 * Se maneja centralizadamente en el GlobalExceptionHandler.
 */
public class NotFoundException extends RuntimeException {

    public NotFoundException(String msg) {
        super(msg);
    }
}