package com.example.backend.entities.empleado;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@DiscriminatorValue("PLANILLA")
public class EmpleadoPlanilla extends Empleado {
    @Positive
    private double salarioBase;

    @Override
    public String getTipo() {
        return "PLANILLA";
    }

    @Override
    public double calcularSalario() {
        return salarioBase;
    }
}
