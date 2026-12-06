<script setup>
import { ref } from 'vue'
import EmpleadoForm from '@/components/empleado/EmpleadoForm.vue'
import TablaBase from '@/components/shared/TablaBase.vue'
import MensajeBase from '@/components/shared/MensajeBase.vue'
import { useEmpleados } from '@/composables/useEmpleados'

const { lista, isLoading, isSending, errorCarga, errorEliminar, agregar, actualizar, eliminar } =
  useEmpleados()

const columnas = [
  { campo: 'cedula', titulo: 'Cédula' },
  { campo: 'nombre', titulo: 'Nombre' },
  { campo: 'correo', titulo: 'Correo' },
  { campo: 'tipo', titulo: 'Tipo' },
  { campo: 'salario', titulo: 'Salario' },
]

const empleadoEnEdicion = ref(null)

// Pide confirmación. Si se elimina el registro que se está editando, se sale del modo edición.
const eliminarEmpleado = async (empleado) => {
  if (!confirm(`¿Eliminar a ${empleado.nombre}?`)) return

  await eliminar(empleado.id)

  const enEdicion = empleadoEnEdicion.value
  if (enEdicion && !lista.value.some((item) => item.id === enEdicion.id)) {
    empleadoEnEdicion.value = null
  }
}
</script>

<template>
  <MensajeBase v-if="isLoading"> Cargando... </MensajeBase>

  <MensajeBase v-else-if="errorCarga" variant="error"> Error al cargar la lista </MensajeBase>

  <div v-else>
    <MensajeBase v-if="lista.length === 0"> No hay registros </MensajeBase>

    <TablaBase
      v-else
      :filas="lista"
      :columnas="columnas"
      :isSending="isSending"
      @editar="empleadoEnEdicion = $event"
      @eliminar="eliminarEmpleado"
    />

    <EmpleadoForm
      :isSending="isSending"
      :agregar="agregar"
      :editar="actualizar"
      :empleado="empleadoEnEdicion"
      @terminar="empleadoEnEdicion = null"
    />

    <MensajeBase v-if="errorEliminar" variant="error"> Error al eliminar </MensajeBase>
  </div>
</template>
