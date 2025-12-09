# 🎯 Controllers y DTOs - Documentación Completa

## 📋 Descripción General

El proyecto implementa una **arquitectura REST de capas** con separación clara de responsabilidades:
- **Controllers**: Manejan las solicitudes HTTP y coordinan las respuestas
- **DTOs**: Transportan datos entre capas sin exponer las entidades
- **Services**: Contienen la lógica de negocio
- **Repositories**: Acceso a base de datos

---

## 🏗️ Estructura de Carpetas

```
src/main/java/com/example/electronica_api/
├── controller/          ← Controllers REST
│   ├── AuthController.java
│   ├── CategoriaController.java
│   ├── PedidoController.java
│   ├── ProductoController.java
│   └── UsuarioController.java
├── dto/                 ← Data Transfer Objects
│   ├── ApiResponse.java
│   ├── AuthResponseDTO.java
│   ├── CategoriaCreateDTO.java
│   ├── CategoriaDTO.java
│   ├── CategoriaUpdateDTO.java
│   ├── LoginDTO.java
│   ├── PageDTO.java
│   ├── PaginatedResponseDTO.java
│   ├── PedidoCreateDTO.java
│   ├── PedidoDTO.java
│   ├── PedidoUpdateDTO.java
│   ├── ProductoCreateDTO.java
│   ├── ProductoDTO.java
│   ├── ProductoUpdateDTO.java
│   ├── RegisterDTO.java
│   └── UsuarioDTO.java
└── service/             ← Lógica de negocio
```

---

## 📦 DTOs - Data Transfer Objects

### **Patrones de DTOs Implementados**

#### 1. **DTOs de Lectura** (GET responses)
Contienen TODOS los campos del recurso, incluyendo `id` y `timestamps`.

```java
// ProductoDTO - Para mostrar producto completo
@Data
public class ProductoDTO {
    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer stock;
    private String categoria;
    private String sku;
    private Boolean activo;
    private Double rating;
}
```

**Uso**: Respuestas de `GET /api/v1/productos/{id}`

---

#### 2. **DTOs de Creación** (POST requests)
Solo campos requeridos para crear un nuevo recurso. SIN `id`.

```java
// ProductoCreateDTO - Para crear nuevo producto
@Data
public class ProductoCreateDTO {
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100)
    private String nombre;
    
    @Size(max = 500)
    private String descripcion;
    
    @NotNull
    @DecimalMin("0.01")
    private Double precio;
    
    @NotNull
    @Min(0)
    private Integer stock;
    
    @NotBlank
    private String categoria;
    
    @NotBlank
    @Pattern(regexp = "^[A-Z0-9-]+$")
    private String sku;
}
```

**Uso**: Body de `POST /api/v1/productos`

---

#### 3. **DTOs de Actualización** (PUT/PATCH requests)
Todos los campos son OPCIONALES (null-safe).

```java
// ProductoUpdateDTO - Para actualizar parcialmente
@Data
public class ProductoUpdateDTO {
    @Size(min = 3, max = 100)
    private String nombre;  // opcional
    
    @Size(max = 500)
    private String descripcion;  // opcional
    
    @DecimalMin("0.01")
    private Double precio;  // opcional
    
    @Min(0)
    private Integer stock;  // opcional
    
    private String categoria;  // opcional
    
    @DecimalMin("0.0")
    @DecimalMax("5.0")
    private Double rating;  // opcional
    
    private Boolean activo;  // opcional
}
```

**Uso**: Body de `PUT /api/v1/productos/{id}` o `PATCH /api/v1/productos/{id}`

---

### **DTOs por Recurso**

#### 📦 **PRODUCTOS**
| DTO | Propósito | Campos | Validaciones |
|-----|-----------|--------|--------------|
| `ProductoDTO` | Respuesta GET | id + 8 campos | @NotBlank, @Size, @DecimalMin, @Min |
| `ProductoCreateDTO` | POST (crear) | 6 campos (sin id) | @NotBlank, @Pattern, @DecimalMin |
| `ProductoUpdateDTO` | PUT/PATCH (actualizar) | 6 campos opcionales | Mismas validaciones pero opcionales |

---

#### 🏷️ **CATEGORÍAS**
| DTO | Propósito | Campos | Validaciones |
|-----|-----------|--------|--------------|
| `CategoriaDTO` | Respuesta GET | id, nombre, descripcion, activo | @NotBlank, @Size |
| `CategoriaCreateDTO` | POST (crear) | nombre, descripcion | @NotBlank, @Size |
| `CategoriaUpdateDTO` | PUT/PATCH (actualizar) | nombre, descripcion, activo (opcionales) | @Size (sin @NotBlank) |

