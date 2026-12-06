# Agregar otra entidad

Con el proyecto ya funcionando. Ejemplo: una entidad `Producto` (con `nombre` y `codigo` único).

El CRUD completo de referencia es **Empleado**. Para una entidad simple, copiar sus archivos y **quitar** lo que es de empleado: el `tipo` y su herencia ([herencia](backend/06-herencia.md)) y el departamento ([relación](backend/05-relacion.md)). Si la entidad nueva sí tiene una relación o herencia, esas guías dicen cómo.

## 1. Base de datos (`db/`)

Agregar la tabla a `db/01-esquema.sql` (y datos de ejemplo a `02-datos.sql`). **Toda restricción con nombre:**

```sql
create table producto (
    id     number generated always as identity,
    nombre varchar2(100) not null,
    codigo varchar2(20)  not null,
    constraint pk_producto primary key (id),
    constraint uk_producto_codigo unique (codigo)
);
```

En una base ya creada, ejecutar solo lo nuevo. El backend no crea tablas.

## 2. Backend

Crear, por cada capa, un archivo nuevo copiando el equivalente de Empleado:

| Archivo                        | Qué lleva                                                              |
| ------------------------------ | ---------------------------------------------------------------------- |
| `entities/Producto.java`       | `@Entity`, `@Getter`/`@Setter`, `id` y los campos con sus validaciones ([entidad](backend/03-entidad-repositorio.md)) |
| `repositories/ProductoRepository.java` | `extends JpaRepository<Producto, Long>`                        |
| `dtos/ProductoDTO.java`        | los campos, validaciones, `from(entidad)` y `toEntity()` ([DTOs](backend/04-dtos.md)) |
| `services/ProductoService.java` | copiar `EmpleadoService`: `@Transactional`, listar, crear (`setId(null)`), actualizar y eliminar, lanzando `DatoNoEncontradoException("el producto", id)` |
| `controllers/ProductoController.java` | `@RequestMapping("/api/productos")`, igual que `EmpleadoController` ([servicio y controlador](backend/07-servicio-controlador.md)) |

Además, en `GlobalExceptionHandler`, **agregar** una línea a `RESTRICCIONES` por cada restricción única ([errores](backend/08-errores.md)):

```java
private static final Map<String, ErrorCampo> RESTRICCIONES = Map.of(
        "UK_EMPLEADO_CEDULA", new ErrorCampo("cedula", "La cédula ya está registrada"),
        "UK_PRODUCTO_CODIGO", new ErrorCampo("codigo", "El código ya está en uso"));
```

## 3. Frontend

| Copiar                              | Ajustar                                                   |
| ----------------------------------- | --------------------------------------------------------- |
| `composables/useEmpleados.js`       | nombre de la función y la URL (`${API_URL}/productos`)    |
| `components/empleado/EmpleadoForm.vue` | un input por campo y `emptyForm`; quitar tipo y departamento |
| `views/EmpleadosView.vue`           | imports, textos, `columnas` y el mensaje del `confirm`    |

`components/shared/` no se toca. Para ver la nueva pantalla, usar su vista en `App.vue`. Con más de una pantalla conviene agregar `vue-router` (hoy no está instalado).

## No hay que cambiar

`GlobalExceptionHandler` (salvo la línea de la restricción), `DatoNoEncontradoException`, `ValidacionException`, `CorsConfig`, `application.properties` y los componentes de `shared/`.

## Verificar

Seguir la [verificación](integracion/02-verificacion.md) con la ruta nueva: crear, editar, eliminar, repetir el código (409) y probar un id inexistente (404).
