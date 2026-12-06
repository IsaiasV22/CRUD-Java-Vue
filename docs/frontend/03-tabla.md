# Frontend: la tabla

`components/shared/TablaBase.vue` muestra una lista y ofrece **Editar** y **Eliminar** por fila. Es genérica: no sabe qué columnas tiene.

## Props

| Prop         | Tipo    | Descripción                                             |
| ------------ | ------- | ------------------------------------------------------- |
| `filas`      | Array   | los datos; cada fila necesita un `id`                   |
| `columnas`   | Array   | qué mostrar y con qué título: `[{ campo, titulo }]`     |
| `isSending`  | Boolean | deshabilita los botones mientras hay una petición       |

## Eventos

| Evento     | Valor que envía  |
| ---------- | ---------------- |
| `editar`   | la fila completa |
| `eliminar` | la fila completa |

`eliminar` envía la fila, no solo el id, para que la vista pueda preguntar por el nombre ([composables y vista](05-composable-vista.md)).

## Cómo se usa

En `views/EmpleadosView.vue`:

```js
const columnas = [
  { campo: 'cedula', titulo: 'Cédula' },
  { campo: 'nombre', titulo: 'Nombre' },
  { campo: 'correo', titulo: 'Correo' },
  { campo: 'tipo', titulo: 'Tipo' },
  { campo: 'salario', titulo: 'Salario' },
]
```

```vue
<TablaBase
  :filas="lista"
  :columnas="columnas"
  :isSending="isSending"
  @editar="empleadoEnEdicion = $event"
  @eliminar="eliminarEmpleado"
/>
```

- `campo` es el nombre del atributo en el JSON; `titulo`, lo que se ve en la cabecera.
- Las columnas **se eligen explícitamente**: así no aparecen campos técnicos como `departamentoId` ni los campos opcionales de cada tipo.
- Para mostrar un dato calculado (por ejemplo el salario), el backend lo incluye en el DTO.

## Límites

- Muestra el valor tal cual viene del JSON: no formatea fechas ni moneda.
- Sin paginación, orden ni búsqueda (fuera del alcance de la plantilla).
- Una fila con `null` muestra la celda vacía.

Siguiente: [formulario](04-formulario.md).
