# Backend: DTOs y mapeo

Un **DTO** (*data transfer object*) es la forma que viaja por la API. La entidad es la forma que se guarda en la base. Se mantienen separadas.

## Para qué sirven

- **No exponer la entidad.** Si la API devolviera la entidad, un cambio en la tabla cambiaría la API, y se filtrarían campos internos.
- **Dar a la API la forma que necesita.** Ejemplo: `Empleado` tiene un objeto `departamento`; el DTO solo lleva `departamentoId`.
- **Validar la entrada** con anotaciones (`@NotBlank`, `@Email`, `@Positive`) en un lugar que no es la entidad.

## El más simple: `DepartamentoDTO`

`dtos/DepartamentoDTO.java`:

```java
@Data
@AllArgsConstructor
public class DepartamentoDTO {
    private Long id;
    private String nombre;

    public static DepartamentoDTO from(Departamento d) {
        return new DepartamentoDTO(d.getId(), d.getNombre());
    }
}
```

`from(entidad)` es un método estático que convierte entidad → DTO. Lo usa el servicio:

```java
departamentoRepository.findAll().stream().map(DepartamentoDTO::from).toList();
```

## Dónde vive el mapeo

Decisión de la plantilla: **el mapeo vive en el DTO**, y la dependencia va en un solo sentido (el DTO conoce la entidad; la entidad no conoce el DTO).

| Dirección        | Método                   | Dónde      |
| ---------------- | ------------------------ | ---------- |
| entidad → DTO    | `EmpleadoDTO.from(e)`    | en el DTO  |
| DTO → entidad    | `dto.toEntity()`         | en el DTO  |

Todo lo de un empleado queda en dos clases, se lee de arriba abajo y no hay una tercera clase "mapper" que buscar. No se usa MapStruct: para un puñado de entidades, el mapeo manual es más corto que configurarlo. Podría valer la pena con muchas entidades de muchos campos.

## Un DTO de entrada y de salida

`EmpleadoDTO` se usa para ambas direcciones. Al **entrar** lleva validaciones; al **salir** incluye el campo calculado `salario`:

```java
@NotBlank private String cedula;
@Email    private String correo;
@NotNull  private Long departamentoId;
private double salario;   // solo salida: lo calcula la entidad
```

Los campos `salarioBase`, `horasTrabajadas` y `tarifaPorHora` son opcionales según el tipo ([herencia](06-herencia.md)).

## Un DTO que no es una entidad

`EmpleadosPorDepartamentoDTO` (departamento + cantidad) no corresponde a ninguna tabla: es el resultado de una consulta de reporte ([reportes](09-reportes.md)). No lleva validaciones: solo sale.

## Validar la entrada

`@Valid` en el parámetro del controlador activa las anotaciones del DTO. Si fallan, `GlobalExceptionHandler` responde 400 con `{ campo: mensaje }` ([errores](08-errores.md)).

Siguiente: [relación](05-relacion.md).
