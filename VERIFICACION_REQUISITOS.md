# VERIFICACIÓN DE REQUISITOS POO - HERRERA SPORTS API

## ✅ REQUISITO 1: ENCAPSULACIÓN
**Descripción:** Uso de modificadores de acceso y getters/setters

**Implementación:**
- **Archivo:** `model/Usuario.java` y `model/Producto.java`
- Todos los atributos son privados: `private Long id`, `private String nombre`, etc.
- Acceso controlado mediante getters y setters públicos
- No hay acceso directo a los atributos desde fuera de la clase

```java
public class Usuario {
    private Long id;
    private String nombre;
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
```

---

## ✅ REQUISITO 2: HERENCIA
**Descripción:** Uso de clases que heredan de otras (directa o indirecta)

**Implementación:**
- **Archivo:** `service/UsuarioServiceImpl.java` implementa `UsuarioService`
- **Archivo:** `service/ProductoServiceImpl.java` implementa `ProductoService`
- **Archivo:** `repository/UsuarioRepositoryImpl.java` implementa `UsuarioRepository`
- **Archivo:** `repository/ProductoRepositoryImpl.java` implementa `ProductoRepository`

```java
public interface UsuarioService {
    UsuarioResponse crearUsuario(UsuarioRequest request);
    // más métodos...
}

public class UsuarioServiceImpl implements UsuarioService {
    // Implementa todos los métodos de la interfaz
}
```

---

## ✅ REQUISITO 3: POLIMORFISMO
**Descripción:** Comportamiento diferente según el tipo de objeto

**Implementación:**
- **Pattern:** Repository Pattern con interfaces
- Las clases de implementación (`UsuarioRepositoryImpl`, `ProductoRepositoryImpl`) pueden ser usadas a través de sus interfaces
- Spring inyecta la implementación correcta mediante `@Autowired private UsuarioRepository usuarioRepository`
- El código del servicio no necesita saber si es `UsuarioRepositoryImpl` o otra implementación

```java
@Service
public class UsuarioServiceImpl implements UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;  // Polimorfismo: puede ser cualquier implementación
    
    public UsuarioResponse crearUsuario(UsuarioRequest request) {
        Usuario usuario = new Usuario();
        Usuario guardado = usuarioRepository.guardar(usuario);  // Llamada polimórfica
    }
}
```

---

## ✅ REQUISITO 4: ABSTRACCIÓN
**Descripción:** Ocultamiento de detalles complejos, exposición de interfaces simples

**Implementación:**
- **Interfaces:** `UsuarioService`, `ProductoService`, `UsuarioRepository`, `ProductoRepository`
- Estas interfaces definen el contrato sin exponer la implementación
- Los controllers no conocen detalles de cómo se persisten los datos
- Los servicios no conocen detalles de cómo responden los controllers

```java
public interface UsuarioRepository {
    Usuario guardar(Usuario usuario);
    Optional<Usuario> obtenerPorId(Long id);
    List<Usuario> obtenerTodos();
}

// La implementación con Map está oculta
public class UsuarioRepositoryImpl implements UsuarioRepository {
    private final Map<Long, Usuario> usuarios = new HashMap<>();
    // Detalles de implementación ocultos
}
```

---

## ✅ REQUISITO 5: SEPARACIÓN DE RESPONSABILIDADES
**Descripción:** Cada clase tiene una única responsabilidad (SRP)

**Implementación:**

| Clase | Responsabilidad |
|-------|-----------------|
| `Usuario.java` | Representar datos de usuario con getters/setters |
| `Producto.java` | Representar datos de producto con getters/setters |
| `UsuarioController.java` | Recibir peticiones HTTP y delegar |
| `ProductoController.java` | Recibir peticiones HTTP y delegar |
| `UsuarioServiceImpl.java` | Lógica de negocio y validaciones de usuario |
| `ProductoServiceImpl.java` | Lógica de negocio y validaciones de producto |
| `UsuarioRepositoryImpl.java` | Persistencia de usuario en memoria |
| `ProductoRepositoryImpl.java` | Persistencia de producto en memoria |
| `GlobalExceptionHandler.java` | Manejo centralizado de excepciones |
| `UsuarioRequest/Response.java` | Transferencia de datos |

