# 🎯 ARQUITECTURA Y DIAGRAMA DE LA API REST

## Arquitectura en Capas

```
┌────────────────────────────────────────────────────────────────┐
│                    CLIENTE / POSTMAN / CURL                    │
└────────────────────────────────────┬───────────────────────────┘
                                     │
                    ┌────────────────▼────────────────┐
                    │   REST CONTROLLERS (Port 8080)  │
                    │  - ProductoController           │
                    │  - CategoriaController          │
                    │  - PedidoController             │
                    └────────────────┬────────────────┘
                                     │
                    ┌────────────────▼────────────────┐
                    │  SERVICES (Lógica de Negocio)  │
                    │  - ProductoService              │
                    │  - CategoriaService             │
                    │  - PedidoService                │
                    └────────────────┬────────────────┘
                                     │
                    ┌────────────────▼────────────────┐
                    │  REPOSITORIES (Datos)           │
                    │  - ProductoRepository           │
                    │  - CategoriaRepository          │
                    │  - PedidoRepository             │
                    └────────────────┬────────────────┘
                                     │
                    ┌────────────────▼────────────────┐
                    │   BASE DE DATOS (H2/MySQL)      │
                    │   - PRODUCTOS                   │
                    │   - CATEGORIAS                  │
                    │   - PEDIDOS                     │
                    └────────────────────────────────┘
```

---

## Flujo de Solicitud HTTP

```
1. CLIENTE
   │
   ├─ GET /api/v1/productos
   │
   ▼
2. CONTROLLER
   ├─ Recibe la solicitud HTTP
   ├─ Mapea a método REST
   │
   ▼
3. SERVICE
   ├─ Valida la entrada
   ├─ Ejecuta lógica de negocio
   ├─ Convierte a DTO
   │
   ▼
4. REPOSITORY
   ├─ Accede a la BD
   ├─ Ejecuta query
   │
   ▼
5. BASE DE DATOS
   ├─ Busca los datos
   ├─ Retorna resultados
   │
   ▼
6. REPOSITORY
   ├─ Mapea resultados
   │
   ▼
7. SERVICE
   ├─ Convierte a DTO
   │
   ▼
8. CONTROLLER
   ├─ Construye respuesta ApiResponse
   ├─ Define código de estado (200)
   │
   ▼
9. CLIENTE
   ├─ Recibe JSON estructurado
   └─ Status Code: 200 OK
```

---

## Estructura de Directorios

```
electronica-api/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/electronica_api/
│   │   │       ├── controller/
│   │   │       │   ├── ProductoController.java       (11 endpoints)
│   │   │       │   ├── CategoriaController.java      (9 endpoints)
│   │   │       │   └── PedidoController.java         (10 endpoints)
│   │   │       │
│   │   │       ├── service/
│   │   │       │   ├── ProductoService.java          (CRUD + búsquedas)
│   │   │       │   ├── CategoriaService.java         (CRUD + búsquedas)
│   │   │       │   └── PedidoService.java            (CRUD + estados)
│   │   │       │
│   │   │       ├── repository/
│   │   │       │   ├── ProductoRepository.java       (JPA queries)
│   │   │       │   ├── CategoriaRepository.java      (JPA queries)
│   │   │       │   └── PedidoRepository.java         (JPA queries)
│   │   │       │
│   │   │       ├── entity/
│   │   │       │   ├── Producto.java                 (@Entity + @Validations)
│   │   │       │   ├── Categoria.java                (@Entity + @Validations)
│   │   │       │   └── Pedido.java                   (@Entity + @Validations)
│   │   │       │
│   │   │       ├── dto/
│   │   │       │   ├── ProductoDTO.java              (Input validation)
│   │   │       │   ├── CategoriaDTO.java             (Input validation)
│   │   │       │   ├── PedidoDTO.java                (Input validation)
│   │   │       │   └── ApiResponse.java              (Output consistency)
│   │   │       │
│   │   │       └── exception/
│   │   │           ├── ResourceNotFoundException.java
│   │   │           ├── BadRequestException.java
│   │   │           └── GlobalExceptionHandler.java   (@RestControllerAdvice)
│   │   │
│   │   └── resources/
│   │       └── application.properties                (DB + Server config)
│   │
│   └── test/
│       └── java/
│           └── com/example/electronica_api/
│               └── ElectronicaApiApplicationTests.java
│
├── pom.xml                                           (Maven dependencies)
├── README.md                                         (Overview)
├── GUIA_RAPIDA.md                                    (Quick start)
├── API_DOCUMENTATION.md                              (Endpoints docs)
├── RESUMEN_IMPLEMENTACION.md                         (Technical summary)
├── ARCHIVOS_CREADOS.md                               (This file)
├── EJEMPLOS_CURL.sh                                  (37 test examples)
└── mvnw / mvnw.cmd                                   (Maven wrapper)
```

