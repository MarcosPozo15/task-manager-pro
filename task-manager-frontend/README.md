# Task Manager Pro — Frontend

Frontend desarrollado con **Astro** que consume la API REST de Spring Boot.

## Stack

- **Astro 4** — framework de frontend
- **CSS puro** con variables (sin frameworks CSS)
- **Vanilla JS** — sin dependencias extra
- Dark theme con fuentes Syne + JetBrains Mono

## Funcionalidades

- ✅ Listado de tareas con grid responsive
- ✅ Filtros por estado, prioridad y búsqueda
- ✅ Crear / editar / eliminar tareas
- ✅ Gestión de categorías (CRUD completo)
- ✅ Indicador de estado de la API (online/offline)
- ✅ Estadísticas en sidebar (pendientes, en progreso, completadas)
- ✅ Notificaciones toast
- ✅ Animaciones de entrada

## Arrancar en local

Necesitas tener el backend corriendo en el puerto 8081.

```bash
# Instalar dependencias
npm install

# Modo desarrollo (proxy a localhost:8081)
npm run dev
```

La app estará en `http://localhost:4321`

## Con Docker Compose (junto al backend)

Usa el `docker-compose.yml` de la raíz del proyecto que incluye los tres servicios:
- `postgres` en el puerto 5432
- `backend` (Spring Boot) en el puerto 8081
- `frontend` (Astro) en el puerto 4321
