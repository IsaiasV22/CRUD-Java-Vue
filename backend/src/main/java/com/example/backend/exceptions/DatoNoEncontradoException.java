package com.example.backend.exceptions;

public class DatoNoEncontradoException extends RuntimeException {
    public DatoNoEncontradoException(String recurso, Long id) {
        super("No se encontró " + recurso + " con id: " + id);
    }
}
