# Frontend: composables y vista

Un **composable** es una función `useAlgo()` que guarda estado reactivo y expone acciones. Aquí concentran **todas las llamadas al backend**.

## `config.js`

`src/config.js`:

```js
export const API_URL = 'http://localhost:8080/api'
```

Un solo lugar para la dirección de la API. Los composables arman sus URLs a partir de ella.

## `useEmpleados`

`composables/useEmpleados.js` expone:

| Valor / función  | Qué es                                                         |
| ---------------- | -------------------------------------------------------------- |
| `lista`          | los empleados cargados                                         |
| `isLoading`      | cargando la lista inicial                                      |
| `isSending`      | hay un POST, PUT o DELETE en curso                             |
| `errorCarga`     | falló la carga inicial                                         |
| `errorEliminar`  | falló un borrado                                               |
| `agregar(datos)`        | POST → agrega a `lista`                                 |
| `actualizar(id, datos)` | PUT → reemplaza el elemento de `lista`                  |
| `eliminar(id)`          | DELETE → lo quita de `lista`                            |

- La lista se carga sola con `onMounted`.
- `agregar` y `actualizar` devuelven `{ ok: true }` o `{ ok: false, errores }`. `errores` es `{ campo: mensaje }` (validación) o `{ error: mensaje }` (error general o de red: "No se pudo conectar con el servidor").
- La lista se **actualiza localmente** con la respuesta, sin volver a pedirla.
- Cada función usa `try/catch/finally` para que `isSending` siempre vuelva a `false`.

## `useDepartamentos`

`composables/useDepartamentos.js`: carga el catálogo de departamentos y expone `departamentos` y `errorDepartamentos`. Es la forma de resolver cualquier lista que alimenta un select ([formulario](04-formulario.md)).

## La vista

`views/EmpleadosView.vue` une todo:

- Usa `useEmpleados()` y define las `columnas`.
- Muestra **Cargando...**, **Error al cargar la lista** o la tabla con el formulario.
- Recuerda qué empleado se edita (`empleadoEnEdicion`).

### Confirmación de borrado

```js
const eliminarEmpleado = async (empleado) => {
  if (!confirm(`¿Eliminar a ${empleado.nombre}?`)) return
  await eliminar(empleado.id)
  // si se eliminó el que se estaba editando, salir del modo edición
}
```

Se usa el `confirm` del navegador: lo más simple. Se puede cambiar por un modal si hace falta.

## Flujo completo

1. Se abre la página: `useEmpleados` pide la lista y `useDepartamentos` pide los departamentos.
2. Usuario llena el formulario → `guardar` → `agregar` o `actualizar` → el backend valida.
3. Si hay errores, el formulario los muestra por campo. Si no, la fila aparece o cambia en la tabla.
4. **Eliminar** pide confirmación y quita la fila.

Siguiente: [CORS](../integracion/01-cors.md).
