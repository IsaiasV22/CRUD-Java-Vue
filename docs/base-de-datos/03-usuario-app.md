# Usuario de la aplicación

El backend se conecta con un usuario propio (en el ejemplo, `practica1`) que es dueño de las tablas. Ese usuario es el que figura en `application.properties`.

## 1. Conectar como administrador

Nueva conexión en SQL Developer:

| Campo                  | Valor                                  |
| ---------------------- | -------------------------------------- |
| Usuario                | `SYSTEM`                               |
| Contraseña             | `ORACLE_PWD` o la de la instalación    |
| Nombre de host         | `localhost`                            |
| Puerto                 | `1521`                                 |
| **Nombre de servicio** | `XEPDB1` (ver paso 2)                  |

> Elegir **Service name**, no SID.

## 2. Confirmar el service name

```sql
SELECT name FROM v$services;
SHOW CON_NAME;
```

| Versión      | Service name para la app                                             |
| ------------ | -------------------------------------------------------------------- |
| XE 18c / 21c | `XEPDB1` (el PDB). `XE` es el contenedor raíz: no usarlo para la app |
| XE 11g       | `XE`                                                                 |

Si se está en `CDB$ROOT` y existe `XEPDB1`:

```sql
ALTER SESSION SET CONTAINER = XEPDB1;
```

## 3. Crear el usuario

Conectado al PDB como `SYSTEM`:

```sql
CREATE USER practica1 IDENTIFIED BY "<TU_PASSWORD>";
GRANT CREATE SESSION, CREATE TABLE, CREATE SEQUENCE TO practica1;
ALTER USER practica1 QUOTA 100M ON USERS;
```

- `CREATE SEQUENCE` hace falta porque la columna `IDENTITY` crea una secuencia por debajo.
- Si el usuario ya existe (`ORA-01920`), saltar este paso.

## 4. Crear una conexión para el usuario

Conexión nueva con `practica1` y el mismo service name. Es la que se usa para ejecutar los scripts de `db/`. Probar:

```sql
SELECT user FROM dual;
```

El backend usa: host `localhost`, puerto `1521`, service name `XEPDB1`, usuario `practica1`. Estos valores están en `backend/src/main/resources/application.properties`.

## Errores frecuentes

| Error                                | Causa                                          | Arreglo                                     |
| ------------------------------------ | ---------------------------------------------- | ------------------------------------------- |
| `ORA-12514`                          | service name incorrecto, o la base aún arranca | repetir paso 2; en Docker, mirar el log     |
| `ORA-12541`                          | listener o contenedor detenido                 | `docker start oracle-db` o el `TNSListener` |
| `ORA-01017`                          | usuario o contraseña incorrectos               | revisar credenciales                        |
| `ORA-01045`                          | falta `CREATE SESSION`                         | `GRANT CREATE SESSION TO practica1;`        |
| `ORA-01031` al crear tabla/secuencia | falta privilegio                               | `GRANT CREATE TABLE` / `CREATE SEQUENCE`    |
| `ORA-01950` al insertar              | sin cuota en el tablespace                     | `ALTER USER practica1 QUOTA 100M ON USERS;` |

Siguiente: [esquema](04-esquema.md).
