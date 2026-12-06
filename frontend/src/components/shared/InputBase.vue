<template>
  <div class="mb-3">
    <label :for="id" class="form-label">{{ label }}</label>
    <input
      :id="id"
      :type="type"
      :readonly="readonly"
      v-model="model"
      class="form-control"
      :class="mensajeError ? 'is-invalid' : undefined"
    />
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
  type: {
    type: String,
    default: 'text',
  },
  label: {
    type: String,
    required: true,
  },
  readonly: {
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