Cada clase cumple una función específica y no se mezclan responsabilidades.

---

## ✅ REQUISITO 6: DEPENDENCY INJECTION (SOLID - Inversión de Control)
**Descripción:** Las dependencias se inyectan, no se crean internamente

**Implementación:**
```java
@Service
public class UsuarioServiceImpl implements UsuarioService {
    @Autowired  // Spring inyecta la dependencia automáticamente
    private UsuarioRepository usuarioRepository;
}

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    @Autowired  // Spring inyecta la dependencia automáticamente
    private UsuarioService usuarioService;
}
```

---

## ✅ REQUISITO 7: MANEJO DE EXCEPCIONES PERSONALIZADO
**Descripción:** Excepciones específicas del dominio y manejo centralizado

**Implementación:**
- **Archivo:** `exception/InvalidInputException.java` - Para errores de validación (400)
- **Archivo:** `exception/ResourceNotFoundException.java` - Para recursos no encontrados (404)
- **Archivo:** `exception/GlobalExceptionHandler.java` - Centraliza el manejo

```java
// Lanzar excepción personalizada en el servicio
if (!request.getCorreo().contains("@")) {
    throw new InvalidInputException("El correo debe contener el símbolo @");
}

// GlobalExceptionHandler la captura y convierte en HTTP 400
@ExceptionHandler(InvalidInputException.class)
public ResponseEntity<Map<String, Object>> manejarInvalidInputException(InvalidInputException ex) {
    // ... retorna JSON con código 400
}
```

---

## ✅ REQUISITO 8: ARQUITECTURA EN CAPAS
**Descripción:** Separación clara en capas (Controller → Service → Repository)

**Implementación:**

```
CAPA 1: CONTROLLER (Presentación HTTP)
├── UsuarioController
├── ProductoController
└── HealthController

CAPA 2: SERVICE (Lógica de Negocio)
├── UsuarioService (interfaz)
├── UsuarioServiceImpl (implementación)
├── ProductoService (interfaz)
└── ProductoServiceImpl (implementación)

CAPA 3: REPOSITORY (Persistencia)
├── UsuarioRepository (interfaz)
├── UsuarioRepositoryImpl (Map en memoria)
├── ProductoRepository (interfaz)
└── ProductoRepositoryImpl (Map en memoria)

CAPA 4: MODEL (Dominio)
├── Usuario
└── Producto

CAPA 5: DTO (Transferencia de Datos)
├── UsuarioRequest/Response
├── ProductoRequest/Response
└── HealthResponse

CAPA 6: EXCEPTION (Manejo de Errores)
├── InvalidInputException
├── ResourceNotFoundException
└── GlobalExceptionHandler
```

Las capas se comunican de forma ascendente:
- Controller → Service → Repository → Model
- Cada capa tiene su responsabilidad clara
- No hay comunicación lateral (ej: Controller no accede directamente a Repository)

---

## ✅ RESUMEN DE CUMPLIMIENTO

| # | Requisito POO | Cumplido | Evidencia |
|---|---|---|---|
| 1 | Encapsulación | ✅ | model/Usuario.java, model/Producto.java (privados + getters/setters) |
| 2 | Herencia | ✅ | service/*Impl.java, repository/*Impl.java (implement interfaces) |
| 3 | Polimorfismo | ✅ | Pattern de inyección por interfaz (@Autowired) |
| 4 | Abstracción | ✅ | Interfaces para Service y Repository |
| 5 | SRP | ✅ | Cada clase tiene una responsabilidad única |
| 6 | DI/IoC | ✅ | @Autowired en controllers y services |
| 7 | Excepciones | ✅ | 2 excepciones + GlobalExceptionHandler |
| 8 | Arquitectura | ✅ | 6 capas claramente separadas |

**CONCLUSIÓN:** El proyecto implementa correctamente todos los conceptos de Programación Orientada a Objetos requeridos para segundo semestre, con una arquitectura limpia, escalable y apropiada para aprendizaje académico.

---

**Fecha de Verificación:** 7 de mayo de 2026
**Desarrollador:** Diego Alejandro Herrera Puentes
**Asignatura:** Programación Orientada a Objetos
**Semestre:** Segundo
