# Backend: el proyecto

Spring Boot 4 + Java 21 + Maven. El proyecto ya existe en `backend/`; esta guía explica cómo se creó y cómo está organizado.

## 1. Generar en [start.spring.io](https://start.spring.io)

| Campo       | Valor                |
| ----------- | -------------------- |
| Project     | Maven                |
| Language    | Java                 |
| Spring Boot | 4.x (última estable) |
| Group       | `com.example`        |
| Artifact    | `backend`            |
| Packaging   | Jar                  |
| Java        | 21                   |

Dependencias: **Spring Web**, **Spring Data JPA**, **Validation**, **Oracle Driver** y **Lombok**.

Descomprimir como carpeta `backend/` y abrir en VS Code.

## 2. Dependencias en `pom.xml`

Boot 4 nombra el starter web `webmvc`:

```
spring-boot-starter-webmvc
spring-boot-starter-data-jpa        (incluye JdbcTemplate para los reportes)
spring-boot-starter-validation
com.oracle.database.jdbc:ojdbc17    (runtime)
org.projectlombok:lombok            (opcional)
```

No hace falta `spring-boot-starter-data-jdbc`: `data-jpa` ya trae `JdbcTemplate`.

## 3. Paquetes

Bajo `src/main/java/com/example/backend/` (deben colgar del paquete de la clase `@SpringBootApplication`):

```
config/         CorsConfig
controllers/    Departamento, Empleado, Reporte
dtos/           DepartamentoDTO, EmpleadoDTO, EmpleadosPorDepartamentoDTO
entities/       Departamento
entities/empleado/   Empleado (abstracta), EmpleadoPlanilla, EmpleadoPorHoras
exceptions/     GlobalExceptionHandler, DatoNoEncontradoException, ValidacionException
repositories/   DepartamentoRepository, EmpleadoRepository, ReporteRepository
services/       DepartamentoService, EmpleadoService, ReporteService
```

Flujo de una petición: **controlador → servicio → repositorio → base**. Cada capa solo le habla a la siguiente. El controlador no tiene lógica de negocio y nunca expone una entidad: recibe y devuelve DTOs ([DTOs](04-dtos.md)).

## Convenciones

- Inyección por constructor, sin `@Autowired` en campos.
- Nombres de dominio en español; paquetes en plural.
- Lombok: `@Getter` y `@Setter` en entidades; `@Data` solo en DTOs. `@Data` genera `equals` y `hashCode` por todos los campos, lo que da problemas con entidades JPA.

Siguiente: [configuración](02-configuracion.md).
