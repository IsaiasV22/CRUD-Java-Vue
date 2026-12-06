# CORS

`localhost:5173` (frontend) y `localhost:8080` (backend) son orígenes distintos: el puerto cuenta. Sin CORS el navegador descarta la respuesta, aunque el backend la haya enviado.

`backend/src/main/java/com/example/backend/config/CorsConfig.java`:

```java
@Configuration
public class CorsConfig implements WebMvcConfigurer {
    private final String[] origenes;

    public CorsConfig(@Value("${app.cors.allowed-origins:http://localhost:5173}") String[] origenes) {
        this.origenes = origenes;
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**").allowedOrigins(origenes).allowedMethods("GET", "POST", "PUT", "DELETE");
    }
}
```

- El origen se cambia en `app.cors.allowed-origins` de `application.properties` ([configuración](../backend/02-configuracion.md)), sin tocar Java. Admite varios, separados por coma.
- Cada verbo usado debe estar en `allowedMethods`. Con `PUT`, `DELETE` o un `POST` con JSON, el navegador manda antes una petición `OPTIONS` (*preflight*) que Spring responde solo; si el verbo falta, el pedido real nunca sale.
- `/**` cubre todas las rutas, incluidas las de `/api`.
- Reiniciar el backend después de cualquier cambio.

Siguiente: [verificación](02-verificacion.md).
