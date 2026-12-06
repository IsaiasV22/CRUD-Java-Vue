package com.example.backend.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.backend.dtos.EmpleadosPorDepartamentoDTO;
import com.example.backend.repositories.ReporteRepository;

@Service
public class ReporteService {
    private final ReporteRepository reporteRepository;

    public ReporteService(ReporteRepository reporteRepository) {
        this.reporteRepository = reporteRepository;
    }

    public List<EmpleadosPorDepartamentoDTO> getEmpleadosPorDepartamento() {
        return reporteRepository.empleadosPorDepartamento();
    }
}
