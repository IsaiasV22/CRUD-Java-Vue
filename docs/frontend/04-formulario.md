# Frontend: el formulario

`components/empleado/EmpleadoForm.vue` sirve para **agregar** y para **editar**. Si recibe una prop `empleado`, está en modo edición.

## Props y eventos

| Prop         | Descripción                                                   |
| ------------ | ------------------------------------------------------------- |
| `isSending`  | hay una petición en curso: bloquea los campos y el botón      |
| `agregar`    | función del composable: `agregar(datos)`                      |
| `editar`     | función del composable: `editar(id, datos)` (es `actualizar`) |
| `empleado`   | el registro a editar; `null` para agregar                     |

Evento `terminar`: avisa a la vista que se acabó (guardó o canceló) para salir del modo edición.

El formulario **no llama a `fetch`**: recibe las funciones por props. Así toda la comunicación con el backend queda en los composables.

## Estado del formulario

```js
const emptyForm = () => ({ cedula: '', nombre: '', correo: '', tipo: 'PLANILLA',
  salarioBase: null, horasTrabajadas: null, tarifaPorHora: null, departamentoId: null })

const formData = ref(emptyForm())
const erroresValidacion = ref({})   // { campo: mensaje } del backend
const formError = ref(null)         // mensaje general
```

Un `watch` sobre `props.empleado` llena el formulario al elegir **Editar** y lo vacía al cancelar.

## Guardar y mostrar errores

```js
const resultado = props.empleado
  ? await props.editar(props.empleado.id, formData.value)
  : await props.agregar(formData.value)

if (resultado.ok) { formData.value = emptyForm(); emit('terminar') }
else {
  erroresValidacion.value = resultado.errores
  formError.value = resultado.errores.error ?? 'Error al guardar'
}
```

El backend responde `{ campo: mensaje }` o `{ error: mensaje }` ([errores](../backend/08-errores.md)):

- Cada `InputBase` o `SelectBase` recibe `:mensajeError="erroresValidacion.<campo>"` y muestra el suyo.
- Un `{ error: ... }` (404, falla de red) se muestra como aviso general.

## Select dependiente de otra tabla

El departamento se elige de una lista que viene del backend. La carga está en un composable (`useDepartamentos`) y el formulario solo la convierte a opciones:

```js
const { departamentos, errorDepartamentos } = useDepartamentos()
const opcionesDepartamento = computed(() =>
  departamentos.value.map((d) => ({ valor: d.id, texto: d.nombre })),
)
```

```vue
<SelectBase id="departamentoId" label="Departamento" placeholder="Seleccione un departamento"
  :opciones="opcionesDepartamento" v-model="formData.departamentoId" ... />
```

Se guarda el `id` y se ve el `nombre`. Si la carga falla, un aviso lo dice.

## Campos que dependen del tipo

Con herencia ([herencia](../backend/06-herencia.md)), los campos cambian según el tipo:

```vue
<InputBase v-if="formData.tipo === 'PLANILLA'" id="salarioBase" ... />
<template v-else> <!-- horasTrabajadas y tarifaPorHora --> </template>
```

- Un `watch` sobre `formData.tipo` limpia los campos del otro tipo, para no enviar valores viejos.
- El select de **tipo se deshabilita al editar**: el backend no permite cambiar el tipo de un empleado existente.

## Notas

- `v-model.number` en los campos numéricos para que lleguen como número.
- `novalidate` en el `<form>`: las validaciones las hace el backend y se muestran con su mensaje.

Siguiente: [composables y vista](05-composable-vista.md).
