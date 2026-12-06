package com.example.backend.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmpleadosPorDepartamentoDTO {
    private String departamento;
    private int cantidad;
}
