package com.example.backend.entities.empleado;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@DiscriminatorValue("HORAS")
public class EmpleadoPorHoras extends Empleado {
    @Positive
    private double horasTrabajadas;

    @Positive
    private double tarifaPorHora;

    @Override
    public String getTipo() {
        return "HORAS";
    }

    @Override
    public double calcularSalario() {
        return horasTrabajadas * tarifaPorHora;
    }
}
