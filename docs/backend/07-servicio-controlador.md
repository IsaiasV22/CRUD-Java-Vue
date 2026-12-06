# Backend: servicio y controlador

## Servicio

`services/EmpleadoService.java` tiene la lógica y las transacciones:

```java
@Service
@Transactional
public class EmpleadoService {
    // inyecta EmpleadoRepository y DepartamentoRepository por constructor

    public List<EmpleadoDTO> getEmpleados()                       // listar
    public EmpleadoDTO createEmpleado(EmpleadoDTO dto)            // crear
    public EmpleadoDTO updateEmpleado(Long id, EmpleadoDTO dto)   // actualizar
    public void deleteEmpleado(Long id)                           // eliminar
}
```

- **`@Transactional`** en la clase: cada método es una transacción. Si algo falla a mitad, se deshace todo.
- **Crear** pone `dto.setId(null)`: el id lo asigna la base. Sin esto, un `id` en el cuerpo haría que `save` *actualizara* otro registro.
- **Actualizar** busca el empleado (404 si no existe), rechaza el cambio de tipo ([herencia](06-herencia.md)), pone el `id` de la URL en el DTO y guarda.
- **Eliminar** comprueba que exista (404 si no) y borra.
- Los errores no se devuelven: se **lanzan** (`DatoNoEncontradoException`, `ValidacionException`) y los convierte `GlobalExceptionHandler` ([errores](08-errores.md)). El servicio nunca devuelve `Optional` ni `boolean` para el caso de error.
- `construirEntidad(dto)` valida por tipo, resuelve el departamento y llama a `dto.toEntity()` ([relación](05-relacion.md)).

## Controlador

`controllers/EmpleadoController.java`:

```java
@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    @GetMapping
    public List<EmpleadoDTO> getEmpleados() { ... }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmpleadoDTO createEmpleado(@RequestBody @Valid EmpleadoDTO empleado) { ... }

    @PutMapping("/{id}")
    public EmpleadoDTO updateEmpleado(@PathVariable Long id, @RequestBody @Valid EmpleadoDTO empleado) { ... }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmpleado(@PathVariable Long id) { ... }
}
```

| Verbo   | Ruta                  | Éxito | Cuerpo                |
| ------- | --------------------- | ----- | --------------------- |
| GET     | `/api/empleados`      | 200   | lista de `EmpleadoDTO` |
| POST    | `/api/empleados`      | 201   | el empleado creado     |
| PUT     | `/api/empleados/{id}` | 200   | el empleado actualizado |
| DELETE  | `/api/empleados/{id}` | 204   | vacío                  |

- Todas las rutas empiezan con `/api`.
- `@Valid` activa las validaciones del DTO.
- El controlador solo delega al servicio. Como los errores se lanzan como excepciones, no hay `if` ni `ResponseEntity` que armar.
- Los controladores de solo lectura (`DepartamentoController`, `ReporteController`) siguen el mismo patrón con un único `@GetMapping`.

Siguiente: [errores](08-errores.md).
