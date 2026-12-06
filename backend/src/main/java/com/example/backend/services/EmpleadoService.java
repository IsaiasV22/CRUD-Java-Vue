package com.example.backend.services;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.dtos.EmpleadoDTO;
import com.example.backend.entities.Departamento;
import com.example.backend.entities.empleado.Empleado;
import com.example.backend.exceptions.DatoNoEncontradoException;
import com.example.backend.exceptions.ValidacionException;
import com.example.backend.repositories.DepartamentoRepository;
import com.example.backend.repositories.EmpleadoRepository;

@Service
@Transactional
public class EmpleadoService {
    private final EmpleadoRepository empleadoRepository;
    private final DepartamentoRepository departamentoRepository;

    public EmpleadoService(EmpleadoRepository empleadoRepository, DepartamentoRepository departamentoRepository) {
        this.empleadoRepository = empleadoRepository;
        this.departamentoRepository = departamentoRepository;
    }

    public List<EmpleadoDTO> getEmpleados() {
        return empleadoRepository.findAll().stream().map(EmpleadoDTO::from).toList();
    }

    public EmpleadoDTO createEmpleado(EmpleadoDTO dto) {
        dto.setId(null); // al crear, el id lo asigna la BD
        final Empleado empleado = construirEntidad(dto);
        return EmpleadoDTO.from(empleadoRepository.save(empleado));
    }

    public EmpleadoDTO updateEmpleado(Long id, EmpleadoDTO dto) {
        Empleado actual = empleadoRepository.findById(id)
                .orElseThrow(() -> new DatoNoEncontradoException("el empleado", id));
        // El tipo define la subclase (herencia SINGLE_TABLE): no se cambia. Para otro tipo, borrar y crear.
        if (!actual.getTipo().equals(dto.getTipo())) {
            throw new ValidacionException(Map.of("tipo", "No se puede cambiar el tipo de un empleado existente"));
        }
        dto.setId(id);
        return EmpleadoDTO.from(empleadoRepository.save(construirEntidad(dto)));
    }

    public void deleteEmpleado(Long id) {
        validarExiste(id);
        empleadoRepository.deleteById(id);
    }

    private void validarExiste(Long id) {
        if (!empleadoRepository.existsById(id)) {
            throw new DatoNoEncontradoException("el empleado", id);
        }
    }

    // Valida los campos según el tipo y asigna el departamento.
    private Empleado construirEntidad(EmpleadoDTO dto) {
        Map<String, String> errores = dto.validarPorTipo();
        if (!errores.isEmpty()) {
            throw new ValidacionException(errores);
        }
        Departamento departamento = departamentoRepository.findById(dto.getDepartamentoId())
                .orElseThrow(() -> new DatoNoEncontradoException("el departamento", dto.getDepartamentoId()));
        Empleado empleado = dto.toEntity();
        empleado.setDepartamento(departamento);
        return empleado;
    }
}
