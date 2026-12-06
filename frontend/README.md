# Frontend

Vue 3 + Vite + Bootstrap 5 (JavaScript). Consume la API del backend en `http://localhost:8080/api` (se cambia en `src/config.js`).

## Comandos
```sh
npm install
npm run dev      # http://localhost:5173
npm run lint     # oxlint + eslint
npm run build
```

## Estructura (`src/`)
- `config.js`: URL base de la API.
- `composables/`: estado y llamadas a la API (`useEmpleados`, `useDepartamentos`).
- `views/`: pantallas.
- `components/shared/`: componentes reutilizables sin lógica de dominio (`InputBase`, `SelectBase`, `BotonBase`, `MensajeBase`, `TablaBase`).
- `components/empleado/`: componentes del ejemplo Empleado.
