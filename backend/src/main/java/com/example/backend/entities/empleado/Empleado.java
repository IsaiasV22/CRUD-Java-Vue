package com.example.backend.entities.empleado;

import com.example.backend.entities.Departamento;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo", discriminatorType = DiscriminatorType.STRING)
public abstract class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    @NotBlank
    private String cedula;

    @Column(nullable = false)
    @NotBlank
    private String nombre;

    @Email
    private String correo;

    @ManyToOne
    @JoinColumn(name = "departamento_id")
    private Departamento departamento;

    /** PLANILLA u HORAS. Es el valor del discriminador de la columna `tipo`; no es un campo persistido. */
    public abstract String getTipo();

    public abstract double calcularSalario();

    /**
     * Calcula el salario con un bono adicional.
     * Recibe el porcentaje no decimal, por ejemplo 10 para un 10%
     *
     * @param porcentajeBono el porcentaje del bono
     * @return el salario total con el bono
     */
    public double calcularSalario(double porcentajeBono) {
        double salarioBase = calcularSalario();
        double bono = salarioBase * (porcentajeBono / 100);
        return salarioBase + bono;
    }
}
