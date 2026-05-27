# Task Manager Pro 🗂️

Aplicación de gestión de tareas desarrollada con **Spring Boot** para practicar arquitectura MVC, servicios, repositorios, persistencia y despliegue con base de datos.

## Stack tecnológico

| Tecnología | Versión |
|---|---|
| Java | 17 |
| Spring Boot | 3.2.0 |
| Spring MVC | Incluido |
| JPA / Hibernate | Incluido |
| PostgreSQL | 15 |
| Maven | 3.9+ |
| Docker | 24+ |

## Arquitectura

```
src/
├── controller/     # Capa de presentación (REST)
│   ├── TaskController.java
│   └── CategoryController.java
├── service/        # Lógica de negocio
│   ├── TaskService.java / TaskServiceImpl.java
│   └── CategoryService.java / CategoryServiceImpl.java
├── repository/     # Acceso a datos (Spring Data JPA)
│   ├── TaskRepository.java
│   └── CategoryRepository.java
├── model/          # Entidades JPA
│   ├── Task.java
│   ├── Category.java
│   ├── TaskStatus.java
│   └── Priority.java
├── dto/            # Data Transfer Objects
│   ├── TaskDTO.java
│   ├── CategoryDTO.java
│   └── ApiResponse.java
└── exception/      # Manejo de errores
    ├── ResourceNotFoundException.java
    └── GlobalExceptionHandler.java
```

## Endpoints REST

### Tareas `/api/tasks`

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/tasks` | Listar todas las tareas |
| GET | `/api/tasks?status=PENDING` | Filtrar por estado |
| GET | `/api/tasks?priority=HIGH` | Filtrar por prioridad |
| GET | `/api/tasks?categoryId=1` | Filtrar por categoría |
| GET | `/api/tasks?search=keyword` | Buscar por texto |
| GET | `/api/tasks/{id}` | Obtener tarea por ID |
| POST | `/api/tasks` | Crear tarea |
| PUT | `/api/tasks/{id}` | Actualizar tarea |
| PATCH | `/api/tasks/{id}/status?status=COMPLETED` | Cambiar estado |
| DELETE | `/api/tasks/{id}` | Eliminar tarea |

### Categorías `/api/categories`

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/categories` | Listar categorías |
| GET | `/api/categories/{id}` | Obtener por ID |
| POST | `/api/categories` | Crear categoría |
| PUT | `/api/categories/{id}` | Actualizar categoría |
| DELETE | `/api/categories/{id}` | Eliminar categoría |

### Ejemplo de request (crear tarea)

```json
POST /api/tasks
{
  "title": "Implementar autenticación JWT",
  "description": "Añadir seguridad con Spring Security y JWT",
  "status": "PENDING",
  "priority": "HIGH",
  "categoryId": 1,
  "dueDate": "2024-12-31T23:59:59"
}
```

### Ejemplo de response

```json
{
  "success": true,
  "message": "Tarea creada correctamente",
  "data": {
    "id": 1,
    "title": "Implementar autenticación JWT",
    "status": "PENDING",
    "priority": "HIGH",
    "createdAt": "2024-11-01T10:00:00"
  }
}
```

## Ejecución

### Opción 1: Docker Compose (recomendado)

```bash
docker-compose up --build
```

La aplicación estará disponible en `http://localhost:8080`

### Opción 2: Local con PostgreSQL

1. Crea la base de datos:
```sql
CREATE DATABASE taskmanager;
CREATE USER taskuser WITH PASSWORD 'taskpassword';
GRANT ALL PRIVILEGES ON DATABASE taskmanager TO taskuser;
```

2. Configura `application.properties` si es necesario.

3. Ejecuta:
```bash
mvn spring-boot:run
```

## Tests

```bash
mvn test
```

Los tests de integración usan H2 en memoria (no necesitan PostgreSQL).

## Conceptos practicados

- ✅ Arquitectura MVC en capas
- ✅ Spring Data JPA + Hibernate
- ✅ Repositorios con consultas personalizadas (`@Query`)
- ✅ DTOs y mapeo manual de entidades
- ✅ Manejo centralizado de excepciones (`@RestControllerAdvice`)
- ✅ Validaciones con Bean Validation (`@Valid`)
- ✅ Dockerización con multi-stage build
- ✅ Docker Compose con healthcheck
- ✅ Tests de integración con perfil de test (H2)
