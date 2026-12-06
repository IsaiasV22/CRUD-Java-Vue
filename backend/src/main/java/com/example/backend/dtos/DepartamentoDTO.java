package com.example.backend.dtos;

import com.example.backend.entities.Departamento;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DepartamentoDTO {
    private Long id;
    private String nombre;

    public static DepartamentoDTO from(Departamento d) {
        return new DepartamentoDTO(d.getId(), d.getNombre());
    }
}
