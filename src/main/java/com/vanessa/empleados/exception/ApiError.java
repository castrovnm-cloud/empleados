package com.vanessa.empleados.exception;

public class ApiError {

    private String field;
    private String message;

    // Para errores generales (ej: NotFoundException)
    public ApiError(String message) {
        this.message = message;
    }

    // Para errores de validación (campo + mensaje)
    public ApiError(String field, String message) {
        this.field = field;
        this.message = message;
    }

    public String getField() {
        return field;
    }

    public String getMessage() {
        return message;
    }
}
