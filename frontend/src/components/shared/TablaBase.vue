<template>
  <div class="table-responsive">
    <table class="table table-striped table-hover align-middle">
      <thead class="table-light">
        <tr>
          <th v-for="columna in columnas" :key="columna.campo">
            {{ columna.titulo }}
          </th>
          <th class="text-end">Acciones</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="fila in filas" :key="fila.id">
          <td v-for="columna in columnas" :key="columna.campo">
            {{ fila[columna.campo] }}
          </td>
          <td class="text-end">
            <BotonBase
              :disabled="isSending"
              @click="$emit('editar', fila)"
              variant="secondary"
              class="me-2"
            >
              Editar
            </BotonBase>
            <BotonBase :disabled="isSending" @click="$emit('eliminar', fila)" variant="danger">
              Eliminar
            </BotonBase>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import BotonBase from './BotonBase.vue'

defineProps({
  // Cada fila necesita un `id`.
  filas: {
    type: Array,
    required: true,
  },
  isSending: {
    type: Boolean,
    required: true,
  },
  // Columnas a mostrar, en orden: [{ campo, titulo }].
  columnas: {
    type: Array,
    required: true,
  },
})

// `eliminar` envía la fila completa para poder confirmar con su nombre.
defineEmits(['editar', 'eliminar'])
</script>