---

## Mapa de Endpoints

```
┌─────────────────────────────────────────────────────────────────────┐
│                          API REST (v1)                              │
├─────────────────────────────────────────────────────────────────────┤
│                                                                     │
│  PRODUCTOS (/api/v1/productos)                 11 endpoints        │
│  ├─ GET    /                      → Todos                          │
│  ├─ GET    /activos               → Solo activos                   │
│  ├─ GET    /{id}                  → Por ID                         │
│  ├─ GET    /sku/{sku}             → Por SKU                        │
│  ├─ GET    /categoria/{cat}       → Por categoría                  │
│  ├─ GET    /buscar?nombre=x       → Búsqueda                       │
│  ├─ POST   /                      → Crear (201)                    │
│  ├─ PUT    /{id}                  → Actualizar (200)               │
│  ├─ PATCH  /{id}                  → Parcial (200)                  │
│  ├─ DELETE /{id}                  → Eliminar (204)                 │
│  └─ DELETE /{id}/desactivar       → Soft delete (200)              │
│                                                                     │
│  CATEGORÍAS (/api/v1/categorias)                 9 endpoints       │
│  ├─ GET    /                      → Todas                          │
│  ├─ GET    /activas               → Solo activas                   │
│  ├─ GET    /{id}                  → Por ID                         │
│  ├─ GET    /nombre/{nombre}       → Por nombre                     │
│  ├─ POST   /                      → Crear (201)                    │
│  ├─ PUT    /{id}                  → Actualizar (200)               │
│  ├─ PATCH  /{id}                  → Parcial (200)                  │
│  ├─ DELETE /{id}                  → Eliminar (204)                 │
│  └─ DELETE /{id}/desactivar       → Soft delete (200)              │
│                                                                     │
│  PEDIDOS (/api/v1/pedidos)                     10 endpoints        │
│  ├─ GET    /                      → Todos                          │
│  ├─ GET    /{id}                  → Por ID                         │
│  ├─ GET    /numero/{num}          → Por número                     │
│  ├─ GET    /cliente/{email}       → Por email cliente              │
│  ├─ GET    /estado/{estado}       → Por estado                     │
│  ├─ POST   /                      → Crear (201)                    │
│  ├─ PUT    /{id}                  → Actualizar (200)               │
│  ├─ PATCH  /{id}                  → Parcial (200)                  │
│  ├─ DELETE /{id}                  → Eliminar (204)                 │
│  └─ DELETE /{id}/cancelar         → Cancelar (200)                 │
│                                                                     │
└─────────────────────────────────────────────────────────────────────┘
```

---

## Estados en Pedidos

```
                    ┌──────────────┐
                    │   PENDIENTE   │ ◄─── Inicio (POST)
                    └───────┬──────┘
                            │
                            ▼
                    ┌──────────────┐
                    │ PROCESANDO    │
                    └───────┬──────┘
                            │
                            ▼
                    ┌──────────────┐
                    │   ENVIADO     │
                    └───────┬──────┘
                            │
                            ▼
                    ┌──────────────┐
                    │  ENTREGADO    │ ◄─── Final (No cancelable)
                    └──────────────┘

    En CUALQUIER estado: ► CANCELADO
```

