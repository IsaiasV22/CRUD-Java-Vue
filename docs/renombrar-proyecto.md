# Empezar un proyecto nuevo desde la plantilla

Checklist para convertir esta plantilla en un proyecto con otro nombre y otro dominio.

## 1. Copiar

Copiar la carpeta del proyecto **sin** `backend/target/` ni `frontend/node_modules/`. Si es un repositorio nuevo, empezar con `git init`.

## 2. Nombres del proyecto

| Qué                        | Dónde                                              | Valor actual        |
| -------------------------- | -------------------------------------------------- | ------------------- |
| `groupId` y `artifactId`   | `backend/pom.xml`                                  | `com.example` / `backend` |
| Paquete Java               | `backend/src/main/java/com/example/backend/...`    | `com.example.backend` |
| `spring.application.name`  | `backend/src/main/resources/application.properties` | `backend`          |
| `name` del frontend        | `frontend/package.json`                            | `frontend`          |
| Título de la página        | `frontend/index.html` (`<title>`)                  | `Empleados`         |

Para el paquete Java: renombrarlo con el IDE (clic derecho en el paquete → *Rename*), que actualiza los `package` e `import` solo. La clase `BackendApplication` debe quedar en la raíz del paquete.

## 3. Base de datos

1. Crear el usuario de la app ([usuario de la app](base-de-datos/03-usuario-app.md)).
2. Cambiar `spring.datasource.url`, `username` y `password` en `application.properties`.
3. Reemplazar `db/01-esquema.sql` y `db/02-datos.sql` por las tablas del dominio nuevo. Toda restricción con nombre.
4. Ejecutarlos en la conexión de Oracle. El backend no crea tablas.

## 4. Dominio

El ejemplo Empleado/Departamento se reemplaza por el dominio nuevo:

- **Si el dominio es sencillo**, seguir [agregar otra entidad](nueva-entidad.md) y borrar después las clases de ejemplo.
- Borrar lo que no se use: `Reporte*` (si no hay reportes), la herencia de `entities/empleado/` y sus DTOs.
- En `GlobalExceptionHandler`, reemplazar el contenido de `RESTRICCIONES`.

## 5. Frontend

- `frontend/src/config.js`: `API_URL` si el backend cambia de puerto o de ruta.
- `app.cors.allowed-origins` en `application.properties` si el frontend cambia de puerto.
- Renombrar `views/`, `components/<entidad>/` y `composables/` y ajustar `App.vue`.

## 6. Documentación y reglas

- Actualizar `CLAUDE.md` (propósito, estructura) y borrar o reiniciar `MEJORAS.md`.
- Revisar `README.md` y las guías de `docs/` que mencionen el dominio de ejemplo.
- Mover o borrar `docs/origen/enunciado.md` (es el enunciado de la práctica original).

## 7. Verificar

```powershell
cd backend ; ./mvnw -q compile        # compila
cd frontend ; npm run lint ; npm run build
```

Luego la [verificación de punta a punta](integracion/02-verificacion.md).
