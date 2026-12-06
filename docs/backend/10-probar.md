# Backend: arrancar y probar

## Antes de arrancar

Las tablas deben existir: ejecutar `db/01-esquema.sql` y `db/02-datos.sql` ([esquema](../base-de-datos/04-esquema.md)). El backend no las crea.

## Arrancar

```powershell
cd backend
./mvnw spring-boot:run
```

Listo cuando el log dice `Started BackendApplication`. Puerto 8080.

> El `CorsConfig` de la [guía de CORS](../integracion/01-cors.md) solo hace falta para el navegador, no para estas pruebas.

## Probar cada verbo

En Windows PowerShell 5.1: usar `curl.exe` (no el alias `curl`) y el JSON entre **comillas simples** por fuera, con `\"` adentro.

```powershell
# listar
curl.exe http://localhost:8080/api/empleados
curl.exe http://localhost:8080/api/departamentos
curl.exe http://localhost:8080/api/reportes/empleados-por-departamento

# crear (PLANILLA)
curl.exe -i -X POST http://localhost:8080/api/empleados -H "Content-Type: application/json" -d '{\"cedula\":\"111\",\"nombre\":\"Ana\",\"tipo\":\"PLANILLA\",\"salarioBase\":1000,\"departamentoId\":1}'

# actualizar (usar el id devuelto al crear)
curl.exe -i -X PUT http://localhost:8080/api/empleados/5 -H "Content-Type: application/json" -d '{\"cedula\":\"111\",\"nombre\":\"Ana Mora\",\"tipo\":\"PLANILLA\",\"salarioBase\":1500,\"departamentoId\":2}'

# eliminar
curl.exe -i -X DELETE http://localhost:8080/api/empleados/5
```

> Con `-d "{\"a\":1}"` PowerShell no entiende `\` como escape y el JSON se parte. Síntoma: `curl: (3) Bad hostname` y un `400` de Spring.

## Respuestas esperadas

| Caso                                   | Código | Cuerpo                                      |
| -------------------------------------- | ------ | ------------------------------------------- |
| GET correcto                           | 200    | JSON                                        |
| POST correcto                          | 201    | el empleado creado, con `id`                |
| PUT correcto                           | 200    | el empleado actualizado                     |
| DELETE correcto                        | 204    | vacío                                       |
| Campo vacío o inválido                 | 400    | `{ campo: mensaje }`                        |
| PLANILLA sin `salarioBase`             | 400    | `{ "salarioBase": "es obligatorio" }`       |
| PUT cambiando el tipo                  | 400    | `{ "tipo": "No se puede cambiar el tipo..." }` |
| Cédula repetida                        | 409    | `{ "cedula": "La cédula ya está registrada" }` |
| PUT o DELETE con id inexistente        | 404    | `{ "error": "No se encontró el empleado con id: N" }` |
| `departamentoId` inexistente           | 404    | `{ "error": "No se encontró el departamento con id: N" }` |
| Ruta sin `/api`                        | 404    | página de error de Spring                   |

## Verificar en la base

Conectado como el usuario de la app:

```sql
SELECT * FROM empleado;
SELECT constraint_name, constraint_type FROM user_constraints WHERE table_name = 'EMPLEADO';
```

Deben verse las filas y las restricciones `UK_EMPLEADO_CEDULA`, `CK_EMPLEADO_TIPO`, `CK_EMPLEADO_CAMPOS` y `FK_EMPLEADO_DEPARTAMENTO`.

## Errores frecuentes

| Síntoma                                  | Causa                                  | Arreglo                                                 |
| ---------------------------------------- | -------------------------------------- | ------------------------------------------------------- |
| `ORA-12514` al arrancar                  | service name incorrecto en la URL      | [usuario de la app](../base-de-datos/03-usuario-app.md) |
| `ORA-01017`                              | usuario o contraseña                   | revisar `application.properties`                        |
| `ORA-00942` al llamar a la API           | las tablas no existen (el backend arranca igual) | ejecutar `db/01-esquema.sql`                  |
| `ORA-02290` al guardar                   | los campos no coinciden con el tipo    | revisar `ck_empleado_campos`                            |
| Cédula repetida responde `400` genérico  | la restricción tiene otro nombre       | [errores](08-errores.md): nombrarla y agregarla a `RESTRICCIONES` |
| `Port 8080 was already in use`           | otro proceso                           | cerrarlo o `server.port=9090`                           |

Siguiente: [frontend](../frontend/01-proyecto.md).
