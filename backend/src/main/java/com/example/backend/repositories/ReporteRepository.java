package com.example.backend.repositories;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.backend.dtos.EmpleadosPorDepartamentoDTO;

@Repository
public class ReporteRepository {
    private final JdbcTemplate jdbc;

    public ReporteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<EmpleadosPorDepartamentoDTO> empleadosPorDepartamento() {
        String sql = """
                SELECT d.nombre, COUNT(e.id) AS cantidad
                FROM departamento d
                LEFT JOIN empleado e ON e.departamento_id = d.id
                GROUP BY d.nombre
                """;
        return jdbc.query(sql,
                (rs, rowNum) -> new EmpleadosPorDepartamentoDTO(rs.getString("nombre"), rs.getInt("cantidad")));
    }
}
