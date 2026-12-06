package com.example.backend.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.backend.dtos.DepartamentoDTO;
import com.example.backend.repositories.DepartamentoRepository;

@Service
public class DepartamentoService {
    private final DepartamentoRepository departamentoRepository;

    public DepartamentoService(DepartamentoRepository departamentoRepository) {
        this.departamentoRepository = departamentoRepository;
    }

    public List<DepartamentoDTO> getDepartamentos() {
        return departamentoRepository.findAll().stream().map(DepartamentoDTO::from).toList();
    }
}