---

#### 📦 **PEDIDOS**
| DTO | Propósito | Campos | Validaciones |
|-----|-----------|--------|--------------|
| `PedidoDTO` | Respuesta GET | id + campos completos | @NotNull, @Email, @DecimalMin |
| `PedidoCreateDTO` | POST (crear) | email, montoTotal, notas | @NotNull, @Email |
| `PedidoUpdateDTO` | PATCH (actualizar estado) | estado, notas (opcionales) | @Size |

---

#### 👤 **USUARIOS**
| DTO | Propósito | Uso |
|-----|-----------|-----|
| `UsuarioDTO` | Respuesta GET | Mostrar usuario sin contraseña |
| `LoginDTO` | POST /auth/login | Autenticarse con username/password |
| `RegisterDTO` | POST /auth/register | Crear nuevo usuario |
| `AuthResponseDTO` | Respuesta de auth | JWT token + usuario info |

---

### **DTO de Respuesta Global**

#### 1. **ApiResponse** - Respuesta Estándar
```java
@Data
public class ApiResponse<T> {
    private boolean success;           // true/false
    private String message;            // Mensaje descriptivo
    private T data;                    // Datos (genérico)
    private LocalDateTime timestamp;   // Cuando se generó
    
    // Factory methods
    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<>(true, message, data, LocalDateTime.now());
    }
    
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, message, null, LocalDateTime.now());
    }
}
```

**Ejemplo de respuesta**:
```json
{
    "success": true,
    "message": "Producto creado exitosamente",
    "data": {
        "id": 1,
        "nombre": "Laptop HP",
        "precio": 899.99,
        "stock": 10,
        "categoria": "Computadoras",
        "sku": "HP-LAP-001",
        "activo": true,
        "rating": 0.0
    },
    "timestamp": "2025-12-09T19:53:33.123456"
}
```

---

#### 2. **PageDTO** - Respuesta Paginada
```java
@Data
public class PageDTO<T> {
    private List<T> content;           // Datos de la página
    private int pageNumber;            // Número de página (0-indexed)
    private int pageSize;              // Tamaño de página
    private long totalElements;        // Total de elementos
    private int totalPages;            // Total de páginas
    private boolean last;              // ¿Es la última página?
    private boolean first;             // ¿Es la primera página?
    private int numberOfElements;      // Elementos en esta página
}
```

---

## 🎮 Controllers - Endpoints REST

### **1️⃣ ProductoController**
**Endpoint base**: `/api/v1/productos`

| Método | Endpoint | DTO Request | DTO Response | Descripción |
|--------|----------|------------|--------------|-------------|
| **GET** | `/` | - | `List<ProductoDTO>` | Obtener todos |
| **GET** | `/activos` | - | `List<ProductoDTO>` | Solo activos |
| **GET** | `/{id}` | - | `ProductoDTO` | Por ID |
| **GET** | `/sku/{sku}` | - | `ProductoDTO` | Por SKU |
| **GET** | `/categoria/{cat}` | - | `List<ProductoDTO>` | Por categoría |
| **GET** | `/buscar?nombre=x` | - | `List<ProductoDTO>` | Buscar por nombre |
| **POST** | `/` | `ProductoCreateDTO` | `ProductoDTO` | Crear nuevo |
| **PUT** | `/{id}` | `ProductoUpdateDTO` | `ProductoDTO` | Actualizar |
| **PATCH** | `/{id}` | `ProductoUpdateDTO` | `ProductoDTO` | Actualizar parcial |
| **DELETE** | `/{id}` | - | - | Eliminar |
| **PUT** | `/{id}/desactivar` | - | `ProductoDTO` | Desactivar (soft delete) |
| **PUT** | `/{id}/activar` | - | `ProductoDTO` | Reactivar |

**Ejemplo de request/response**:

```bash
# Crear producto
curl -X POST http://localhost:8080/api/v1/productos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Laptop HP Pavilion",
    "descripcion": "Intel Core i7, 16GB RAM",
    "precio": 899.99,
    "stock": 10,
    "categoria": "Computadoras",
    "sku": "HP-PAV-001"
  }'

# Response:
{
    "success": true,
    "message": "Producto creado exitosamente",
    "data": {
        "id": 1,
        "nombre": "Laptop HP Pavilion",
        "descripcion": "Intel Core i7, 16GB RAM",
        "precio": 899.99,
        "stock": 10,
        "categoria": "Computadoras",
        "sku": "HP-PAV-001",
        "activo": true,
        "rating": 0.0
    },
    "timestamp": "2025-12-09T19:53:33.123"
}
```

