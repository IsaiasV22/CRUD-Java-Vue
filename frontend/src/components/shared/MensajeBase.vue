<template>
  <div
    :role="variant === 'error' ? 'alert' : undefined"
    class="alert text-center"
    :class="classMap[variant]"
  >
    <slot></slot>
  </div>
</template>

<script setup>
defineProps({
  variant: {
    type: String,
    default: 'normal',
  },
})

const classMap = {
  normal: 'alert-secondary',
  error: 'alert-danger',
}
</script>
