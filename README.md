# API REST Herrera Sports

## Descripción
API REST para gestión de Usuarios y Productos, desarrollada en Java 17 con Spring Boot 3.1.5, siguiendo arquitectura POO con capas: Controller → Service → Repository.

**Tecnologías:**
- Java 17
- Spring Boot 3.1.5
- Maven
- Persistencia en memoria (Map)

---

## ARQUITECTURA POO

### Capas implementadas:
1. **Controller** - Recibe peticiones HTTP y delega al servicio
2. **Service** - Contiene toda la lógica de negocio y validaciones
3. **Repository** - Persiste datos en memoria con Map<Long, Entity>
4. **Model** - Entidades del dominio
5. **DTO** - Request/Response para transferencia de datos
6. **Exception** - Excepciones personalizadas y manejo centralizado

### Validaciones implementadas:

**Usuario:**
- Nombre no vacío
- Correo debe contener @
- Edad mayor a 0

**Producto:**
- Nombre no vacío
- Precio mayor a 0
- Stock no negativo

---

## ENDPOINTS DISPONIBLES

### 1. USUARIOS (CRUD)

#### ✅ Crear Usuario
```
POST /api/usuarios
Content-Type: application/json

{
  "nombre": "Juan Carlos",
  "correo": "juan@example.com",
  "edad": 25
}

RESPUESTA (201 Created):
{
  "id": 1,
  "nombre": "Juan Carlos",
  "correo": "juan@example.com",
  "edad": 25
}
```

#### ✅ Obtener todos los usuarios
```
GET /api/usuarios

RESPUESTA (200 OK):
[
  {
    "id": 1,
    "nombre": "Juan Carlos",
    "correo": "juan@example.com",
    "edad": 25
  },
  {
    "id": 2,
    "nombre": "Elena Houston",
    "correo": "elena@example.com",
    "edad": 30
  }
]
```

#### ✅ Obtener usuario por ID
```
GET /api/usuarios/1

RESPUESTA (200 OK):
{
  "id": 1,
  "nombre": "Juan Carlos",
  "correo": "juan@example.com",
  "edad": 25
}

Si no existe (404 Not Found):
{
  "codigo": 404,
  "estado": "ERROR",
  "mensaje": "Usuario con ID 999 no encontrado"
}
```

#### ✅ Actualizar usuario
```
PUT /api/usuarios/1
Content-Type: application/json

{
  "nombre": "Juan Carlos Herrera",
  "correo": "juan.herrera@example.com",
  "edad": 26
}

RESPUESTA (200 OK):
{
  "id": 1,
  "nombre": "Juan Carlos Herrera",
  "correo": "juan.herrera@example.com",
  "edad": 26
}
```

#### ✅ Eliminar usuario
```
DELETE /api/usuarios/1

RESPUESTA (204 No Content)
(sin cuerpo)

Si no existe (404 Not Found):
{
  "codigo": 404,
  "estado": "ERROR",
  "mensaje": "Usuario con ID 999 no encontrado"
}
```

---

### 2. PRODUCTOS (CRUD)

#### ✅ Crear Producto
```
POST /api/productos
Content-Type: application/json

{
  "nombre": "Balón de Fútbol",
  "precio": 45.99,
  "stock": 50
}

RESPUESTA (201 Created):
{
  "id": 1,
  "nombre": "Balón de Fútbol",
  "precio": 45.99,
  "stock": 50
}
```

#### ✅ Obtener todos los productos
```
GET /api/productos

RESPUESTA (200 OK):
[
  {
    "id": 1,
    "nombre": "Balón de Fútbol",
    "precio": 45.99,
    "stock": 50
  },
  {
    "id": 2,
    "nombre": "Camiseta Deportiva",
    "precio": 29.99,
    "stock": 100
  }
]
```

#### ✅ Obtener producto por ID
```
GET /api/productos/1

RESPUESTA (200 OK):
{
  "id": 1,
  "nombre": "Balón de Fútbol",
  "precio": 45.99,
  "stock": 50
}

Si no existe (404 Not Found):
{
  "codigo": 404,
  "estado": "ERROR",
  "mensaje": "Producto con ID 999 no encontrado"
}
```

#### ✅ Actualizar producto
```
PUT /api/productos/1
Content-Type: application/json

{
  "nombre": "Balón de Fútbol Premium",
  "precio": 59.99,
  "stock": 75
}

RESPUESTA (200 OK):
{
  "id": 1,
  "nombre": "Balón de Fútbol Premium",
  "precio": 59.99,
  "stock": 75
}
```

#### ✅ Eliminar producto
```
DELETE /api/productos/1

RESPUESTA (204 No Content)
(sin cuerpo)

Si no existe (404 Not Found):
{
  "codigo": 404,
  "estado": "ERROR",
  "mensaje": "Producto con ID 999 no encontrado"
}
```

---

### 3. SALUD

#### ✅ Health Check
```
GET /api/health

RESPUESTA (200 OK):
{
  "status": "OK",
  "mensaje": "API Herrera Sports está funcionando correctamente"
}
```

---

## MANEJO DE ERRORES

### Error 400 (Validación fallida)
```
{
  "codigo": 400,
  "estado": "ERROR",
  "mensaje": "El correo debe contener el símbolo @"
}
```

### Error 404 (Recurso no encontrado)
```
{
  "codigo": 404,
  "estado": "ERROR",
  "mensaje": "Usuario con ID 999 no encontrado"
}
```

### Error 500 (Error interno)
```
{
  "codigo": 500,
  "estado": "ERROR",
  "mensaje": "Error interno del servidor"
}
```

---

## EJEMPLOS JSON PARA POSTMAN

### Crear Usuario (Válido)
```json
{
  "nombre": "Mauricio Velazquez",
  "correo": "mauricio@example.com",
  "edad": 28
}
```

