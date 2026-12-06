# Practica1: plantilla de CRUD sencillo

## Propósito
Este proyecto nació como una práctica guiada por la documentación de `docs/`. Ahora es la **plantilla base para proyectos nuevos que necesitan un CRUD sencillo, pero bien hecho**.

Uso previsto: pruebas técnicas con tiempo limitado. Por eso la sencillez manda.

Criterio de decisión: ante dos soluciones, elegir la más simple que sea correcta. No agregar capas, librerías ni funciones que un CRUD sencillo no necesite.

El ejemplo trabajado es Empleado/Departamento. Muestra una relación (`Empleado` → `Departamento`), herencia (`EmpleadoPlanilla` y `EmpleadoPorHoras`), DTOs y un reporte. Es ejemplo: un proyecto nuevo lo reemplaza con su dominio.

## Stack
- **Backend** (`backend/`): Spring Boot 4.1.x, Java 21, Maven Wrapper, Spring Data JPA, `JdbcTemplate` para reportes, Bean Validation, Lombok, driver Oracle `ojdbc17`.
- **Frontend** (`frontend/`): Vue 3 (JavaScript, sin TypeScript), Vite, Bootstrap 5 (solo CSS), ESLint + oxlint, Prettier.
- **Base de datos**: Oracle (`XEPDB1`). H2 con perfiles es un extra opcional, no un requisito.
- **Documentación**: `docs/` (guías paso a paso).

## Estructura
```
backend/src/main/java/com/example/backend/
  config/        CorsConfig
  controllers/   Departamento, Empleado, Reporte
  dtos/          EmpleadoDTO, EmpleadosPorDepartamentoDTO
  entities/      Departamento, empleado/ (Empleado abstracta + subclases)
  exceptions/    GlobalExceptionHandler, DatoNoEncontradoException, ValidacionException
  repositories/  *Repository
  services/      *Service
db/                  Scripts SQL de Oracle: 01-esquema.sql y 02-datos.sql (los ejecuta el DBA)
frontend/src/
  components/shared/   BotonBase, InputBase, MensajeBase, TablaBase (reutilizables)
  components/empleado/ EmpleadoForm
  composables/         useEmpleados (estado + llamadas a la API)
  views/               EmpleadosView
docs/                  Guías (README.md es el índice). Reutilizar: nueva-entidad.md y renombrar-proyecto.md
MEJORAS.md             Lista de mejoras pendientes de la plantilla
```

## Convenciones
- **Capas**: controller → service → repository. Sin lógica de negocio en el controller.
- Inyección por constructor, nunca `@Autowired` en campos.
- Nombres de dominio en español; paquetes en plural.
- Errores en JSON: `{campo: mensaje}` para validación y `{error: mensaje}` para el resto. Todos pasan por `GlobalExceptionHandler`: 400 validación, 404 no encontrado, 409 restricción única.
- Una restricción única de la BD se traduce a 409 agregando su nombre al mapa `RESTRICCIONES` de `GlobalExceptionHandler`. Por eso las restricciones llevan nombre explícito en el SQL.
- Frontend: la lógica y las llamadas a la API van en composables, no en los componentes. Los componentes de `shared/` no conocen el dominio.
- Estilo frontend: Prettier (sin punto y coma, comillas simples, 100 columnas). Ejecutar `npm run lint` antes de terminar.

## Comandos
- Backend: `cd backend; ./mvnw spring-boot:run` (compilar: `./mvnw -q compile`). Puerto 8080.
- Frontend: `cd frontend; npm install; npm run dev` (puerto 5173). Verificar con `npm run lint` y `npm run build`.

## Base de datos y credenciales
- Nunca conectarse a producción (`WWW_SIGESA`).
- Las consultas de lectura son libres. INSERT, UPDATE, DELETE, DDL o scripts solo con permiso explícito de la persona en ese momento. El DDL lo ejecuta el DBA.
- No leer ni mostrar `.env`, `~/.ssh`, `~/.m2/settings.xml`, `*.ovpn` ni `~/.dbtools`.
- Las credenciales de la BD local de desarrollo van en `application.properties`, a propósito: la plantilla se usa en pruebas técnicas con tiempo limitado y prima la simplicidad. No usar `.env`.
- El esquema se crea solo ejecutando los scripts de `db/` en la conexión de Oracle. El backend nunca lo crea ni lo modifica (`ddl-auto=none`).

## Cómo trabajar aquí
- Si hay duda sobre el alcance o el diseño, preguntar; no asumir.
- Antes de cambiar código, revisar `MEJORAS.md`. Al aplicar una mejora, marcarla como hecha.
- El código y `docs/` deben coincidir. Si se cambia uno, actualizar el otro en el mismo trabajo.
- No agregar tests, Docker, paginación ni router mientras no se decida explícitamente (están fuera del alcance actual).
