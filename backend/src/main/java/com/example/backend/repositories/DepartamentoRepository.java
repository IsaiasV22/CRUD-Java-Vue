package com.example.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.entities.Departamento;

public interface DepartamentoRepository extends JpaRepository<Departamento, Long> {
}
