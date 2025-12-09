# 📡 Ejemplos de Uso - cURL y Postman

## 🚀 Iniciar el Servidor

```bash
cd c:\Users\tamar\Desktop\electronica-api\electronica-api
mvn spring-boot:run
```

El servidor estará disponible en: **http://localhost:8080**

---

## 🔑 Autenticación JWT

### **1. Registrar Usuario**

```bash
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "usuario",
    "email": "usuario@example.com",
    "password": "Contra123!@"
  }'
```

**Response**:
```json
{
    "success": true,
    "message": "Usuario registrado exitosamente",
    "data": {
        "token": "eyJhbGciOiJIUzUxMiJ9...",
        "usuario": {
            "id": 1,
            "username": "usuario",
            "email": "usuario@example.com",
            "rol": "USER",
            "activo": true
        }
    },
    "timestamp": "2025-12-09T19:53:33"
}
```

---

### **2. Iniciar Sesión**

```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "usuario",
    "password": "Contra123!@"
  }'
```

**Guardar el token** para las siguientes solicitudes:
```bash
TOKEN="eyJhbGciOiJIUzUxMiJ9..."
```

---

## 📦 PRODUCTOS

### **1. Crear Producto**

```bash
curl -X POST http://localhost:8080/api/v1/productos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "nombre": "Laptop HP Pavilion",
    "descripcion": "Intel Core i7, 16GB RAM, 512GB SSD",
    "precio": 899.99,
    "stock": 10,
    "categoria": "Computadoras",
    "sku": "HP-PAV-001"
  }'
```

**Response** (201 Created):
```json
{
    "success": true,
    "message": "Producto creado exitosamente",
    "data": {
        "id": 1,
        "nombre": "Laptop HP Pavilion",
        "descripcion": "Intel Core i7, 16GB RAM, 512GB SSD",
        "precio": 899.99,
        "stock": 10,
        "categoria": "Computadoras",
        "sku": "HP-PAV-001",
        "activo": true,
        "rating": 0.0
    },
    "timestamp": "2025-12-09T19:53:33"
}
```

---

### **2. Obtener Todos los Productos**

```bash
curl -X GET http://localhost:8080/api/v1/productos \
  -H "Authorization: Bearer $TOKEN"
```

---

### **3. Obtener Producto por ID**

```bash
curl -X GET http://localhost:8080/api/v1/productos/1 \
  -H "Authorization: Bearer $TOKEN"
```

---

### **4. Obtener Productos por Categoría**

```bash
curl -X GET http://localhost:8080/api/v1/productos/categoria/Computadoras \
  -H "Authorization: Bearer $TOKEN"
```

---

### **5. Buscar Productos por Nombre**

```bash
curl -X GET "http://localhost:8080/api/v1/productos/buscar?nombre=Laptop" \
  -H "Authorization: Bearer $TOKEN"
```

---

### **6. Obtener Producto por SKU**

```bash
curl -X GET http://localhost:8080/api/v1/productos/sku/HP-PAV-001 \
  -H "Authorization: Bearer $TOKEN"
```

---

### **7. Obtener Solo Productos Activos**

```bash
curl -X GET http://localhost:8080/api/v1/productos/activos \
  -H "Authorization: Bearer $TOKEN"
```

---

### **8. Actualizar Producto (PUT - Completo)**

```bash
curl -X PUT http://localhost:8080/api/v1/productos/1 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "nombre": "Laptop HP Pavilion Plus",
    "descripcion": "Intel Core i9, 32GB RAM, 1TB SSD",
    "precio": 1199.99,
    "stock": 8,
    "categoria": "Computadoras",
    "rating": 4.5,
    "activo": true
  }'
```

---

### **9. Actualizar Producto (PATCH - Parcial)**

```bash
curl -X PATCH http://localhost:8080/api/v1/productos/1 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "precio": 1099.99,
    "stock": 5,
    "rating": 4.8
  }'
```

---

### **10. Desactivar Producto**

```bash
curl -X PUT http://localhost:8080/api/v1/productos/1/desactivar \
  -H "Authorization: Bearer $TOKEN"
```

---

### **11. Activar Producto**

```bash
curl -X PUT http://localhost:8080/api/v1/productos/1/activar \
  -H "Authorization: Bearer $TOKEN"
```

---

### **12. Eliminar Producto**

```bash
curl -X DELETE http://localhost:8080/api/v1/productos/1 \
  -H "Authorization: Bearer $TOKEN"
```

**Response** (204 No Content)

---

