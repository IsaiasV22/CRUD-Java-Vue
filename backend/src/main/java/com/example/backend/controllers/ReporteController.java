package com.example.backend.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.dtos.EmpleadosPorDepartamentoDTO;
import com.example.backend.services.ReporteService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;

@RequestMapping("/api/reportes")
@RestController
public class ReporteController {
    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @GetMapping("/empleados-por-departamento")
    public List<EmpleadosPorDepartamentoDTO> getEmpleadosPorDepartamento() {
        return reporteService.getEmpleadosPorDepartamento();
    }
}
