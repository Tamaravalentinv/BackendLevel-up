# GUÍA RÁPIDA DE USO - API REST TIENDA LEVEL-UP GAMER

## 🚀 Inicio Rápido

### 1. Compilar el Proyecto
```bash
cd c:\Users\tamar\Desktop\electronica-api\electronica-api
mvn clean install
```

### 2. Ejecutar la Aplicación
```bash
mvn spring-boot:run
```

O ejecutar el JAR generado:
```bash
java -jar target/electronica-api-0.0.1-SNAPSHOT.jar
```

### 3. Verificar que está funcionando
Abre en tu navegador:
```
http://localhost:8080/api/v1/productos
```

Deberías ver una respuesta JSON.

---

## 📡 Testing de Endpoints

### Usando Postman (Recomendado)

1. **Descarga Postman** desde https://www.postman.com/downloads/
2. **Crea una colección** llamada "Tienda Level-Up"
3. **Agrega requests** para cada endpoint

### Usando Curl (Por Consola)

#### GET - Obtener Todos los Productos
```powershell
curl http://localhost:8080/api/v1/productos
```

#### POST - Crear Producto
```powershell
$body = @{
    nombre = "RTX 4090"
    descripcion = "Tarjeta gráfica NVIDIA"
    precio = 1999.99
    stock = 5
    categoria = "Tarjetas Gráficas"
    sku = "RTX4090-001"
} | ConvertTo-Json

Invoke-WebRequest -Uri http://localhost:8080/api/v1/productos `
    -Method POST `
    -Body $body `
    -ContentType "application/json"
```

#### PUT - Actualizar Producto Completo
```powershell
$body = @{
    nombre = "RTX 4090 Ti"
    descripcion = "Tarjeta gráfica mejorada"
    precio = 2499.99
    stock = 3
    categoria = "Tarjetas Gráficas"
    sku = "RTX4090TI-001"
    activo = $true
    rating = 4.9
} | ConvertTo-Json

Invoke-WebRequest -Uri http://localhost:8080/api/v1/productos/1 `
    -Method PUT `
    -Body $body `
    -ContentType "application/json"
```

#### PATCH - Actualizar Solo el Precio
```powershell
$body = @{
    precio = 1899.99
} | ConvertTo-Json

Invoke-WebRequest -Uri http://localhost:8080/api/v1/productos/1 `
    -Method PATCH `
    -Body $body `
    -ContentType "application/json"
```

#### DELETE - Eliminar Producto
```powershell
Invoke-WebRequest -Uri http://localhost:8080/api/v1/productos/1 -Method DELETE
```

---

## 🗄️ Estructura de BD

Las siguientes tablas se crean automáticamente:

```sql
-- Productos
CREATE TABLE productos (
    id BIGINT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(500),
    precio DOUBLE NOT NULL,
    stock INTEGER NOT NULL,
    categoria VARCHAR(100) NOT NULL,
    sku VARCHAR(100) UNIQUE NOT NULL,
    activo BOOLEAN DEFAULT true,
    rating DOUBLE DEFAULT 0.0
);

-- Categorías
CREATE TABLE categorias (
    id BIGINT PRIMARY KEY,
    nombre VARCHAR(50) UNIQUE NOT NULL,
    descripcion VARCHAR(300),
    activo BOOLEAN DEFAULT true
);

-- Pedidos
CREATE TABLE pedidos (
    id BIGINT PRIMARY KEY,
    numero_pedido VARCHAR(20) UNIQUE NOT NULL,
    email_cliente VARCHAR(255) NOT NULL,
    monto_total DOUBLE NOT NULL,
    estado VARCHAR(50) DEFAULT 'PENDIENTE',
    fecha_creacion TIMESTAMP,
    fecha_actualizacion TIMESTAMP,
    notas VARCHAR(300)
);
```

---

## 🔍 Inspeccionar la Base de Datos

### Consola H2
1. Abre en navegador: `http://localhost:8080/h2-console`
2. Deja los valores por defecto
3. Haz clic en "Connect"
4. Ejecuta queries SQL

Ejemplo:
```sql
SELECT * FROM productos;
SELECT * FROM categorias;
SELECT * FROM pedidos;
```

---

## 📝 Ejemplos de Flujo Completo

### Paso 1: Crear Categoría
```bash
POST /api/v1/categorias
{
  "nombre": "Tarjetas Gráficas",
  "descripcion": "GPUs para gaming"
}
```

**Respuesta (201 Created)**:
```json
{
  "success": true,
  "mensaje": "Categoría creada exitosamente",
  "datos": {
    "id": 1,
    "nombre": "Tarjetas Gráficas",
    "descripcion": "GPUs para gaming",
    "activo": true
  },
  "timestamp": "2025-12-09T14:30:00"
}
```

### Paso 2: Crear Producto
```bash
POST /api/v1/productos
{
  "nombre": "RTX 4090",
  "descripcion": "Tarjeta gráfica de última generación",
  "precio": 1999.99,
  "stock": 5,
  "categoria": "Tarjetas Gráficas",
  "sku": "RTX4090-001"
}
```

