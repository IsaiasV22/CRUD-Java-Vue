<template>
  <div class="mb-3">
    <label :for="id" class="form-label">{{ label }}</label>
    <select
      :id="id"
      v-model="model"
      :disabled="disabled"
      class="form-select"
      :class="mensajeError ? 'is-invalid' : undefined"
    >
      <option v-if="placeholder" :value="null" disabled>{{ placeholder }}</option>
      <option v-for="opcion in opciones" :key="opcion.valor" :value="opcion.valor">
        {{ opcion.texto }}
      </option>
    </select>
    <span class="invalid-feedback">
      {{ mensajeError }}
    </span>
  </div>
</template>

<script setup>
defineProps({
  id: {
    type: String,
    required: true,
  },
  label: {
    type: String,
    required: true,
  },
  // [{ valor, texto }]
  opciones: {
    type: Array,
    required: true,
  },
  placeholder: {
    type: String,
    default: null,
  },
  disabled: {
    type: Boolean,
    default: false,
  },
  mensajeError: {
    type: String,
    default: null,
  },
})

const model = defineModel({
  required: true,
})
</script>
