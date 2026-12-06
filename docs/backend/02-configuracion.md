# Backend: configuración

Un solo archivo, `backend/src/main/resources/application.properties`, sin perfiles:

```properties
spring.application.name=backend

# Credenciales de la BD local de desarrollo. Cambiar al crear un proyecto nuevo.
spring.datasource.url=jdbc:oracle:thin:@//localhost:1521/XEPDB1
spring.datasource.username=practica1
spring.datasource.password=password

# El backend nunca crea ni modifica el esquema: se crea ejecutando los scripts de db/.
spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.jdbc.fetch_size=100
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.open-in-view=false

app.cors.allowed-origins=http://localhost:5173
```

## Por qué así

- **Credenciales en el archivo.** La plantilla se piensa para pruebas con tiempo limitado: lo más práctico es tenerlas a la vista. Son las de una base local de desarrollo. En un proyecto real con secretos de verdad, se sacan a variables de entorno.
- **`ddl-auto=none`.** Hibernate no toca la base. El esquema vive en `db/` y se ejecuta a mano ([esquema](../base-de-datos/04-esquema.md)). Así hay una sola fuente de verdad y nunca hay sorpresas con restricciones sin nombre.
- **`open-in-view=false`.** Evita que la conexión se mantenga abierta durante toda la petición. Por eso las operaciones de escritura van en servicios `@Transactional`.
- **La URL** usa `@//host:puerto/service_name`: la `//` indica service name, no SID.
- **`show-sql` y `format_sql`** muestran en el log las consultas que genera Hibernate; útiles al aprender, se pueden quitar.
- **`app.cors.allowed-origins`** lo lee `CorsConfig` ([CORS](../integracion/01-cors.md)). Admite varios orígenes separados por coma.
- Para cambiar el puerto del backend: `server.port=9090`.

Siguiente: [entidad y repositorio](03-entidad-repositorio.md).
