# Backend: relación entre entidades

Un departamento tiene muchos empleados; cada empleado pertenece a un departamento. Es una relación **muchos a uno** (`@ManyToOne`) desde `Empleado`.

## En la base de datos

La tabla `empleado` guarda la clave foránea ([esquema](../base-de-datos/04-esquema.md)):

```sql
departamento_id number not null,
constraint fk_empleado_departamento foreign key (departamento_id) references departamento (id)
```

## En la entidad

`entities/empleado/Empleado.java`:

```java
@ManyToOne
@JoinColumn(name = "departamento_id")
private Departamento departamento;
```

- `@ManyToOne`: muchos empleados apuntan a un departamento.
- `@JoinColumn`: nombre de la columna con la FK.
- Solo `Empleado` conoce a `Departamento`. `Departamento` **no** tiene una lista de empleados: no hace falta para este CRUD y evita bucles al convertir a JSON.

## En el DTO: solo el id

La API no envía el objeto departamento completo, solo `departamentoId`:

```java
@NotNull
private Long departamentoId;
```

- Al **leer**, `EmpleadoDTO.from(e)` copia `e.getDepartamento().getId()`.
- Al **guardar**, el cliente envía el id del departamento elegido.

## En el servicio: resolver el id

`toEntity()` no puede crear el departamento a partir de un número. Lo resuelve el servicio, que sí tiene el repositorio (`EmpleadoService.construirEntidad`):

```java
Departamento departamento = departamentoRepository.findById(dto.getDepartamentoId())
        .orElseThrow(() -> new DatoNoEncontradoException("el departamento", dto.getDepartamentoId()));
Empleado empleado = dto.toEntity();
empleado.setDepartamento(departamento);
```

Si el departamento no existe, responde 404 con `No se encontró el departamento con id: 999`, en lugar de dejar que la base rechace la FK con un error confuso.

## En el frontend: un select

El formulario carga la lista con `GET /api/departamentos` y muestra un `<select>` ([formulario](../frontend/04-formulario.md)). Lo que se guarda es el `id`, lo que se ve es el `nombre`.

## Lo que falta si se permite borrar departamentos

Hoy no hay borrado de departamentos. Si se agrega, borrar uno con empleados viola la FK (`ORA-02292`). Habría que traducirlo a un 409 con un mensaje claro, igual que la cédula repetida ([errores](08-errores.md)).

Siguiente: [herencia](06-herencia.md).
