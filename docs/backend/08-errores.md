# Backend: manejo de errores

Un solo lugar convierte las excepciones en respuestas HTTP: `exceptions/GlobalExceptionHandler.java` (`@RestControllerAdvice`). Ningún controlador ni servicio arma respuestas de error.

## Formatos

Hay dos formas de cuerpo, y el frontend las distingue:

- `{ "campo": "mensaje" }`: error de un campo. El formulario lo muestra bajo ese input.
- `{ "error": "mensaje" }`: error general. El formulario lo muestra como un aviso.

## Tabla de casos

| Caso                                  | Excepción                         | Código | Cuerpo |
| ------------------------------------- | --------------------------------- | ------ | ------ |
| Campo inválido (`@Valid`)             | `MethodArgumentNotValidException` | 400    | `{ campo: mensaje }` |
| Regla propia (campos por tipo, cambio de tipo) | `ValidacionException`    | 400    | `{ campo: mensaje }` |
| JSON mal formado                      | `HttpMessageNotReadableException` | 400    | `{ error: ... }` |
| Registro no existe                    | `DatoNoEncontradoException`       | 404    | `{ error: "No se encontró el empleado con id: 5" }` |
| Restricción conocida (cédula repetida) | `DataIntegrityViolationException` | 409    | `{ cedula: "La cédula ya está registrada" }` |
| Otra violación de la base             | `DataIntegrityViolationException` | 400    | `{ error: "No se pudo guardar el dato" }` |

## Excepciones propias

- `DatoNoEncontradoException(String recurso, Long id)`: el servicio la lanza cuando un `findById` o `existsById` no encuentra nada. El mensaje incluye el recurso: `"el empleado"`, `"el departamento"`.
- `ValidacionException(Map<String,String> errores)`: para reglas que las anotaciones no pueden expresar.

## 409: una restricción única de la base

Cuando se viola `uk_empleado_cedula`, Oracle lanza un error cuyo mensaje contiene el nombre de la restricción. El handler lo busca en un mapa:

```java
// Clave: nombre de la restricción en mayúsculas.
private static final Map<String, ErrorCampo> RESTRICCIONES = Map.of(
        "UK_EMPLEADO_CEDULA", new ErrorCampo("cedula", "La cédula ya está registrada"));
```

Por eso **toda restricción lleva nombre en `db/01-esquema.sql`**. Con un nombre generado (`SYS_C008236`) no habría cómo reconocerla.

Para una restricción nueva: darle nombre en el SQL y agregar una línea al mapa (`Map.of` admite hasta 10 pares; con más, usar `Map.ofEntries`).

## Agregar un caso nuevo

1. Crear la excepción (si no sirve alguna existente).
2. Agregar un `@ExceptionHandler` en `GlobalExceptionHandler` con su código y su cuerpo (`{campo: msg}` o `{error: msg}`).
3. Lanzarla desde el servicio.

Siguiente: [reportes](09-reportes.md).