## 🏷️ CATEGORÍAS

### **1. Crear Categoría**

```bash
curl -X POST http://localhost:8080/api/v1/categorias \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "nombre": "Accesorios",
    "descripcion": "Accesorios electrónicos variados"
  }'
```

---

### **2. Obtener Todas las Categorías**

```bash
curl -X GET http://localhost:8080/api/v1/categorias \
  -H "Authorization: Bearer $TOKEN"
```

---

### **3. Obtener Categoría por ID**

```bash
curl -X GET http://localhost:8080/api/v1/categorias/1 \
  -H "Authorization: Bearer $TOKEN"
```

---

### **4. Obtener Categoría por Nombre**

```bash
curl -X GET http://localhost:8080/api/v1/categorias/nombre/Accesorios \
  -H "Authorization: Bearer $TOKEN"
```

---

### **5. Obtener Solo Categorías Activas**

```bash
curl -X GET http://localhost:8080/api/v1/categorias/activas \
  -H "Authorization: Bearer $TOKEN"
```

---

### **6. Actualizar Categoría**

```bash
curl -X PUT http://localhost:8080/api/v1/categorias/1 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "nombre": "Accesorios Premium",
    "descripcion": "Accesorios electrónicos de premium",
    "activo": true
  }'
```

---

### **7. Actualizar Categoría (Parcial)**

```bash
curl -X PATCH http://localhost:8080/api/v1/categorias/1 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "nombre": "Accesorios Gamer"
  }'
```

---

### **8. Desactivar Categoría**

```bash
curl -X PUT http://localhost:8080/api/v1/categorias/1/desactivar \
  -H "Authorization: Bearer $TOKEN"
```

---

### **9. Activar Categoría**

```bash
curl -X PUT http://localhost:8080/api/v1/categorias/1/activar \
  -H "Authorization: Bearer $TOKEN"
```

---

### **10. Eliminar Categoría**

```bash
curl -X DELETE http://localhost:8080/api/v1/categorias/1 \
  -H "Authorization: Bearer $TOKEN"
```

---

## 📦 PEDIDOS

### **1. Crear Pedido**

```bash
curl -X POST http://localhost:8080/api/v1/pedidos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "emailCliente": "cliente@example.com",
    "montoTotal": 1299.99,
    "notas": "Entrega urgente"
  }'
```

**Response** (201 Created):
```json
{
    "success": true,
    "message": "Pedido creado exitosamente",
    "data": {
        "id": 1,
        "numeroPedido": "PED-1702194813000",
        "emailCliente": "cliente@example.com",
        "montoTotal": 1299.99,
        "estado": "PENDIENTE",
        "notas": "Entrega urgente",
        "fechaCreacion": "2025-12-09T19:53:33",
        "fechaActualizacion": "2025-12-09T19:53:33"
    },
    "timestamp": "2025-12-09T19:53:33"
}
```

---

### **2. Obtener Todos los Pedidos**

```bash
curl -X GET http://localhost:8080/api/v1/pedidos \
  -H "Authorization: Bearer $TOKEN"
```

---

### **3. Obtener Pedido por ID**

```bash
curl -X GET http://localhost:8080/api/v1/pedidos/1 \
  -H "Authorization: Bearer $TOKEN"
```

---

### **4. Obtener Pedido por Número**

```bash
curl -X GET http://localhost:8080/api/v1/pedidos/numero/PED-1702194813000 \
  -H "Authorization: Bearer $TOKEN"
```

---

### **5. Obtener Pedidos por Cliente (Email)**

```bash
curl -X GET http://localhost:8080/api/v1/pedidos/cliente/cliente@example.com \
  -H "Authorization: Bearer $TOKEN"
```

---

### **6. Actualizar Pedido**

```bash
curl -X PUT http://localhost:8080/api/v1/pedidos/1 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "estado": "PROCESANDO",
    "notas": "En proceso, se enviará mañana"
  }'
```

---

### **7. Eliminar Pedido**

```bash
curl -X DELETE http://localhost:8080/api/v1/pedidos/1 \
  -H "Authorization: Bearer $TOKEN"
```

---

## 👤 USUARIOS

### **1. Health Check**

```bash
curl -X GET http://localhost:8080/api/v1/usuarios/health
```

**Response**:
```json
{
    "success": true,
    "message": "Health check exitoso",
    "data": "Sistema de gestión de usuarios operativo",
    "timestamp": "2025-12-09T19:53:33"
}
```

---

### **2. Obtener Perfil del Usuario Autenticado**

