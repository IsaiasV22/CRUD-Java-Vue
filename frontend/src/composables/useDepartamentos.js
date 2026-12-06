import { ref, onMounted } from 'vue'
import { API_URL } from '@/config'

export function useDepartamentos() {
  const departamentos = ref([])
  const errorDepartamentos = ref(false)

  onMounted(async () => {
    try {
      const response = await fetch(`${API_URL}/departamentos`)
      if (response.ok) {
        departamentos.value = await response.json()
      } else {
        errorDepartamentos.value = true
      }
    } catch {
      errorDepartamentos.value = true
    }
  })

  return { departamentos, errorDepartamentos }
}