**Respuesta (201 Created)**:
```json
{
  "success": true,
  "mensaje": "Producto creado exitosamente",
  "datos": {
    "id": 1,
    "nombre": "RTX 4090",
    "descripcion": "Tarjeta gráfica de última generación",
    "precio": 1999.99,
    "stock": 5,
    "categoria": "Tarjetas Gráficas",
    "sku": "RTX4090-001",
    "activo": true,
    "rating": 0.0
  },
  "timestamp": "2025-12-09T14:30:00"
}
```

### Paso 3: Crear Pedido
```bash
POST /api/v1/pedidos
{
  "emailCliente": "cliente@example.com",
  "montoTotal": 1999.99,
  "notas": "Entrega prioritaria"
}
```

**Respuesta (201 Created)**:
```json
{
  "success": true,
  "mensaje": "Pedido creado exitosamente",
  "datos": {
    "id": 1,
    "numeroPedido": "PED-ABC12345",
    "emailCliente": "cliente@example.com",
    "montoTotal": 1999.99,
    "estado": "PENDIENTE",
    "notas": "Entrega prioritaria"
  },
  "timestamp": "2025-12-09T14:30:00"
}
```

### Paso 4: Actualizar Estado del Pedido
```bash
PATCH /api/v1/pedidos/1
{
  "estado": "PROCESANDO"
}
```

### Paso 5: Buscar Productos
```bash
GET /api/v1/productos/buscar?nombre=RTX
```

---

## ⚠️ Errores Comunes y Soluciones

### Error 400 - Campo requerido faltando
```json
{
  "success": false,
  "mensaje": "Error de validación",
  "datos": {
    "nombre": "El nombre del producto es obligatorio"
  }
}
```
**Solución**: Incluye todos los campos requeridos

### Error 400 - Precio negativo
```json
{
  "success": false,
  "mensaje": "Error de validación",
  "datos": {
    "precio": "El precio debe ser mayor a 0"
  }
}
```
**Solución**: El precio debe ser > 0

### Error 400 - SKU duplicado
```json
{
  "success": false,
  "mensaje": "Ya existe un producto con el SKU: RTX4090-001"
}
```
**Solución**: Usa un SKU único, o primero elimina el producto anterior

### Error 404 - Producto no encontrado
```json
{
  "success": false,
  "mensaje": "Producto no encontrado con ID: 999"
}
```
**Solución**: Verifica que el ID existe. Usa GET /api/v1/productos para listar

### Error 400 - Email inválido
```json
{
  "success": false,
  "mensaje": "Error de validación",
  "datos": {
    "emailCliente": "El email debe ser válido"
  }
}
```
**Solución**: Usa un email en formato válido: usuario@dominio.com

---

## 🛠️ Herramientas Recomendadas

### Para Testing
- **Postman** - GUI visual para testing REST
- **curl** - Comando de consola (incluido en Windows 10+)
- **Insomnia** - Alternativa a Postman

### Para Desarrollo
- **VS Code** - Editor ligero
- **IntelliJ IDEA Community** - IDE Java completa
- **Spring Tools Suite** - IDE especializado en Spring

### Para Base de Datos
- **DBeaver** - Cliente SQL universal
- **MySQL Workbench** - Para MySQL en producción
- **H2 Console** - Consola web integrada (dev)

---

## 📚 Documentación Adicional

Consulta estos archivos en la raíz del proyecto:

1. **API_DOCUMENTATION.md** - Documentación completa de endpoints
2. **RESUMEN_IMPLEMENTACION.md** - Resumen técnico de la implementación
3. **EJEMPLOS_CURL.sh** - 37 ejemplos de testing con Curl

---

## 🚦 Flujo de Estados en Pedidos

```
PENDIENTE
    ↓
PROCESANDO
    ↓
ENVIADO
    ↓
ENTREGADO

O en cualquier momento:
CUALQUIER_ESTADO → CANCELADO
```

**Nota**: No se puede cancelar un pedido ya ENTREGADO

---

## 📊 Logs en Tiempo Real

Verás logs como estos en la consola:

```
19:28:18.123 [main] INFO  com.example.electronica_api.ElectronicaApiApplication - Starting application
19:28:20.456 [main] DEBUG com.example.electronica_api.controller.ProductoController - GET /api/v1/productos
19:28:20.789 [main] INFO  o.s.web.servlet.DispatcherServlet - FrameworkServlet initialized
```

---

## 🔐 Próximos Pasos (Opcional)

Para mejorar aún más tu API:

1. **Autenticación JWT** - Agregar seguridad con tokens
2. **Paginación** - Limitar resultados en listas
3. **Caché** - Mejorar rendimiento con Redis
4. **Tests Unitarios** - Agregar cobertura de pruebas
5. **Documentación Swagger** - Interfaz interactiva de API
6. **Logging Avanzado** - Usar Log4j o SLF4J
7. **Docker** - Containerizar la aplicación
8. **CI/CD** - GitHub Actions o Jenkins

---

## 📞 Soporte

Si tienes problemas:

1. **Verifica que el puerto 8080 está libre**
   ```powershell
   netstat -ano | findstr :8080
   ```

2. **Comprueba que Java está instalado**
   ```bash
   java -version
   ```

3. **Verifica que Maven está instalado**
   ```bash
   mvn -version
   ```

4. **Limpia y recompila**
   ```bash
   mvn clean install
   ```

---

**¡Tu API está lista para usar!** 🎉

Para cualquier duda, revisa la documentación en **API_DOCUMENTATION.md**
