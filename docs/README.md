# Plantilla CRUD: Oracle + Spring Boot + Vue

Guías para entender, levantar y reutilizar esta plantilla: un CRUD sencillo, pero bien hecho.
El ejemplo trabajado es **Empleado / Departamento**: una relación, herencia, DTOs y un reporte.

Las guías explican el porqué y muestran los fragmentos clave. **El código real es la fuente de verdad**: cada guía indica en qué archivo está.

## Índice

| Área          | Guías |
| ------------- | ----- |
| Base de datos | [Oracle en Docker](base-de-datos/01-oracle-docker.md) o [Oracle instalado](base-de-datos/02-oracle-instalado.md) → [usuario de la app](base-de-datos/03-usuario-app.md) → [esquema](base-de-datos/04-esquema.md) |
| Backend       | [proyecto](backend/01-proyecto.md) → [configuración](backend/02-configuracion.md) → [entidad y repositorio](backend/03-entidad-repositorio.md) → [DTOs](backend/04-dtos.md) → [relación](backend/05-relacion.md) → [herencia](backend/06-herencia.md) → [servicio y controlador](backend/07-servicio-controlador.md) → [errores](backend/08-errores.md) → [reportes](backend/09-reportes.md) → [probar](backend/10-probar.md) |
| Frontend      | [proyecto](frontend/01-proyecto.md) → [componentes base](frontend/02-componentes-base.md) → [tabla](frontend/03-tabla.md) → [formulario](frontend/04-formulario.md) → [composables y vista](frontend/05-composable-vista.md) |
| Integración   | [CORS](integracion/01-cors.md) → [verificación](integracion/02-verificacion.md) |
| Reutilizar    | [Agregar otra entidad](nueva-entidad.md) · [Empezar un proyecto nuevo](renombrar-proyecto.md) |

## Requisitos previos

| Herramienta                                | Verificar con        |
| ------------------------------------------ | -------------------- |
| Java 21                                    | `java -version`      |
| Maven (o usar `mvnw`)                      | `mvn -v`             |
| Node + npm                                 | `node -v` y `npm -v` |
| Docker (solo para Oracle en Docker)        | `docker version`     |
| SQL Developer (app o extensión de VS Code) | abre y conecta       |

## Estructura del proyecto

```
Practica1/
├── backend/     # Spring Boot (puerto 8080)
├── db/          # scripts SQL de Oracle: 01-esquema.sql y 02-datos.sql
├── frontend/    # Vue + Vite (puerto 5173)
├── docs/        # estas guías (origen/ guarda el enunciado de la práctica)
├── CLAUDE.md    # reglas del proyecto para Claude Code
└── MEJORAS.md   # lista de mejoras de la plantilla
```

## Reglas de la plantilla

- **El backend nunca crea ni modifica el esquema** (`ddl-auto=none`). La base se crea ejecutando `db/` en la conexión de Oracle.
- Todas las rutas empiezan con `/api`.
- Las credenciales de la BD local van en `application.properties`. No hay `.env`.
- Lo sencillo gana: no se agregan capas ni librerías que un CRUD no necesite.

## Arranque diario (todo ya creado)

```powershell
docker start oracle-db          # solo si Oracle corre en Docker

cd backend                      # terminal 1
./mvnw spring-boot:run

cd frontend                     # terminal 2
npm run dev
```

Abrir `http://localhost:5173`.
