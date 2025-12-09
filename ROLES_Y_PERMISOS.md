# 🔐 Sistema de Roles y Permisos - Electronica API

## 📋 Roles Definidos

### 👨‍💼 **ADMIN** (Administrador)
- Gestión completa de productos
- Gestión completa de categorías
- Supervisión de pedidos
- Gestión de usuarios

### 🛍️ **VENDEDOR** (Usuario/Vendedor)
- Lectura de productos
- Lectura de categorías
- Crear pedidos (vender productos)
- Lectura de sus propios pedidos

---

## 🔑 Permisos por Endpoint

### **PRODUCTOS** (`/api/v1/productos/*`)

| Método | Endpoint | ADMIN | VENDEDOR | Descripción |
|--------|----------|-------|----------|-------------|
| GET | `/productos` | ✅ | ✅ | Listar todos |
| GET | `/productos/:id` | ✅ | ✅ | Obtener por ID |
| GET | `/productos/activos` | ✅ | ✅ | Ver activos |
| GET | `/productos/sku/:sku` | ✅ | ✅ | Buscar por SKU |
| GET | `/productos/categoria/:cat` | ✅ | ✅ | Por categoría |
| GET | `/productos/buscar?nombre=` | ✅ | ✅ | Búsqueda |
| **POST** | `/productos` | ✅ | ❌ | **Crear** |
| **PUT** | `/productos/:id` | ✅ | ❌ | **Actualizar** |
| **PATCH** | `/productos/:id` | ✅ | ❌ | **Actualizar parcial** |
| **DELETE** | `/productos/:id` | ✅ | ❌ | **Eliminar** |

---

### **CATEGORÍAS** (`/api/v1/categorias/*`)

| Método | Endpoint | ADMIN | VENDEDOR | Descripción |
|--------|----------|-------|----------|-------------|
| GET | `/categorias` | ✅ | ✅ | Listar todos |
| GET | `/categorias/:id` | ✅ | ✅ | Obtener por ID |
| GET | `/categorias/activas` | ✅ | ✅ | Ver activas |
| GET | `/categorias/nombre/:nom` | ✅ | ✅ | Buscar por nombre |
| **POST** | `/categorias` | ✅ | ❌ | **Crear** |
| **PUT** | `/categorias/:id` | ✅ | ❌ | **Actualizar** |
| **PATCH** | `/categorias/:id` | ✅ | ❌ | **Actualizar parcial** |
| **DELETE** | `/categorias/:id` | ✅ | ❌ | **Eliminar** |

---

### **PEDIDOS** (`/api/v1/pedidos/*`)

| Método | Endpoint | ADMIN | VENDEDOR | Descripción |
|--------|----------|-------|----------|-------------|
| GET | `/pedidos` | ✅ | ✅ | Listar todos |
| GET | `/pedidos/:id` | ✅ | ✅ | Obtener por ID |
| GET | `/pedidos/numero/:num` | ✅ | ✅ | Por número |
| GET | `/pedidos/cliente/:email` | ✅ | ✅ | Por cliente |
| **POST** | `/pedidos` | ✅ | ✅ | **Crear (VENDER)** |
| **PUT** | `/pedidos/:id` | ✅ | ❌ | **Actualizar** |
| **PATCH** | `/pedidos/:id` | ✅ | ❌ | **Actualizar estado** |
| **DELETE** | `/pedidos/:id` | ✅ | ❌ | **Eliminar** |

---

### **AUTENTICACIÓN** (`/api/v1/auth/*`)

| Método | Endpoint | Requerimiento |
|--------|----------|---|
| POST | `/auth/register` | ✅ Público |
| POST | `/auth/login` | ✅ Público |
| GET | `/auth/me` | ✅ Autenticado |
| POST | `/auth/logout` | ✅ Autenticado |

---

### **USUARIOS** (`/api/v1/usuarios/*`)

| Método | Endpoint | ADMIN | VENDEDOR |
|--------|----------|-------|----------|
| GET | `/usuarios/health` | ✅ | ✅ |
| GET | `/usuarios/perfil` | ✅ | ✅ |

---

## 🚀 Ejemplos de Uso

### **1. Registrarse como VENDEDOR** (Rol por defecto)
```bash
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "vendedor1",
    "email": "vendedor1@example.com",
    "password": "Pass@12345"
  }'
```

**Respuesta:**
```json
{
  "success": true,
  "message": "Usuario registrado exitosamente",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "username": "vendedor1",
    "email": "vendedor1@example.com",
    "rol": "VENDEDOR",
    "expiresIn": 86400
  }
}
```

---

### **2. VENDEDOR Lee Productos** ✅
```bash
TOKEN="eyJhbGciOiJIUzUxMiJ9..."

curl -X GET http://localhost:8080/api/v1/productos \
  -H "Authorization: Bearer $TOKEN"
```

**Resultado:** ✅ **Permitido** - Puede leer

---

### **3. VENDEDOR Intenta Crear Producto** ❌
```bash
curl -X POST http://localhost:8080/api/v1/productos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "nombre": "Producto",
    "precio": 100,
    "stock": 5,
    "categoria": "Electrónica",
    "sku": "SKU-001"
  }'
```

**Respuesta:**
```json
{
  "success": false,
  "message": "Acceso denegado. Permisos insuficientes",
  "statusCode": 403
}
```

**Resultado:** ❌ **Denegado** - Solo ADMIN

