<template>
  <div>
    <form @submit.prevent="guardar" novalidate class="my-4">
      <div class="row">
        <div class="col-md-6">
          <InputBase
            id="cedula"
            label="Cédula"
            :readonly="isSending"
            :mensajeError="erroresValidacion.cedula"
            v-model="formData.cedula"
          />
        </div>
        <div class="col-md-6">
          <InputBase
            id="nombre"
            label="Nombre"
            :readonly="isSending"
            :mensajeError="erroresValidacion.nombre"
            v-model="formData.nombre"
          />
        </div>
        <div class="col-md-6">
          <InputBase
            id="correo"
            type="email"
            label="Correo"
            :readonly="isSending"
            :mensajeError="erroresValidacion.correo"
            v-model="formData.correo"
          />
        </div>
        <div class="col-md-6">
          <SelectBase
            id="departamentoId"
            label="Departamento"
            placeholder="Seleccione un departamento"
            :opciones="opcionesDepartamento"
            :disabled="isSending"
            :mensajeError="erroresValidacion.departamentoId"
            v-model="formData.departamentoId"
          />
        </div>
        <div class="col-md-6">
          <!-- El tipo no se puede cambiar al editar (el backend lo rechaza). -->
          <SelectBase
            id="tipo"
            label="Tipo"
            :opciones="OPCIONES_TIPO"
            :disabled="isSending || !!empleado"
            :mensajeError="erroresValidacion.tipo"
            v-model="formData.tipo"
          />
        </div>
        <div class="col-md-6">
          <InputBase
            v-if="formData.tipo === 'PLANILLA'"
            id="salarioBase"
            type="number"
            label="Salario Base"
            :readonly="isSending"
            :mensajeError="erroresValidacion.salarioBase"
            v-model.number="formData.salarioBase"
          />
          <template v-else>
            <InputBase
              id="horasTrabajadas"
              type="number"
              label="Horas Trabajadas"
              :readonly="isSending"
              :mensajeError="erroresValidacion.horasTrabajadas"
              v-model.number="formData.horasTrabajadas"
            />
            <InputBase
              id="tarifaPorHora"
              type="number"
              label="Tarifa por Hora"
              :readonly="isSending"
              :mensajeError="erroresValidacion.tarifaPorHora"
              v-model.number="formData.tarifaPorHora"
            />
          </template>
        </div>
      </div>

      <div class="text-center">
        <BotonBase type="submit" :disabled="isSending">
          {{ empleado ? 'Guardar' : 'Agregar' }}
        </BotonBase>
        <BotonBase
          v-if="empleado"
          variant="secondary"
          class="ms-2"
          :disabled="isSending"
          @click="$emit('terminar')"
        >
          Cancelar
        </BotonBase>
      </div>
    </form>

    <MensajeBase v-if="formError != null" variant="error">
      {{ formError }}
    </MensajeBase>

    <MensajeBase v-if="errorDepartamentos" variant="error">
      No se pudieron cargar los departamentos
    </MensajeBase>
  </div>
</template>

<script setup>
import { ref, computed, watch } from 'vue'
import InputBase from '../shared/InputBase.vue'
import SelectBase from '../shared/SelectBase.vue'
import BotonBase from '../shared/BotonBase.vue'
import MensajeBase from '../shared/MensajeBase.vue'
import { useDepartamentos } from '@/composables/useDepartamentos'

const props = defineProps({
  isSending: { type: Boolean, required: true },
  agregar: { type: Function, required: true },
  editar: { type: Function, required: true },
  empleado: { type: Object, default: null },
})

const emit = defineEmits(['terminar'])

const emptyForm = () => ({
  cedula: '',
  nombre: '',
  correo: '',
  tipo: 'PLANILLA',
  salarioBase: null,
  horasTrabajadas: null,
  tarifaPorHora: null,
  departamentoId: null,
})
const fillForm = (entidad) => ({ ...entidad })

const formData = ref(emptyForm())
const formError = ref(null)
const erroresValidacion = ref({})

const OPCIONES_TIPO = [
  { valor: 'PLANILLA', texto: 'Planilla' },
  { valor: 'HORAS', texto: 'Por horas' },
]

const { departamentos, errorDepartamentos } = useDepartamentos()
const opcionesDepartamento = computed(() =>
  departamentos.value.map((d) => ({ valor: d.id, texto: d.nombre })),
)

// Al elegir un tipo se limpian los campos del otro, para no enviar valores viejos.
watch(
  () => formData.value.tipo,
  (tipo) => {
    if (tipo === 'PLANILLA') {
      formData.value.horasTrabajadas = null
      formData.value.tarifaPorHora = null
    } else {
      formData.value.salarioBase = null
    }
  },
)

const guardar = async () => {
  erroresValidacion.value = {}
  formError.value = null
  const resultado = props.empleado
    ? await props.editar(props.empleado.id, formData.value)
    : await props.agregar(formData.value)

  if (resultado.ok) {
    formData.value = emptyForm()
    emit('terminar')
  } else {
    erroresValidacion.value = resultado.errores
    // `error` es el mensaje general del backend (por ejemplo, un 404).
    formError.value = resultado.errores.error ?? 'Error al guardar'
  }
}

watch(
  () => props.empleado,
  (nuevo) => {
    erroresValidacion.value = {}
    formError.value = null
    formData.value = nuevo ? fillForm(nuevo) : emptyForm()
  },
)
</script>
