# Backend: entidad y repositorio

La entidad más simple del proyecto es `Departamento`: una tabla con `id` y `nombre`.

`entities/Departamento.java`:

```java
@Getter
@Setter
@Entity
public class Departamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nombre;
}
```

- `@Entity`: la clase se mapea a la tabla `departamento` (el nombre de la clase, en minúsculas y con guion bajo para las mayúsculas internas).
- `@GeneratedValue(IDENTITY)`: el id lo asigna la base (`generated always as identity`). Nunca se envía al insertar.
- `@NotBlank`: validación de Bean Validation. Hibernate la comprueba antes de guardar.
- `@Getter` y `@Setter` de Lombok. **No usar `@Data` en entidades JPA**: genera `equals`/`hashCode` por todos los campos, y con relaciones o proxies da resultados inesperados.
- La entidad no sabe nada de DTOs ni de HTTP.

## Repositorio

`repositories/DepartamentoRepository.java`:

```java
public interface DepartamentoRepository extends JpaRepository<Departamento, Long> {
}
```

Vacío: `JpaRepository` ya trae `findAll`, `findById`, `save`, `deleteById`, `existsById`. Spring crea la implementación. Se agregan métodos solo cuando hace falta una consulta propia (por ejemplo `findByNombre`).

## Y ahora, ¿cómo llega al navegador?

La entidad no se devuelve directamente: se convierte a un DTO. Es la siguiente guía.

Siguiente: [DTOs](04-dtos.md).