---

## Flujo de Validación

```
┌─ REQUEST JSON ─┐
│   {            │
│   "nombre":    │ ◄─────────┐
│   "precio":    │           │
│   "stock":     │           │
│   }            │           │
└─────────────────┘           │
                              │
                    ┌─────────▼──────────┐
                    │ DTO VALIDATION     │
                    ├────────────────────┤
                    │ • @NotBlank        │
                    │ • @NotNull         │
                    │ • @Email           │
                    │ • @Min / @Max      │
                    │ • @Size            │
                    │ • Custom validations
                    └────────┬───────────┘
                             │
                    ┌────────▼──────────┐
                    │ SERVICE VALIDATION │
                    ├────────────────────┤
                    │ • Duplicados       │
                    │ • Lógica negocio   │
                    │ • Estado válido    │
                    │ • Relaciones       │
                    └────────┬───────────┘
                             │
                    ┌────────▼──────────┐
                    │ DATABASE           │
                    │ • Constrains       │
                    │ • Uniqueness       │
                    └─────────────────────┘
```

---

## Codes de Estado HTTP

```
200 OK
├─ GET   → Lectura exitosa
├─ PUT   → Actualización exitosa
└─ PATCH → Actualización parcial exitosa

201 CREATED
└─ POST  → Recurso creado exitosamente

204 NO CONTENT
└─ DELETE → Eliminación exitosa (sin contenido)

400 BAD REQUEST
├─ Validación fallida
├─ Datos inválidos
├─ Duplicado de SKU
├─ Email inválido
└─ Lógica de negocio violada

404 NOT FOUND
├─ Recurso no encontrado
└─ ID inválido

500 INTERNAL SERVER ERROR
└─ Error no esperado en servidor
```

---

## Estructura de Respuesta

### ✅ Exitosa (200/201)
```json
{
  "success": true,
  "mensaje": "Descripción de éxito",
  "datos": {
    "id": 1,
    "nombre": "...",
    ...
  },
  "timestamp": "2025-12-09T14:30:00"
}
```

### ❌ Error de Validación (400)
```json
{
  "success": false,
  "mensaje": "Error de validación",
  "datos": {
    "nombre": "El nombre es obligatorio",
    "precio": "Debe ser mayor a 0"
  },
  "timestamp": "2025-12-09T14:30:00"
}
```

### ❌ No Encontrado (404)
```json
{
  "success": false,
  "mensaje": "Producto no encontrado con ID: 999",
  "datos": null,
  "timestamp": "2025-12-09T14:30:00"
}
```

---

## Ciclo de Vida de una Solicitud

```
1. REQUEST
   POST /api/v1/productos
   {
     "nombre": "RTX 4090",
     "precio": 1999.99,
     ...
   }
                │
                ▼
2. ROUTING
   ProductoController.crear()
                │
                ▼
3. VALIDATION
   @Valid ProductoDTO
   ├─ @NotBlank nombre
   ├─ @DecimalMin precio
   └─ ... (otras validaciones)
                │
                ▼
4. SERVICE CALL
   productoService.crear(dto)
   ├─ Validar SKU duplicado
   ├─ Validar lógica negocio
   ├─ Convertir a Entity
   └─ Guardar en BD
                │
                ▼
5. DATABASE
   INSERT INTO productos (...)
   VALUES (...)
                │
                ▼
6. RESPONSE
   ApiResponse<ProductoDTO>
   ├─ success: true
   ├─ mensaje: "Creado exitosamente"
   ├─ datos: {...}
   └─ timestamp: "2025-12-09..."
                │
                ▼
7. HTTP RESPONSE
   Status: 201 CREATED
   Body: JSON (ApiResponse)
                │
                ▼
8. CLIENT
   Recibe y procesa respuesta
```

