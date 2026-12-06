package com.example.backend.exceptions;

import java.util.Map;

public class ValidacionException extends RuntimeException {
    private final Map<String, String> errores;

    public ValidacionException(Map<String, String> errores) {
        super("Datos no válidos");
        this.errores = errores;
    }

    public Map<String, String> getErrores() {
        return errores;
    }
}
