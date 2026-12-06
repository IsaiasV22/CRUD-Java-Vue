# Backend: reportes con `JdbcTemplate`

Un reporte no es una entidad: es el resultado de una consulta (`GROUP BY`, `JOIN`, totales). Para eso, SQL directo con `JdbcTemplate` es más claro que forzar JPA.

Ejemplo: cuántos empleados tiene cada departamento.

## Repositorio

`repositories/ReporteRepository.java`:

```java
@Repository
public class ReporteRepository {
    private final JdbcTemplate jdbc;

    public ReporteRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }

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
```

- `LEFT JOIN`: un departamento sin empleados aparece con cantidad 0. Con `INNER JOIN` desaparecería.
- `COUNT(e.id)` cuenta solo los empleados reales (no cuenta los nulos del `LEFT JOIN`).
- Se usan los nombres reales de tablas y columnas de la base, no los de las clases Java.
- Cada fila se convierte en un DTO con una lambda.
- `JdbcTemplate` ya está disponible: lo trae `spring-boot-starter-data-jpa`.

## Servicio y controlador

Siguen el patrón de siempre: `ReporteService` delega al repositorio y `ReporteController` expone un `GET`:

```java
@RequestMapping("/api/reportes")
@GetMapping("/empleados-por-departamento")
```

Respuesta de `GET /api/reportes/empleados-por-departamento`:

```json
[{"departamento":"Recursos Humanos","cantidad":1},{"departamento":"Ventas","cantidad":2}]
```

## Cuándo usar JPA y cuándo SQL directo

| Situación                                        | Usar          |
| ------------------------------------------------ | ------------- |
| Guardar, leer y borrar entidades                 | JPA           |
| Consultas con agrupaciones, totales o varias tablas | `JdbcTemplate` |

Siguiente: [probar](10-probar.md).
