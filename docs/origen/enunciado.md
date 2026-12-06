# Prueba técnica de práctica: Sistema de Gestión de Empleados (versión ajustada)

**Duración:** 3 horas
**Tecnologías:** Java 17+, Spring Boot 3, Spring Data JPA, JDBC, Oracle, Vue 3
**IDE:** Visual Studio Code
**Supuesto:** la instancia de Oracle ya está disponible; solo debe verificar que la conexión funcione.

## Contexto

Una empresa necesita una aplicación sencilla para administrar a sus empleados. Hay dos tipos de empleados. Los **empleados de planilla** reciben un salario mensual fijo. Los **empleados por horas** reciben un pago según las horas trabajadas y una tarifa por hora. Cada empleado pertenece a un departamento.

Construya un backend con un CRUD de empleados y un frontend mínimo que lo consuma.

## Distribución de tiempo sugerida

| Bloque                                            | Tiempo |
| ------------------------------------------------- | ------ |
| Parte 0: Configuración y verificación del entorno | 15 min |
| Parte 1: Base de datos                            | 15 min |
| Parte 2: Modelo orientado a objetos               | 25 min |
| Parte 3: CRUD en Spring Boot                      | 40 min |
| Parte 4: Consulta con JDBC                        | 10 min |
| Parte 5: Frontend en Vue                          | 45 min |
| Parte 6: Prueba de punta a punta y README         | 15 min |
| Margen para imprevistos                           | 15 min |

## Parte 0: Configuración (15 min)

1. Verifique la conexión a Oracle desde un cliente. Por ejemplo, ejecute `SELECT 1 FROM DUAL`.
2. Cree el proyecto Spring Boot con Spring Initializr. Incluya estas dependencias: Web, Data JPA, JDBC, Validation y Oracle Driver.
3. Configure la conexión en `application.properties` y confirme que la aplicación arranca.
4. Cree el proyecto Vue con Vite (`npm create vue@latest`) y confirme que levanta.

## Parte 1: Base de datos (15 min)

Entregue un script `schema.sql` con lo siguiente.

1. La tabla **DEPARTAMENTO** tiene un id (PK, `IDENTITY`) y un nombre (no nulo).
2. La tabla **EMPLEADO** tiene estos campos:
   - id (PK, `IDENTITY`)
   - cédula (única y no nula)
   - nombre (no nulo)
   - correo
   - tipo (`PLANILLA` o `HORAS`, validado con un `CHECK`)
   - salario base (puede ser nulo)
   - horas trabajadas (puede ser nulo)
   - tarifa por hora (puede ser nulo)
   - id del departamento (FK)
3. Inserte 3 departamentos y 4 empleados de ejemplo, con al menos uno de cada tipo.

## Parte 2: Modelo orientado a objetos (25 min)

1. Cree una clase abstracta `Empleado` con los atributos comunes y un método abstracto `calcularSalario()`.
2. Cree las subclases `EmpleadoPlanilla` y `EmpleadoPorHoras`. Cada una implementa `calcularSalario()` con su regla:
   - Para el empleado de planilla, el salario es igual al salario base.
   - Para el empleado por horas, el salario es igual a las horas multiplicadas por la tarifa.
3. Agregue en `Empleado` la **sobrecarga** `calcularSalario(double porcentajeBono)`. Este método reutiliza `calcularSalario()` y le suma el bono.
4. Mapee la jerarquía con JPA usando `@Inheritance(strategy = SINGLE_TABLE)` y `@DiscriminatorColumn(name = "TIPO")`.

## Parte 3: CRUD en Spring Boot (40 min)

Organice el proyecto en los paquetes `model`, `dto`, `repository`, `service` y `controller`.

| Método | Ruta                  | Descripción                                  |
| ------ | --------------------- | -------------------------------------------- |
| GET    | `/api/departamentos`  | Lista los departamentos                      |
| GET    | `/api/empleados`      | Lista los empleados con su salario calculado |
| POST   | `/api/empleados`      | Crea un empleado                             |
| PUT    | `/api/empleados/{id}` | Actualiza un empleado                        |
| DELETE | `/api/empleados/{id}` | Elimina un empleado                          |

**Requisitos:**

- Use un solo `EmpleadoDTO` plano con un campo `tipo`. El servicio decide qué subclase instanciar según ese campo.
- El salario del listado se obtiene llamando a `calcularSalario()` sobre cada `Empleado`, sin preguntar por el tipo concreto. Así se aplica el **polimorfismo**.
- Agregue validaciones básicas con Bean Validation: `@NotBlank` en cédula y nombre, y `@Positive` en los montos.
- Si se pide un id que no existe, la API responde con 404.
- Habilite CORS para el frontend.

## Parte 4: Consulta con JDBC (10 min)

Cree el endpoint `GET /api/reportes/empleados-por-departamento` usando `JdbcTemplate`, sin JPA. Debe devolver el nombre de cada departamento y la cantidad de empleados que tiene. Use un `GROUP BY` simple.

## Parte 5: Frontend en Vue (45 min)

1. Una tabla con los empleados que muestre la cédula, el nombre, el tipo y el salario.
2. Un formulario para crear y editar empleados. Según el tipo seleccionado, se muestra el campo de salario base o los campos de horas y tarifa (con `v-if`). El departamento se elige de un `select` que se llena desde la API.
3. Un botón para eliminar con confirmación.

No se evalúa el diseño visual. Puede usar `fetch` o `axios`.

## Parte 6: Cierre (15 min)

- Pruebe el flujo completo desde el navegador: crear, editar, listar y eliminar.
- Escriba un `README.md` con los pasos para ejecutar el backend y el frontend.

## Criterios de evaluación (100 pts)

| Criterio                                               | Puntos |
| ------------------------------------------------------ | ------ |
| Script SQL correcto (PK, FK, `UNIQUE`, `CHECK`, datos) | 15     |
| Herencia, polimorfismo y sobrecarga bien aplicados     | 25     |
| CRUD funcional con capas MVC y DTO                     | 25     |
| Consulta con JDBC                                      | 10     |
| Frontend funcional que consume la API                  | 20     |
| README y orden del código                              | 5      |

## Extensiones (solo si le sobra tiempo)

En orden de prioridad:

1. Manejo centralizado de errores con `@RestControllerAdvice`, que incluya un 409 si la cédula está repetida.
2. Mostrar en el frontend los mensajes de error que devuelve el backend.
3. Un `CHECK` en la base de datos que garantice la coherencia entre el tipo de empleado y sus campos.
4. Pruebas unitarias de `calcularSalario()` con JUnit.

**Nota para la práctica:** si en su primer intento algún bloque se pasa por más de 10 minutos, anótelo. Así sabrá qué reforzar antes de la prueba real.