```bash
curl -X GET http://localhost:8080/api/v1/usuarios/perfil \
  -H "Authorization: Bearer $TOKEN"
```

---

## 🔐 H2 Console

Accede a la consola H2 para inspeccionar la base de datos:

```
URL: http://localhost:8080/h2-console
Usuario: sa
Contraseña: (vacío)
JDBC URL: jdbc:h2:mem:testdb
```

**Consultas útiles**:
```sql
-- Ver todos los productos
SELECT * FROM productos;

-- Ver todas las categorías
SELECT * FROM categorias;

-- Ver todos los pedidos
SELECT * FROM pedidos;

-- Ver todos los usuarios
SELECT * FROM usuarios;

-- Ver estadísticas
SELECT 
    (SELECT COUNT(*) FROM productos) as total_productos,
    (SELECT COUNT(*) FROM categorias) as total_categorias,
    (SELECT COUNT(*) FROM pedidos) as total_pedidos,
    (SELECT COUNT(*) FROM usuarios) as total_usuarios;
```

---

## 📋 Postman Collection

### **Importar en Postman**

1. Crear nueva Collection: "Electronica API"
2. Crear variable global:
   - **Token**: (pegar JWT después de login)
   - **BASE_URL**: http://localhost:8080/api/v1

3. Para cada request:
   - **Auth**: Bearer {{Token}}
   - **Headers**: Content-Type: application/json

---

## ❌ Ejemplos de Errores

### **Error 400 - Validación Fallida**

```bash
curl -X POST http://localhost:8080/api/v1/productos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "ab",  # Muy corto (min=3)
    "precio": -100,  # Negativo
    "stock": "abc"   # No es número
  }'
```

**Response** (400 Bad Request):
```json
{
    "success": false,
    "message": "Error de validación",
    "timestamp": "2025-12-09T19:53:33",
    "errors": {
        "nombre": "El nombre debe tener entre 3 y 100 caracteres",
        "precio": "El precio debe ser mayor a 0",
        "stock": "Debe ser un número"
    }
}
```

---

### **Error 401 - No Autenticado**

```bash
curl -X POST http://localhost:8080/api/v1/productos \
  -H "Content-Type: application/json" \
  -d '{"nombre": "Test"}'
```

**Response** (401 Unauthorized):
```json
{
    "error": "Unauthorized",
    "message": "Full authentication is required"
}
```

---

### **Error 404 - Recurso No Encontrado**

```bash
curl -X GET http://localhost:8080/api/v1/productos/99999
```

**Response** (404 Not Found):
```json
{
    "success": false,
    "message": "Producto no encontrado con ID: 99999",
    "timestamp": "2025-12-09T19:53:33"
}
```

---

## 🔄 Flujo Completo de Ejemplo

### **Crear un Producto y un Pedido**

```bash
# 1. Registrarse
TOKEN=$(curl -s -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "vendedor",
    "email": "vendedor@example.com",
    "password": "Vendedor123!"
  }' | jq -r '.data.token')

echo "Token: $TOKEN"

# 2. Crear categoría
CATEGORIA=$(curl -s -X POST http://localhost:8080/api/v1/categorias \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "nombre": "Laptop",
    "descripcion": "Computadoras portátiles"
  }' | jq -r '.data.id')

echo "Categoría creada: $CATEGORIA"

# 3. Crear producto
PRODUCTO=$(curl -s -X POST http://localhost:8080/api/v1/productos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "nombre": "Dell XPS 13",
    "descripcion": "Laptop ultraportátil",
    "precio": 1299.99,
    "stock": 5,
    "categoria": "Laptop",
    "sku": "DELL-XPS-13"
  }' | jq -r '.data.id')

echo "Producto creado: $PRODUCTO"

# 4. Crear pedido
PEDIDO=$(curl -s -X POST http://localhost:8080/api/v1/pedidos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "emailCliente": "cliente@example.com",
    "montoTotal": 1299.99,
    "notas": "Cliente VIP"
  }' | jq -r '.data.id')

echo "Pedido creado: $PEDIDO"

# 5. Actualizar estado del pedido
curl -s -X PUT "http://localhost:8080/api/v1/pedidos/$PEDIDO" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "estado": "ENVIADO",
    "notas": "Enviado por DHL"
  }' | jq '.data'
```

---

## 📊 Script de Testing (PowerShell)

Ver `test-jwt.ps1` para script automatizado con 10 casos de prueba.

---

**Última actualización**: 09/12/2025  
**Versión**: 1.0
