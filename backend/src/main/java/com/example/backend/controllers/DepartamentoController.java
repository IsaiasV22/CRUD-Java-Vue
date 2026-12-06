package com.example.backend.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.example.backend.dtos.DepartamentoDTO;
import com.example.backend.services.DepartamentoService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class DepartamentoController {
    private final DepartamentoService departamentoService;

    public DepartamentoController(DepartamentoService departamentoService) {
        this.departamentoService = departamentoService;
    }

    @GetMapping("/api/departamentos")
    public List<DepartamentoDTO> getDepartamentos() {
        return departamentoService.getDepartamentos();
    }
}
