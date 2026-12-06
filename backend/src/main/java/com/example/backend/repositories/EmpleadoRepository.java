package com.example.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.entities.empleado.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
}