### Crear Usuario (Inválido - Falta @)
```json
{
  "nombre": "Pedro López",
  "correo": "pedrolópez.com",
  "edad": 35
}
```
**Error esperado:** `El correo debe contener el símbolo @`

### Crear Usuario (Inválido - Edad 0)
```json
{
  "nombre": "Luis García",
  "correo": "luis@example.com",
  "edad": 0
}
```
**Error esperado:** `La edad debe ser mayor a 0`

### Crear Producto (Válido)
```json
{
  "nombre": "Guantes de Boxeo",
  "precio": 89.99,
  "stock": 25
}
```

### Crear Producto (Inválido - Precio 0)
```json
{
  "nombre": "Casco",
  "precio": 0,
  "stock": 10
}
```
**Error esperado:** `El precio debe ser mayor a 0`

### Crear Producto (Inválido - Stock Negativo)
```json
{
  "nombre": "Zapatillas",
  "precio": 120.00,
  "stock": -5
}
```
**Error esperado:** `El stock no puede ser negativo`

---

## PASOS PARA COMPILAR Y EJECUTAR

### Opción 1: Con IntelliJ IDEA
1. Abrir el proyecto en IntelliJ
2. Click derecho en `pom.xml` → "Add as Maven Project"
3. Maven → `clean` → `compile` → `package`
4. Click derecho en `HerreraSportsApplication.java` → "Run"
5. Servidor disponible en: `http://localhost:8080`

### Opción 2: Con Terminal
```bash
# Compilar
mvn clean compile

# Empaquetar
mvn package

# Ejecutar
mvn spring-boot:run
```

### Opción 3: Ejecutar JAR compilado
```bash
java -jar target/herrera-sports-api-1.0.0.jar
```

---

## PROBAR EN POSTMAN

1. **Crear colección** con base URL: `http://localhost:8080`
2. **Crear usuario** (POST):
   - URL: `/api/usuarios`
   - Body: `{"nombre": "Juan", "correo": "juan@test.com", "edad": 25}`
3. **Listar usuarios** (GET):
   - URL: `/api/usuarios`
4. **Crear producto** (POST):
   - URL: `/api/productos`
   - Body: `{"nombre": "Balón", "precio": 45.99, "stock": 50}`
5. **Health check** (GET):
   - URL: `/api/health`

---

## ESTRUCTURA DEL CÓDIGO

```
com.herrera.sports
├── controller/
│   ├── UsuarioController        → REST endpoints /api/usuarios
│   ├── ProductoController       → REST endpoints /api/productos
│   └── HealthController         → REST endpoint /api/health
│
├── service/
│   ├── UsuarioService           → Interfaz
│   ├── UsuarioServiceImpl        → Lógica, validaciones, transformaciones
│   ├── ProductoService          → Interfaz
│   └── ProductoServiceImpl       → Lógica, validaciones, transformaciones
│
├── repository/
│   ├── UsuarioRepository        → Interfaz
│   ├── UsuarioRepositoryImpl     → Persistencia con Map<Long, Usuario>
│   ├── ProductoRepository       → Interfaz
│   └── ProductoRepositoryImpl    → Persistencia con Map<Long, Producto>
│
├── model/
│   ├── Usuario                  → Entidad con getters/setters
│   └── Producto                 → Entidad con getters/setters
│
├── dto/
│   ├── UsuarioRequest           → Request para crear/actualizar usuario
│   ├── UsuarioResponse          → Response con datos del usuario
│   ├── ProductoRequest          → Request para crear/actualizar producto
│   ├── ProductoResponse         → Response con datos del producto
│   └── HealthResponse           → Response del health check
│
└── exception/
    ├── InvalidInputException    → Para validaciones fallidas (400)
    ├── ResourceNotFoundException → Para recursos no encontrados (404)
    └── GlobalExceptionHandler   → Maneja todas las excepciones
```

---

## REQUISITOS POO CUMPLIDOS

✅ 1. **Encapsulación** - Atributos privados con getters/setters
✅ 2. **Herencia** - ServiceImpl implementa Service
✅ 3. **Polimorfismo** - Repository pattern con interfaces
✅ 4. **Abstracción** - Excepciones personalizadas y manejo centralizado
✅ 5. **Separación de responsabilidades** - 6 capas claramente definidas
✅ 6. **SOLID - Single Responsibility** - Cada clase tiene una responsabilidad
✅ 7. **SOLID - Dependency Injection** - @Autowired para inyección de dependencias
✅ 8. **SOLID - Interface Segregation** - Interfaces específicas por dominio

---

## VALIDACIONES IMPLEMENTADAS

| Campo | Regla | Mensaje de Error |
|-------|-------|-----------------|
| Usuario.nombre | No vacío | El nombre del usuario no puede estar vacío |
| Usuario.correo | Contiene @ | El correo debe contener el símbolo @ |
| Usuario.edad | Mayor a 0 | La edad debe ser mayor a 0 |
| Producto.nombre | No vacío | El nombre del producto no puede estar vacío |
| Producto.precio | Mayor a 0 | El precio debe ser mayor a 0 |
| Producto.stock | No negativo | El stock no puede ser negativo |

---

## NOTAS IMPORTANTES

- **Sin Base de Datos**: Datos almacenados en memoria con `Map<Long, Entity>`
- **Sin JPA/Hibernate**: Repositorio manual implementado
- **Sin Relaciones**: Usuarios y Productos son independientes
- **Código Limpio**: Apropiado para estudiantes de segundo semestre
- **Generación de IDs**: Simple con contador incremental (Long idCounter)

---

**Desarrollado por:** Diego Alejandro Herrera Puentes
**Curso:** Programación Orientada a Objetos - Segundo Semestre
**Fecha:** 2026
