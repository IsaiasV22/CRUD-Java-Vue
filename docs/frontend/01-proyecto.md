# Frontend: el proyecto

Vue 3 + Vite + Bootstrap 5, en JavaScript (sin TypeScript). El proyecto ya existe en `frontend/`; esta guía explica cómo se creó y cómo está organizado.

## 1. Generar

Desde la raíz del proyecto, **no** dentro de `backend/`:

```powershell
npm create vite@latest frontend
```

Elegir framework **Vue** y variante **JavaScript**. Luego:

```powershell
cd frontend
npm install
npm install bootstrap
npm run dev
```

Abrir `http://localhost:5173`.

> **Error `npm.ps1 cannot be loaded`** (política de ejecución de PowerShell):
>
> ```powershell
> Set-ExecutionPolicy -Scope CurrentUser -ExecutionPolicy RemoteSigned
> ```
>
> No ejecutar `npm init` en la raíz: crea un `package.json` que sobra.

## 2. Limpiar la plantilla y cargar Bootstrap

1. Borrar `src/components/HelloWorld.vue`, `src/style.css` y lo que no se use de `src/assets/`.
2. `frontend/src/main.js`:

```js
import 'bootstrap/dist/css/bootstrap.min.css'

import { createApp } from 'vue'
import App from './App.vue'

createApp(App).mount('#app')
```

3. `frontend/src/App.vue` (el `container` centra y limita el ancho):

```vue
<script setup>
import EmpleadosView from './views/EmpleadosView.vue'
</script>

<template>
  <div class="container py-4">
    <EmpleadosView />
  </div>
</template>
```

- Solo se usa el **CSS** de Bootstrap. Su JS manipula el DOM directo y puede chocar con Vue.
- Cambiar `lang` y `<title>` en `index.html`.

## 3. Estructura de carpetas

```
src/
├── config.js                  URL base de la API
├── views/
│   └── EmpleadosView.vue      pantalla: compone componentes y usa el composable
├── components/
│   ├── empleado/              propios de la entidad
│   │   └── EmpleadoForm.vue
│   └── shared/                genéricos: se copian sin cambios
│       ├── BotonBase.vue
│       ├── InputBase.vue
│       ├── SelectBase.vue
│       ├── MensajeBase.vue
│       └── TablaBase.vue
└── composables/
    ├── useEmpleados.js        estado y llamadas de empleados
    └── useDepartamentos.js    catálogo de departamentos
```

La regla: **la lógica y las llamadas a la API van en composables**; los componentes de `shared/` no conocen el dominio.

## 4. Estilo y verificación

Prettier fija el estilo (sin punto y coma, comillas simples, 100 columnas).

| Comando           | Qué hace                                  |
| ----------------- | ----------------------------------------- |
| `npm run dev`     | servidor de desarrollo con recarga (5173) |
| `npm run lint`    | oxlint + eslint (corrige lo que puede)    |
| `npm run build`   | build de producción en `dist/`            |
| `npm run format`  | formatea `src/` con Prettier              |

Correr `npm run lint` y `npm run build` antes de dar algo por terminado.

Siguiente: [componentes base](02-componentes-base.md).
