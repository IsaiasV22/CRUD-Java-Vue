# Esquema de la base de datos

Los scripts viven en `db/`, en la raíz del proyecto, y **los ejecuta una persona** conectada como el usuario de la app. El backend nunca crea ni modifica tablas (`spring.jpa.hibernate.ddl-auto=none`).

| Script             | Contenido                              |
| ------------------ | -------------------------------------- |
| `db/01-esquema.sql` | tablas y restricciones                 |
| `db/02-datos.sql`   | datos de ejemplo (opcional)            |

Ejecutarlos en orden. Con SQL Developer o SQLcl: abrir el archivo y correrlo como script (F5).

## Cómo está armado `01-esquema.sql`

Dos tablas: `departamento` y `empleado`. Puntos que importan:

```sql
create table empleado (
    id               number generated always as identity,
    cedula           varchar2(20)  not null,
    ...
    tipo             varchar2(10)  not null,
    salario_base     number(12, 2),
    horas_trabajadas number(6, 2),
    tarifa_por_hora  number(10, 2),
    departamento_id  number        not null,
    constraint pk_empleado primary key (id),
    constraint uk_empleado_cedula unique (cedula),
    constraint ck_empleado_tipo check (tipo in ('PLANILLA', 'HORAS')),
    constraint ck_empleado_campos check ( ... ),
    constraint fk_empleado_departamento foreign key (departamento_id) references departamento (id)
);
```

- **Toda restricción lleva nombre.** Si no, Oracle genera uno (`SYS_C008236`) y el backend no puede reconocerlo: una cédula repetida respondería 400 genérico en vez de 409 (ver [errores](../backend/08-errores.md)).
- **`ck_empleado_campos`** exige los campos de cada tipo y deja vacíos los del otro. El código Java asume que, si el empleado es PLANILLA, `salario_base` no es nulo; esta restricción lo garantiza.
- **Una sola tabla para toda la herencia** (`SINGLE_TABLE`): las columnas de ambos tipos conviven y la columna `tipo` indica cuál es ([herencia](../backend/06-herencia.md)).
- `generated always as identity` crea una secuencia; por eso el usuario necesita `CREATE SEQUENCE`.

## Correspondencia SQL ↔ Java

| En el script                        | En el código                                          |
| ----------------------------------- | ----------------------------------------------------- |
| tabla `empleado`                    | clase `Empleado` (con `EmpleadoPlanilla` y `EmpleadoPorHoras`) |
| `generated always as identity`      | `@GeneratedValue(strategy = GenerationType.IDENTITY)` |
| `number`                            | `Long`                                                |
| `varchar2`                          | `String`                                              |
| `not null`                          | `@NotBlank` / `@NotNull` y `@Column(nullable = false)` |
| `uk_empleado_cedula`                | entrada en `RESTRICCIONES` de `GlobalExceptionHandler` |
| `fk_empleado_departamento`          | `@ManyToOne` + `@JoinColumn(name = "departamento_id")` |

Un nombre compuesto en Java (`salarioBase`) corresponde a la columna `salario_base`.

## Empezar de cero o rehacer las tablas

Para recrear todo en una base de pruebas: borrar primero `empleado` (tiene la FK) y luego `departamento`, y volver a ejecutar los dos scripts.

```sql
drop table empleado;
drop table departamento;
```

## Errores frecuentes

| Error       | Causa                                      | Arreglo                                      |
| ----------- | ------------------------------------------ | -------------------------------------------- |
| `ORA-00955` | la tabla ya existe                         | no repetir el script; borrar antes si se quiere rehacer |
| `ORA-00001` | los datos de ejemplo ya estaban insertados | omitir `02-datos.sql`                        |
| `ORA-01031` | falta un privilegio                        | [usuario de la app](03-usuario-app.md)       |
| `ORA-02290` | un dato viola `ck_empleado_campos`         | revisar que los campos coincidan con el tipo |

Siguiente: [backend](../backend/01-proyecto.md).
