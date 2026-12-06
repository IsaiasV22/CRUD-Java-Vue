# Practica1: plantilla de CRUD sencillo

Plantilla para proyectos que necesitan un CRUD sencillo, pero bien hecho.
Backend con Spring Boot 4 y Java 21, frontend con Vue 3 y Vite, base de datos Oracle.
El ejemplo trabajado es Empleado/Departamento, con relación, herencia, DTOs y un reporte.

## Estructura
- `backend/`: API REST (Spring Boot, Maven).
- `frontend/`: interfaz (Vue 3, Vite, Bootstrap).
- `db/`: scripts SQL de Oracle (`01-esquema.sql`, `02-datos.sql`). Los ejecuta el DBA.
- `docs/`: guías paso a paso. Empiece por [docs/README.md](docs/README.md).
- `MEJORAS.md`: mejoras pendientes de la plantilla.

## Arranque
1. Ejecutar `db/01-esquema.sql` y `db/02-datos.sql` en la conexión de Oracle. El backend no crea ni modifica tablas.
2. Revisar usuario y contraseña en `backend/src/main/resources/application.properties` (valores de desarrollo local).
3. Backend: `cd backend` y `./mvnw spring-boot:run` (puerto 8080).
4. Frontend: `cd frontend`, `npm install` y `npm run dev` (puerto 5173).

## Usar como plantilla
Los pasos para renombrar el paquete, el usuario de base de datos y el dominio están pendientes de documentar (ver `MEJORAS.md`).
