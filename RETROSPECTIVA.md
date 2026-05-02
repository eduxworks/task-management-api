# Retrospectiva del Proyecto - Lista de Tareas API

## 📋 Resumen del Proyecto

**Proyecto:** API REST CRUD de Lista de Tareas  
**Tecnología:** Spring Boot 4.0.6 + PostgreSQL  
**Estado:** ✅ Completado y funcional  
**Fecha:** 2 de Mayo de 2026

---

## 🎯 Objetivos Alcanzados

✅ **Estructura CRUD completa** implementada en Spring Boot  
✅ **Base de datos PostgreSQL** configurada y conectada  
✅ **Autenticación de credenciales** mediante archivo `.env`  
✅ **Endpoints REST** totalmente funcionales  
✅ **Entidad Task** con campos dinámicos (fechaCreacion, fechaCompletada)  
✅ **Arquitectura en capas** (Controller → Service → Repository)  

---

## 📦 Componentes Implementados

### 1. **Dependencias Agregadas**
- `spring-boot-starter-web` - Para REST API
- `spring-boot-starter-data-jpa` - Para ORM y persistencia
- `postgresql:42.6.0` - Driver de PostgreSQL

### 2. **Configuración**
- **application.properties** - Conexión a PostgreSQL usando variables de `.env`
- **Java 21** - Versión JDK moderna
- **Hibernate** - Generación automática de tablas (DDL: update)

### 3. **Modelos y Entidades**
- **Task.java** - Entidad con:
  - `id` (PK, auto-generado)
  - `titulo` (requerido)
  - `descripcion` (requerido)
  - `completada` (Boolean, default: false)
  - `fechaCreacion` (auto-asignada con @PrePersist)
  - `fechaCompletada` (auto-asignada al marcar completada)

### 4. **Capas de Arquitectura**

#### Repository (TaskRepository.java)
- Extiende `JpaRepository<Task, Long>`
- Manejo automático de CRUD básico

#### Service (TaskService.java)
- `obtenerTodas()` - Listar todas las tareas
- `obtenerPorId(Long id)` - Buscar por ID
- `crear(Task task)` - Crear nueva tarea
- `actualizar(Long id, Task taskActualizada)` - Actualizar tarea existente
- `eliminar(Long id)` - Eliminar tarea

#### Controller (TaskController.java)
- **GET** `/api/tareas` - Obtener todas las tareas
- **GET** `/api/tareas/{id}` - Obtener tarea por ID
- **POST** `/api/tareas` - Crear nueva tarea
- **PUT** `/api/tareas/{id}` - Actualizar tarea
- **DELETE** `/api/tareas/{id}` - Eliminar tarea

---

## 🔧 Configuración de Base de Datos

**Archivo:** `.env`
```
POSTGRES_USER=postgres
POSTGRES_PASSWORD=postgres_password_123
POSTGRES_DB=cc_db
PORT=5435
```

**Tabla generada automáticamente:** `tasks`

---

## 🚀 Cómo Ejecutar

### Requisitos previos:
- Java 21+
- PostgreSQL en `localhost:5435`
- Maven (viene con `mvnw`)

### Comandos:
```bash
# Limpiar y compilar
mvn clean install

# Ejecutar la aplicación
mvnw spring-boot:run
```

La API estará disponible en: `http://localhost:8080/api/tareas`

---

## 📝 Ejemplos de Uso

### Crear tarea:
```bash
curl -X POST http://localhost:8080/api/tareas \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Mi tarea","descripcion":"Descripción"}'
```

### Marcar como completada:
```bash
curl -X PUT http://localhost:8080/api/tareas/1 \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Mi tarea","descripcion":"Descripción","completada":true}'
```

---

## ✨ Características Automáticas

- ✅ **Timestamp de creación** - Se asigna automáticamente al crear
- ✅ **Timestamp de completación** - Se asigna cuando `completada = true`
- ✅ **Validaciones** - Campos requeridos en la entidad
- ✅ **Respuestas HTTP** - Códigos correctos (201 Create, 204 Delete, 404 Not Found)

---

## 📊 Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/list/task/
│   │   ├── TaskApplication.java (Clase principal)
│   │   ├── controller/
│   │   │   └── TaskController.java
│   │   ├── service/
│   │   │   └── TaskService.java
│   │   ├── repository/
│   │   │   └── TaskRepository.java
│   │   └── model/
│   │       └── Task.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/list/task/
        └── TaskApplicationTests.java
```

---

## 🎓 Lecciones Aprendidas

1. **Arquitectura en capas** - Separación clara de responsabilidades (Controller → Service → Repository)
2. **Spring Data JPA** - Reduce significativamente el código boilerplate
3. **@PrePersist** - Útil para asignar valores por defecto
4. **Environment variables** - Mantener credenciales seguras en `.env`
5. **Dialectos de Hibernate** - PostgreSQL requiere configuración específica

---

## 🔮 Mejoras Futuras (Opcional)

- [ ] Agregar validaciones con `@Valid` y `@NotNull`
- [ ] Implementar paginación en `obtenerTodas()`
- [ ] Filtros por estado (completada/pendiente)
- [ ] Autenticación/Autorización
- [ ] Tests unitarios y de integración
- [ ] Documentación Swagger/OpenAPI
- [ ] Soft delete para tareas
- [ ] Búsqueda por título/descripción

---

## 📅 Historial de Cambios

| Fecha | Descripción |
|-------|-------------|
| 2026-05-02 | Proyecto completado - CRUD funcional |
| 2026-05-02 | Configuración PostgreSQL implementada |
| 2026-05-02 | Estructura en capas completada |

---

**Generado con ❤️ usando Spring Boot 4.0.6**
