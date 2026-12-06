package com.example.backend.dtos;

import com.example.backend.entities.empleado.Empleado;
import com.example.backend.entities.empleado.EmpleadoPlanilla;
import com.example.backend.entities.empleado.EmpleadoPorHoras;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class EmpleadoDTO {
    private Long id;

    @NotBlank
    private String cedula;

    @NotBlank
    private String nombre;

    @Email
    private String correo;

    @NotBlank
    private String tipo;

    @Positive
    private Double salarioBase;

    @Positive
    private Double horasTrabajadas;

    @Positive
    private Double tarifaPorHora;

    @NotNull
    private Long departamentoId;

    private double salario;

    /** Errores { campo: mensaje } de los campos obligatorios según el tipo. */
    public Map<String, String> validarPorTipo() {
        Map<String, String> errores = new HashMap<>();
        if ("PLANILLA".equals(tipo)) {
            if (salarioBase == null) {
                errores.put("salarioBase", "es obligatorio");
            }
        } else if ("HORAS".equals(tipo)) {
            if (horasTrabajadas == null) {
                errores.put("horasTrabajadas", "es obligatorio");
            }
            if (tarifaPorHora == null) {
                errores.put("tarifaPorHora", "es obligatorio");
            }
        } else {
            errores.put("tipo", "Tipo de empleado no válido");
        }
        return errores;
    }

    /** Entidad -> DTO. El mapeo vive aquí para que la entidad no dependa del DTO. */
    public static EmpleadoDTO from(Empleado e) {
        EmpleadoDTO dto = new EmpleadoDTO();
        dto.setId(e.getId());
        dto.setCedula(e.getCedula());
        dto.setNombre(e.getNombre());
        dto.setCorreo(e.getCorreo());
        dto.setTipo(e.getTipo());
        dto.setSalario(e.calcularSalario());
        if (e.getDepartamento() != null) {
            dto.setDepartamentoId(e.getDepartamento().getId());
        }
        switch (e) {
            case EmpleadoPlanilla p -> dto.setSalarioBase(p.getSalarioBase());
            case EmpleadoPorHoras h -> {
                dto.setHorasTrabajadas(h.getHorasTrabajadas());
                dto.setTarifaPorHora(h.getTarifaPorHora());
            }
            default -> {
            }
        }
        return dto;
    }

    /** DTO -> entidad. */
    public Empleado toEntity() {
        Empleado e = switch (this.tipo) {
            case "PLANILLA" -> {
                EmpleadoPlanilla p = new EmpleadoPlanilla();
                p.setSalarioBase(this.salarioBase);
                yield p;
            }
            case "HORAS" -> {
                EmpleadoPorHoras h = new EmpleadoPorHoras();
                h.setHorasTrabajadas(this.horasTrabajadas);
                h.setTarifaPorHora(this.tarifaPorHora);
                yield h;
            }
            default -> throw new IllegalArgumentException("Tipo de empleado no válido: " + this.tipo);
        };

        e.setId(this.id);
        e.setCedula(this.cedula);
        e.setNombre(this.nombre);
        e.setCorreo(this.correo);
        return e;
    }
}