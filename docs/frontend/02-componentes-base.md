# Frontend: componentes base

Componentes genéricos en `src/components/shared/`. No saben nada del dominio (empleados, departamentos): reciben datos por *props* y avisan con eventos. Se copian tal cual a otro proyecto.

| Componente    | Para qué                          | Props principales                                        |
| ------------- | --------------------------------- | -------------------------------------------------------- |
| `BotonBase`   | botón con estilo Bootstrap        | `type` (`button`/`submit`), `variant` (`primary`, `secondary`, `danger`) |
| `InputBase`   | etiqueta + input + mensaje de error | `id`, `label`, `type`, `readonly`, `mensajeError`, `v-model` |
| `SelectBase`  | etiqueta + select + mensaje de error | `id`, `label`, `opciones`, `placeholder`, `disabled`, `mensajeError`, `v-model` |
| `MensajeBase` | aviso (normal o de error)         | `variant` (`normal`, `error`)                            |
| `TablaBase`   | tabla con Editar y Eliminar       | `filas`, `columnas`, `isSending` ([tabla](03-tabla.md))  |

## `v-model` con `defineModel`

`InputBase` y `SelectBase` usan `defineModel`, así el padre escribe `v-model="formData.nombre"` y nada más:

```vue
const model = defineModel({ required: true })
```

Para campos numéricos, el padre usa `v-model.number` y el valor llega como número.

## `SelectBase`: las opciones

Recibe una lista de `{ valor, texto }`: el `valor` es lo que se guarda y el `texto` lo que se ve.

```vue
<SelectBase
  id="tipo"
  label="Tipo"
  :opciones="[{ valor: 'PLANILLA', texto: 'Planilla' }, { valor: 'HORAS', texto: 'Por horas' }]"
  v-model="formData.tipo"
/>
```

Con `placeholder` agrega una opción inicial deshabilitada con valor `null`.

## Errores de validación

`InputBase` y `SelectBase` reciben `mensajeError`. Si no es nulo, el campo se marca en rojo (`is-invalid`) y el mensaje aparece debajo. El formulario le pasa `erroresValidacion.campo`: el mensaje que el backend devolvió para ese campo ([formulario](04-formulario.md)).

## Agregar un componente

Si algo se repite en dos pantallas y no depende del dominio, va aquí. Si depende del dominio, va en `components/<entidad>/`.

Siguiente: [tabla](03-tabla.md).