---

### **2️⃣ CategoriaController**
**Endpoint base**: `/api/v1/categorias`

| Método | Endpoint | DTO Request | DTO Response | Descripción |
|--------|----------|------------|--------------|-------------|
| **GET** | `/` | - | `List<CategoriaDTO>` | Obtener todas |
| **GET** | `/activas` | - | `List<CategoriaDTO>` | Solo activas |
| **GET** | `/{id}` | - | `CategoriaDTO` | Por ID |
| **GET** | `/nombre/{nombre}` | - | `CategoriaDTO` | Por nombre |
| **POST** | `/` | `CategoriaCreateDTO` | `CategoriaDTO` | Crear |
| **PUT** | `/{id}` | `CategoriaUpdateDTO` | `CategoriaDTO` | Actualizar |
| **PATCH** | `/{id}` | `CategoriaUpdateDTO` | `CategoriaDTO` | Actualizar parcial |
| **DELETE** | `/{id}` | - | - | Eliminar |
| **PUT** | `/{id}/desactivar` | - | `CategoriaDTO` | Desactivar |
| **PUT** | `/{id}/activar` | - | `CategoriaDTO` | Activar |

---

### **3️⃣ PedidoController**
**Endpoint base**: `/api/v1/pedidos`

| Método | Endpoint | DTO Request | DTO Response | Descripción |
|--------|----------|------------|--------------|-------------|
| **GET** | `/` | - | `List<PedidoDTO>` | Obtener todos |
| **GET** | `/{id}` | - | `PedidoDTO` | Por ID |
| **GET** | `/numero/{numeroPedido}` | - | `PedidoDTO` | Por número |
| **GET** | `/cliente/{email}` | - | `List<PedidoDTO>` | Por cliente |
| **POST** | `/` | `PedidoCreateDTO` | `PedidoDTO` | Crear |
| **PUT** | `/{id}` | `PedidoUpdateDTO` | `PedidoDTO` | Actualizar |
| **DELETE** | `/{id}` | - | - | Eliminar |

**Estados de Pedido**:
```
PENDIENTE    → Pedido creado, pendiente de procesamiento
PROCESANDO   → En procesamiento
ENVIADO      → Enviado al cliente
ENTREGADO    → Entregado
CANCELADO    → Cancelado
```

---

### **4️⃣ AuthController**
**Endpoint base**: `/api/v1/auth`

| Método | Endpoint | DTO Request | DTO Response | Descripción |
|--------|----------|------------|--------------|-------------|
| **POST** | `/login` | `LoginDTO` | `AuthResponseDTO` | Autenticar usuario |
| **POST** | `/register` | `RegisterDTO` | `AuthResponseDTO` | Registrar nuevo |
| **POST** | `/refresh` | `RefreshTokenRequest` | `AuthResponseDTO` | Refrescar token |
| **POST** | `/logout` | - | `ApiResponse` | Cerrar sesión |

---

### **5️⃣ UsuarioController**
**Endpoint base**: `/api/v1/usuarios`

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| **GET** | `/health` | Health check del sistema |
| **GET** | `/perfil` | Info del usuario autenticado |

---

## 🔄 Flujo de Datos: Create → Read → Update → Delete

### **CREATE (POST)**
```
Request JSON (CreateDTO)
    ↓
Controller.crear()
    ↓
Validación @Valid
    ↓
Conversion CreateDTO → DTO
    ↓
Service.crear(DTO)
    ↓
Repository.save(Entity)
    ↓
Response: ApiResponse<DTO>
```

---

### **READ (GET)**
```
Request URL (parámetros)
    ↓
Controller.obtenerPorId(id)
    ↓
Service.obtenerPorId(id)
    ↓
Repository.findById(id)
    ↓
Entity → DTO (convertirADTO)
    ↓
Response: ApiResponse<DTO>
```

---

### **UPDATE (PUT/PATCH)**
```
Request JSON (UpdateDTO)
    ↓
Controller.actualizar(id, UpdateDTO)
    ↓
Validación @Valid (solo si @NotNull)
    ↓
Obtener Entity actual
    ↓
Aplicar cambios (null-safe)
    ↓
Service.actualizar(id, DTO)
    ↓
Repository.save(Entity)
    ↓
Response: ApiResponse<DTO>
```

**Diferencia PUT vs PATCH**:
- **PUT**: Reemplaza completamente (todos campos)
- **PATCH**: Actualiza parcialmente (solo campos no-null)

---

