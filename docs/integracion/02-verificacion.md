# Verificación de punta a punta

1. Tablas creadas con `db/` y backend corriendo (`Started BackendApplication`).
2. `curl.exe http://localhost:8080/api/empleados` devuelve JSON.
3. `npm run dev` corriendo; abrir `http://localhost:5173`.
4. La tabla muestra los empleados y el formulario ofrece los departamentos.
5. **Crear:** un empleado PLANILLA y uno POR HORAS válidos. Probar campos vacíos y una cédula repetida (debe mostrar el mensaje bajo la cédula).
6. **Editar:** Guardar y Cancelar. Con un empleado en edición, el select de tipo está deshabilitado.
7. **Eliminar:** pide confirmación; al aceptar, la fila desaparece. Refrescar y confirmar que persiste.
8. Con Oracle: `SELECT * FROM empleado;` coincide con la pantalla.
9. Apagar el backend y refrescar: debe verse "Error al cargar la lista".

## Errores frecuentes

| Síntoma                                                                 | Causa                                              | Arreglo                                        |
| ----------------------------------------------------------------------- | -------------------------------------------------- | ---------------------------------------------- |
| Consola: `blocked by CORS policy` / falta `Access-Control-Allow-Origin` | no existe `CorsConfig` o no se reinició el backend | crearlo y reiniciar                            |
| Falla solo `PUT`/`DELETE` con error de preflight                        | verbo ausente en `allowedMethods`                  | agregarlo y reiniciar                          |
| `415 Unsupported Media Type`                                            | falta el header `Content-Type`                     | agregarlo en el `fetch`                        |
| `404` en `PUT`/`DELETE`                                                 | id inexistente (ya se eliminó)                     | refrescar la lista                             |
| `Failed to fetch` / "No se pudo conectar con el servidor"               | backend apagado o puerto distinto                  | revisar `API_URL` en `src/config.js` y el backend |
| Todo responde `404`                                                     | la URL no lleva `/api`                             | revisar `API_URL`                              |
| Vite arrancó en otro puerto (`5174`)                                    | el origen permitido es `5173`                      | liberar el puerto o cambiar `app.cors.allowed-origins` |