---

## Tecnologías por Capa

```
┌──────────────────────────────────────────────┐
│            PRESENTATION LAYER                │
│  • Spring Web (REST Controllers)             │
│  • Jackson (JSON serialization)              │
└──────────────────────────────────────────────┘

┌──────────────────────────────────────────────┐
│            BUSINESS LOGIC LAYER              │
│  • Spring Services (@Service)                │
│  • Jakarta Bean Validation                   │
│  • Spring Transactions (@Transactional)      │
└──────────────────────────────────────────────┘

┌──────────────────────────────────────────────┐
│            DATA ACCESS LAYER                 │
│  • Spring Data JPA (Repositories)            │
│  • Hibernate (ORM)                           │
│  • H2 / MySQL (Database)                     │
└──────────────────────────────────────────────┘

┌──────────────────────────────────────────────┐
│            INFRASTRUCTURE                    │
│  • Spring Boot (Auto-configuration)          │
│  • Lombok (Code generation)                  │
│  • Maven (Build tool)                        │
└──────────────────────────────────────────────┘
```

---

## Características de Seguridad

```
🔒 INPUT VALIDATION
   ├─ DTO validation (@Valid)
   ├─ Field constraints
   └─ Custom validations

🔒 EXCEPTION HANDLING
   ├─ Global @RestControllerAdvice
   ├─ Consistent error responses
   └─ No stack traces a cliente

🔒 TRANSACTION MANAGEMENT
   ├─ @Transactional services
   ├─ ACID compliance
   └─ Rollback on error

🔒 DATA INTEGRITY
   ├─ Unique constraints
   ├─ Foreign keys
   ├─ Not null constraints
   └─ Soft delete

🔒 STATE VALIDATION
   ├─ Valid transitions
   ├─ Enum constraints
   └─ Business logic rules
```

---

## Ejemplo de Flujo Completo

```
┌──────────────────────────────────────────────────────────────┐
│ USUARIO: Crear Producto → Crear Pedido → Actualizar Estado  │
└──────────────────────────────────────────────────────────────┘

1️⃣ CREAR CATEGORÍA
   POST /api/v1/categorias
   {
     "nombre": "Tarjetas Gráficas",
     "descripcion": "GPUs para gaming"
   }
   ✓ 201 CREATED
     {
       "id": 1,
       "nombre": "Tarjetas Gráficas",
       ...
     }

2️⃣ CREAR PRODUCTO
   POST /api/v1/productos
   {
     "nombre": "RTX 4090",
     "precio": 1999.99,
     "stock": 5,
     "categoria": "Tarjetas Gráficas",
     "sku": "RTX4090-001"
   }
   ✓ 201 CREATED
     {
       "id": 1,
       "nombre": "RTX 4090",
       ...
     }

3️⃣ CREAR PEDIDO
   POST /api/v1/pedidos
   {
     "emailCliente": "cliente@example.com",
     "montoTotal": 1999.99
   }
   ✓ 201 CREATED
     {
       "id": 1,
       "numeroPedido": "PED-ABC12345",
       "estado": "PENDIENTE",
       ...
     }

4️⃣ ACTUALIZAR ESTADO
   PATCH /api/v1/pedidos/1
   {
     "estado": "PROCESANDO"
   }
   ✓ 200 OK
     {
       "estado": "PROCESANDO",
       ...
     }

5️⃣ OBTENER PEDIDOS DEL CLIENTE
   GET /api/v1/pedidos/cliente/cliente@example.com
   ✓ 200 OK
     [
       {
         "id": 1,
         "numeroPedido": "PED-ABC12345",
         "estado": "PROCESANDO",
         ...
       }
     ]
```

---

**Versión**: 1.0.0  
**Última actualización**: 9 de Diciembre de 2025  
**Arquitectura**: REST API con Spring Boot 3.4.12