---

### **4. VENDEDOR Crea Pedido (VENDE)** ✅
```bash
curl -X POST http://localhost:8080/api/v1/pedidos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "emailCliente": "cliente@example.com",
    "montoTotal": 999.99,
    "notas": "Venta exitosa"
  }'
```

**Resultado:** ✅ **Permitido** - VENDEDOR puede vender

---

### **5. ADMIN Crea Producto** ✅
```bash
ADMIN_TOKEN="eyJhbGciOiJIUzUxMiJ9..."

curl -X POST http://localhost:8080/api/v1/productos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -d '{
    "nombre": "Laptop Dell",
    "descripcion": "Laptop de 15 pulgadas",
    "precio": 1299.99,
    "stock": 10,
    "categoria": "Computadoras",
    "sku": "DELL-XPS-15"
  }'
```

**Resultado:** ✅ **Permitido** - Solo ADMIN

---

### **6. ADMIN Actualiza Producto** ✅
```bash
curl -X PUT http://localhost:8080/api/v1/productos/1 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -d '{
    "nombre": "Laptop Dell XPS",
    "precio": 1399.99,
    "stock": 8
  }'
```

**Resultado:** ✅ **Permitido** - Solo ADMIN

---

### **7. ADMIN Elimina Producto** ✅
```bash
curl -X DELETE http://localhost:8080/api/v1/productos/1 \
  -H "Authorization: Bearer $ADMIN_TOKEN"
```

**Resultado:** ✅ **Permitido** - Solo ADMIN

---

## 🔒 Seguridad JWT

### **Estructura del Token**
```
Header: eyJhbGciOiJIUzUxMiJ9
Payload: eyJzdWIiOiJ1c2VyIiwicm9sZXMiOlsiUk9MRV9WRU5ERURPUiJdLCJpYXQiOjE3MDIxOTUwMDB9
Signature: xyz...
```

### **Rol en el Token**
```json
{
  "sub": "vendedor1",
  "roles": ["ROLE_VENDEDOR"],
  "iat": 1702195000,
  "exp": 1702281400
}
```

---

## 📊 Matriz de Permisos

```
                    ADMIN   VENDEDOR
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Leer Productos       ✅      ✅
Crear Productos      ✅      ❌
Editar Productos     ✅      ❌
Eliminar Productos   ✅      ❌
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Leer Categorías      ✅      ✅
Crear Categorías     ✅      ❌
Editar Categorías    ✅      ❌
Eliminar Categorías  ✅      ❌
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Leer Pedidos         ✅      ✅
Crear Pedidos        ✅      ✅  ← VENDER
Editar Pedidos       ✅      ❌
Eliminar Pedidos     ✅      ❌
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
```

---

## 🛠️ Crear ADMIN Manualmente (Base de Datos)

Si necesitas crear un usuario ADMIN manualmente:

```sql
-- En H2 Console o MySQL
INSERT INTO usuarios (username, email, password, rol, activo) 
VALUES ('admin', 'admin@example.com', '$2a$10$bcryptPassword', 'ADMIN', true);
```

---

## 🔄 Flujo de Negocio

### **Paso 1: ADMIN Gestiona Inventario**
1. ADMIN crea categorías
2. ADMIN agrega productos a las categorías
3. ADMIN actualiza precios/stocks según sea necesario

### **Paso 2: VENDEDOR Vende**
1. VENDEDOR consulta productos disponibles (GET)
2. VENDEDOR crea un pedido (POST)
3. Sistema genera número de pedido automático
4. Pedido queda en estado PENDIENTE

### **Paso 3: ADMIN Gestiona Pedidos**
1. ADMIN revisa pedidos
2. ADMIN actualiza estado (PROCESANDO → ENVIADO → ENTREGADO)
3. ADMIN puede cancelar si es necesario

---

## ⚙️ Configuración en SecurityConfig

Los permisos están definidos en `SecurityConfig.java`:

```java
// PRODUCTOS
.requestMatchers(HttpMethod.GET, "/api/v1/productos/**").authenticated()
.requestMatchers(HttpMethod.POST, "/api/v1/productos").hasRole("ADMIN")

// PEDIDOS
.requestMatchers(HttpMethod.POST, "/api/v1/pedidos").hasRole("VENDEDOR")
.requestMatchers(HttpMethod.PUT, "/api/v1/pedidos/**").hasRole("ADMIN")
```

---

## 🚨 Errores Comunes

### **Error 403 - Acceso Denegado**
```json
{
  "success": false,
  "message": "Acceso denegado. Permisos insuficientes",
  "statusCode": 403
}
```
**Causa:** Intenta acceder a un recurso sin los permisos necesarios

### **Error 401 - No Autorizado**
```json
{
  "success": false,
  "message": "No autorizado. Token inválido o expirado",
  "statusCode": 401
}
```
**Causa:** Token inválido, expirado o no proporcionado

---

## 📝 Resumen

| Rol | Lecturas | Creación | Edición | Eliminación |
|-----|----------|----------|---------|------------|
| ADMIN | ✅ Todos | ✅ Todos | ✅ Todos | ✅ Todos |
| VENDEDOR | ✅ Productos, Categorías, Pedidos | ✅ Solo Pedidos | ❌ | ❌ |

---

**Última actualización**: 09/12/2025  
**Versión**: 1.0  
**Estado**: ✅ Producción
