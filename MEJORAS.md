# Mejoras de la plantilla

Lista de mejoras para que Practica1 sirva como plantilla de CRUD sencillo y bien hecho.
Marcar `[x]` al aplicar. Prioridad: **A** alta, **M** media, **B** baja.
Fuente: exploración inicial del proyecto. Todo está por confirmar con el usuario antes de aplicarse.

## 1. Backend: correcciones

- [x] **A** `GlobalExceptionHandler.RESTRICCIONES` contiene `UK_USUARIO_EMAIL` (residuo de otro proyecto). Reemplazarlo por la restricción real de cédula.
- [x] **A** El UNIQUE de cédula en `backend/schema.sql` no tiene nombre; Oracle genera `SYS_C...` y la duplicada da 400 en vez de 409. Nombrarlo (`uk_empleado_cedula`).
- [x] **A** `createEmpleado` no anula `dto.id`; un `save` con id podría actualizar otro registro.
- [x] **A** `updateEmpleado`: el cambio de tipo PLANILLA↔HORAS se bloquea con 400 (decisión 1). El select de tipo del formulario se deshabilita al editar.
- [x] **A** Dos estilos de 404 mezclados (`Optional`/`boolean` en el servicio y `DatoNoEncontradoException`). Unificar en la excepción, con mensaje que incluya el nombre del recurso.
- [x] **A** `POST` devuelve 200; debe ser 201. Revisar que `DELETE` sea 204 y que los docs lo digan.
- [x] **A** ~~Contraseña de Oracle en texto plano~~: descartado. Las credenciales locales quedan en `application.properties` por sencillez (decisión 4).
- [x] **A** `ddl-auto=update` convive con el script SQL. Ahora `ddl-auto=none`: el esquema se crea solo ejecutando `db/`.
- [x] **M** `@Data` en entidades JPA genera `equals/hashCode` problemáticos. Usar `@Getter`/`@Setter`.
- [x] **M** Dependencia circular entidad↔DTO: el mapeo vive en el DTO (`EmpleadoDTO.from(entidad)` y `toEntity()`), en un solo sentido. Sin MapStruct ni clase mapper.
- [x] **M** `DepartamentoController` devuelve la entidad directamente; usar DTO por consistencia.
- [x] **M** `double` primitivo en entidades hijas: se mantiene; la BD garantiza los campos por tipo con `ck_empleado_campos` (en `db/01-esquema.sql`).
- [x] **M** Validaciones sin efecto en `EmpleadosPorDepartamentoDTO` (es DTO de salida). Quitarlas.
- [x] **M** Sin `@Transactional` en los servicios y `open-in-view=true`. Agregar `@Transactional` y poner `open-in-view=false`.
- [x] **M** `Empleado.tipo` ya no es un campo: `getTipo()` abstracto en cada subclase (el discriminador lo maneja JPA).
- [x] **B** ~~`CorsConfig` explícito~~: descartado, Spring responde el preflight y acepta cualquier cabecera por defecto.
- [x] **B** `pom.xml` limpio: sin bloques vacíos y sin `data-jdbc` (`data-jpa` ya trae `JdbcTemplate`).

## 2. Frontend

- [x] **A** `http://localhost:8080` fijo en `useEmpleados.js` y `EmpleadoForm.vue`. Centralizar (constante o `VITE_API_URL`).
- [x] **A** `EmpleadoForm` carga departamentos con un `fetch` directo y sin manejo de errores. Moverlo a un composable.
- [x] **A** Falta confirmación de borrado.
- [x] **M** Errores de red en `agregar`/`actualizar` no muestran mensaje claro; quitar `console.log`.
- [x] **M** `!=` laxo en `lista.value.filter(...)`; usar `!==`.
- [x] **M** Al cambiar de tipo no se limpian los campos del otro tipo.
- [x] **M** Los `select` de tipo y departamento no usan `InputBase`; marcado duplicado.
- [x] **M** `TablaBase` no recibe `columnas`; muestra nombres crudos (`departamentoId`, `salarioBase`).
- [x] **B** `TablaBase.vue` usa comillas dobles y punto y coma; unificar con Prettier.
- [x] **B** `index.html` con `<title>Vite App</title>` y `lang=""`; `style.css` vacío y sin importar.
- [x] **B** `frontend/README.md` genérico (título `.`); `vueDevTools` activo en la config base.

## 3. Base de datos

- [x] **A** Mover `backend/schema.sql` a `db/` en la raíz y separarlo en `01-esquema.sql` y `02-datos.sql` (decisión 3).
- [x] **M** `CHECK` de coherencia tipo/campos (`ck_empleado_campos`) agregado a `db/01-esquema.sql`. **Pendiente aplicarlo en la BD de Docker.**
- [x] **M** Esquema y datos separados en `db/01-esquema.sql` y `02-datos.sql`.
- [x] **B** Migraciones (Flyway): descartado, solo scripts en `db/`.

