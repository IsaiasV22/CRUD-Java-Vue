package com.example.backend.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 400: validación -> { campo: mensaje }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex) {
        Map<String, String> mapa = new HashMap<>();
        for (FieldError fE : ex.getBindingResult().getFieldErrors()) {
            mapa.put(fE.getField(), fE.getDefaultMessage());
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mapa);
    }

    // 400: validación manual (campos que dependen del tipo) -> { campo: mensaje }
    @ExceptionHandler(ValidacionException.class)
    public ResponseEntity<Map<String, String>> handleValidacionException(ValidacionException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getErrores());
    }

    // 400: JSON mal formado o con tipos incorrectos -> { error: mensaje }
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handleNotReadable(HttpMessageNotReadableException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "El cuerpo de la solicitud no es válido"));
    }

    private record ErrorCampo(String campo, String mensaje) {
    }

    // Clave: nombre de la restricción en mayúsculas.
    private static final Map<String, ErrorCampo> RESTRICCIONES = Map.of(
            "UK_EMPLEADO_CEDULA", new ErrorCampo("cedula", "La cédula ya está registrada"));

    // 409 si la restricción es conocida; si no, 400 genérico
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> handleDataIntegrityViolationException(
            DataIntegrityViolationException ex) {
        String causa = ex.getMostSpecificCause().getMessage();
        Map<String, String> mapa = new HashMap<>();

        if (causa != null) {
            for (Map.Entry<String, ErrorCampo> entrada : RESTRICCIONES.entrySet()) {
                if (causa.toUpperCase().contains(entrada.getKey())) {
                    ErrorCampo error = entrada.getValue();
                    mapa.put(error.campo(), error.mensaje());
                    return ResponseEntity.status(HttpStatus.CONFLICT).body(mapa);
                }
            }
        }

        mapa.put("error", "No se pudo guardar el dato");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(mapa);
    }

    // 404
    @ExceptionHandler(DatoNoEncontradoException.class)
    public ResponseEntity<Map<String, String>> handleDatoNoEncontradoException(
            DatoNoEncontradoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", ex.getMessage()));
    }
}