### **DELETE (DELETE)**
```
Request URL (ID)
    ↓
Controller.eliminar(id)
    ↓
Service.eliminar(id)
    ↓
Repository.deleteById(id)
    ↓
Response: 204 No Content
```

---

## ✅ Validaciones en DTOs

### **Validaciones Estándar**
```java
@NotNull       // No puede ser null
@NotBlank      // No puede ser null o vacío
@Size(min=3, max=100)  // Longitud entre 3 y 100
@Min(0)        // Mínimo 0
@Max(100)      // Máximo 100
@DecimalMin("0.01")    // Decimal mínimo
@Email         // Formato email válido
@Pattern(regexp="...")  // Expresión regular
@Digits(integer=10, fraction=2)  // 10 dígitos enteros, 2 decimales
```

### **Ejemplo de DTO con Validaciones**
```java
@Data
public class ProductoCreateDTO {
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100, message = "Entre 3-100 caracteres")
    private String nombre;
    
    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "Debe ser > 0")
    @Digits(integer = 10, fraction = 2)
    private Double precio;
    
    @NotNull
    @Min(value = 0, message = "No puede ser negativo")
    private Integer stock;
}
```

### **Manejo de Errores**
```json
{
    "success": false,
    "message": "Error de validación",
    "timestamp": "2025-12-09T19:53:33.123",
    "errors": {
        "nombre": "El nombre es obligatorio",
        "precio": "Debe ser > 0",
        "stock": "No puede ser negativo"
    }
}
```

---

## 🔐 Anotaciones de Seguridad

```java
@PreAuthorize("hasRole('ADMIN')")           // Solo ADMIN
@PreAuthorize("hasRole('USER')")            // Solo USER
@PreAuthorize("hasAnyRole('ADMIN','USER')") // ADMIN o USER
@PreAuthorize("hasRole('ADMIN') or authentication.name == #username")  // ADMIN o sí mismo
```

---

## 📊 Resumen de Endpoints

### **Total de Endpoints: 34+**

```
Productos:  12 endpoints
Categorías: 10 endpoints
Pedidos:     7 endpoints
Usuarios:    2 endpoints
Auth:        4 endpoints
─────────────────────────
TOTAL:      35 endpoints
```

---

## 🚀 Ejemplos de Uso

### **1. Crear Producto**
```bash
curl -X POST http://localhost:8080/api/v1/productos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "iPhone 15",
    "descripcion": "Apple iPhone 15 Pro Max",
    "precio": 1299.99,
    "stock": 5,
    "categoria": "Telefonos",
    "sku": "IPHONE-15P-MAX"
  }'
```

### **2. Obtener Producto por ID**
```bash
curl -X GET http://localhost:8080/api/v1/productos/1
```

### **3. Actualizar Parcialmente Producto**
```bash
curl -X PATCH http://localhost:8080/api/v1/productos/1 \
  -H "Content-Type: application/json" \
  -d '{
    "precio": 1199.99,
    "stock": 3
  }'
```

### **4. Desactivar Producto**
```bash
curl -X PUT http://localhost:8080/api/v1/productos/1/desactivar
```

### **5. Buscar por Nombre**
```bash
curl -X GET "http://localhost:8080/api/v1/productos/buscar?nombre=iPhone"
```

---

## 📈 Mejores Prácticas Implementadas

✅ **Separación de Concerns**: Controllers → Services → Repositories  
✅ **DTOs específicos**: CreateDTO, UpdateDTO, ReadDTO  
✅ **Validaciones robustas**: @Valid, @NotNull, etc.  
✅ **Respuestas consistentes**: ApiResponse<T> para todo  
✅ **Códigos HTTP correctos**: 200, 201, 204, 400, 404, 500  
✅ **Documentación en Controllers**: JavaDoc completo  
✅ **Null-safe updates**: Campos opcionales en UpdateDTO  
✅ **Timestamps**: Cada respuesta incluye fecha/hora  
✅ **Mensajes descriptivos**: Claro para debugging  
✅ **Manejo de errores**: Custom exceptions + Global ExceptionHandler  

---

## 📚 Referencias

- **Spring Boot REST**: https://spring.io/guides/gs/rest-service/
- **DTOs Pattern**: https://en.wikipedia.org/wiki/Data_transfer_object
- **Jakarta Validation**: https://jakarta.ee/learn/articles/bean-validation-3-0/
- **HTTP Status Codes**: https://httpwg.org/specs/rfc7231.html#status.codes

---

**Última actualización**: 09/12/2025  
**Versión**: 1.0  
**Estado**: ✅ Producción
