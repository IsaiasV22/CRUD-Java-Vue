import { ref, onMounted } from 'vue'
import { API_URL } from '@/config'

const URL_EMPLEADOS = `${API_URL}/empleados`
const ERROR_RED = { error: 'No se pudo conectar con el servidor' }

export function useEmpleados() {
  const lista = ref([])
  const isLoading = ref(true)
  const isSending = ref(false)
  const errorCarga = ref(false)
  const errorEliminar = ref(false)

  async function cargar() {
    try {
      const response = await fetch(URL_EMPLEADOS)
      if (response.ok) {
        lista.value = await response.json()
      } else {
        errorCarga.value = true
      }
    } catch {
      errorCarga.value = true
    } finally {
      isLoading.value = false
    }
  }

  // Devuelve { ok: true } o { ok: false, errores }.
  // `errores` es { campo: mensaje } (validación) o { error: mensaje } (error general o de red).
  async function agregar(datos) {
    isSending.value = true

    try {
      const response = await fetch(URL_EMPLEADOS, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(datos),
      })

      if (!response.ok) return { ok: false, errores: await response.json() }
      lista.value.push(await response.json())
      return { ok: true }
    } catch {
      return { ok: false, errores: ERROR_RED }
    } finally {
      isSending.value = false
    }
  }

  async function actualizar(id, datos) {
    isSending.value = true

    try {
      const response = await fetch(`${URL_EMPLEADOS}/${id}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(datos),
      })

      if (!response.ok) return { ok: false, errores: await response.json() }
      const actualizado = await response.json()
      lista.value = lista.value.map((item) => (item.id === id ? actualizado : item))
      return { ok: true }
    } catch {
      return { ok: false, errores: ERROR_RED }
    } finally {
      isSending.value = false
    }
  }

  async function eliminar(id) {
    errorEliminar.value = false
    isSending.value = true

    try {
      const response = await fetch(`${URL_EMPLEADOS}/${id}`, { method: 'DELETE' })

      if (response.ok) {
        lista.value = lista.value.filter((item) => item.id !== id)
      } else {
        errorEliminar.value = true
      }
    } catch {
      errorEliminar.value = true
    } finally {
      isSending.value = false
    }
  }

  onMounted(cargar)

  return {
    lista,
    isLoading,
    isSending,
    errorCarga,
    errorEliminar,
    agregar,
    actualizar,
    eliminar,
  }
}
