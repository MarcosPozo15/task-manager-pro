# Despliegue en Render

Proyecto con:

- `task-manager-pro`: backend Spring Boot + PostgreSQL.
- `task-manager-frontend`: frontend Astro estático.

## Backend Render

Crear un Web Service con:

- Root Directory: `task-manager-pro`
- Runtime: Docker
- Environment variables:
  - `SPRING_DATASOURCE_URL=jdbc:postgresql://<INTERNAL_HOST>:5432/<DATABASE>`
  - `SPRING_DATASOURCE_USERNAME=<USER>`
  - `SPRING_DATASOURCE_PASSWORD=<PASSWORD>`
  - `SPRING_JPA_HIBERNATE_DDL_AUTO=update`

## Frontend Render

Crear un Static Site con:

- Root Directory: `task-manager-frontend`
- Build Command: `npm ci && npm run build`
- Publish Directory: `dist`
- Environment variable:
  - `PUBLIC_API_URL=https://<BACKEND-RENDER-URL>/api`

Ejemplo:

`PUBLIC_API_URL=https://task-manager-api.onrender.com/api`