## 4. Limpieza de la plantilla

- [x] **A** No hay `.gitignore` en la raíz. Crearlo (incluir `config/`, `target/`, `node_modules/`).
- [x] **A** No hay README raíz. Crear uno corto: qué es, cómo arrancar, enlace a `docs/`.
- [x] **M** Mover `enunciado.md` a `docs/origen/`; no es parte de la plantilla.
- [x] **M** Quitar o ignorar `.github/modernize/`, `backend/HELP.md`, `backend/.vscode/NEWLY_CREATED_BY_SPRING_INITIALIZR`.
- [x] **M** Checklist de renombrado: `docs/renombrar-proyecto.md`.
- [x] **M** Agregar prefijo `/api` a las rutas (decisión 2) y actualizar el frontend.
- [ ] **B** `.vscode/settings.json` en la raíz: decidir si se conserva.

## 5. Extra opcional

- [ ] **B** Perfil H2 (`application-h2.properties` + `data.sql`) para arrancar sin Oracle. Oracle sigue siendo el destino principal.

## 6. Documentación (`docs/`)

Desalineación actual entre docs y código:

| Tema | Docs dicen | Código real |
|---|---|---|
| Paquete | `com.practica.backend` | `com.example.backend` |
| Carpeta de entidades | `models/` | `entities/` |
| Entidad | `Entidad` genérica, sin DTO | `Empleado` con DTO y herencia |
| Excepción 404 | `RecursoNoEncontradoException` | `DatoNoEncontradoException` |
| Rutas | `/entidades` | `/empleados`, `/departamentos`, `/reportes/...` |
| Usuario de BD | `APP_USER` | `practica1` |
| Perfiles | `h2` y `oracle` | un solo `application.properties` |
| Script SQL | `db/schema.sql` | `backend/schema.sql` |
| Composable | `editar` | `actualizar` |
| Formulario | `FormEntidad` | `EmpleadoForm` |

- [x] **A** Alinear los 19 archivos de `docs/` con el código real, una vez aplicadas las mejoras de arriba.
- [x] **A** Guía nueva: modelo con relación (`@ManyToOne`, FK, `departamentoId` en el DTO).
- [x] **A** Guía nueva: herencia (`SINGLE_TABLE`, discriminador, DTO por tipo, validación por tipo).
- [x] **A** Guía nueva: DTOs y mapeo (cuándo usarlos y dónde mapear).
- [x] **M** Guía nueva: validación y errores (`backend/08-errores.md`; la validación por tipo está en `06-herencia.md`) (Bean Validation, reglas de negocio, 400/404/409).
- [x] **M** Guía nueva: reportes con `JdbcTemplate`.
- [x] **M** Guía nueva frontend: formulario con select dependiente y carga de catálogos.
- [x] **M** Actualizar `nueva-entidad.md` con el flujo real, incluida la línea de `RESTRICCIONES`.
- [x] **B** Cubrir en las guías: `@Transactional`, borrado con FK.

## Estado de la BD local (conexión `oracle-practica1`)

- Hecho: tablas `empleado` y `departamento` borradas y recreadas con `db/01-esquema.sql` y `02-datos.sql`. Ahora la BD coincide con los scripts (`UK_EMPLEADO_CEDULA`, `CK_EMPLEADO_TIPO`, `FK_EMPLEADO_DEPARTAMENTO`, PK con nombre; 4 empleados y 3 departamentos de ejemplo).

## Decisiones tomadas

1. **Cambio de tipo (PLANILLA↔HORAS):** se bloquea (400). Para otro tipo se borra y se crea de nuevo. Se descartó soportarlo (UPDATE nativo del discriminador): demasiado para el objetivo.
2. **Prefijo de rutas:** `/api`, sin versión (`/api/v1` se agrega solo si aparecen clientes externos). Pendiente de confirmar si prefiere `/api/v1`.
3. **SQL:** carpeta `db/` en la raíz, con `01-esquema.sql` y `02-datos.sql`. Lo ejecuta el DBA; Spring no lo corre.
4. **Credenciales:** quedan en `application.properties` (BD local de desarrollo). Sin `.env` ni variables de entorno: prima la simplicidad para pruebas técnicas.
6. **Esquema:** solo por scripts de `db/` ejecutados en la conexión de Oracle. El backend no crea tablas (`ddl-auto=none`).
5. **`enunciado.md`:** se mueve a `docs/origen/`.
