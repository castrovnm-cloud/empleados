package com.vanessa.empleados.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // ====== ERROR DE NEGOCIO (NOT FOUND) ======
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<List<ApiError>> handleNotFound(NotFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(List.of(new ApiError(ex.getMessage())));
    }

    // ====== ERRORES DE VALIDACIÓN ======
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ApiError>> handleValidation(MethodArgumentNotValidException ex) {

        List<ApiError> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> new ApiError(err.getField(), err.getDefaultMessage()))
                .toList();

        return ResponseEntity.badRequest().body(errors);
    }
}
