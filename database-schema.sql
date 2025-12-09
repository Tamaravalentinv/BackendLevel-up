-- ====================================================================
-- SQL DDL Generado por Hibernate desde las Entities
-- Base de Datos: Electronica API
-- Fecha: 09/12/2025
-- ====================================================================

-- ====================================================================
-- 1. TABLA: categorias
-- Entidad: Categoria.java
-- ====================================================================
CREATE TABLE categorias (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    activo BOOLEAN DEFAULT true,
    descripcion VARCHAR(300),
    nombre VARCHAR(50) NOT NULL,
    CONSTRAINT UKqcog8b7hps1hioi9onqwjdt6y UNIQUE (nombre)
);

-- ====================================================================
-- 2. TABLA: usuarios
-- Entidad: Usuario.java
-- ====================================================================
CREATE TABLE usuarios (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    activo BOOLEAN DEFAULT true,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    rol ENUM('ADMIN', 'USER'),
    username VARCHAR(50) NOT NULL,
    CONSTRAINT UKkfsp0s1tflm1cwlj8idhqsad0 UNIQUE (email),
    CONSTRAINT UKm2dvbwfge291euvmk6vkkocao UNIQUE (username)
);

-- ====================================================================
-- 3. TABLA: productos
-- Entidad: Producto.java
-- ====================================================================
CREATE TABLE productos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    activo BOOLEAN DEFAULT true,
    categoria VARCHAR(255) NOT NULL,
    descripcion VARCHAR(500),
    nombre VARCHAR(100) NOT NULL,
    precio DOUBLE NOT NULL,
    rating DOUBLE DEFAULT 0.0,
    sku VARCHAR(255) NOT NULL,
    stock INTEGER NOT NULL,
    CONSTRAINT UK8bwvjlh8b1xi4cc4ar819q61y UNIQUE (sku),
    CONSTRAINT check_stock CHECK (stock >= 0)
);

-- ====================================================================
-- 4. TABLA: pedidos
-- Entidad: Pedido.java
-- ====================================================================
CREATE TABLE pedidos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    email_cliente VARCHAR(255) NOT NULL,
    estado ENUM('CANCELADO', 'ENTREGADO', 'ENVIADO', 'PENDIENTE', 'PROCESANDO'),
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    monto_total FLOAT NOT NULL,
    notas VARCHAR(300),
    numero_pedido VARCHAR(255) NOT NULL,
    CONSTRAINT UK6ywv5771tibn93splh6t3ft06 UNIQUE (numero_pedido)
);

-- ====================================================================
-- ÍNDICES AUTOMÁTICOS
-- ====================================================================

-- Índice en nombre (único)
-- ALTER TABLE categorias ADD UNIQUE INDEX UKqcog8b7hps1hioi9onqwjdt6y (nombre);

-- Índice en email (único)
-- ALTER TABLE usuarios ADD UNIQUE INDEX UKkfsp0s1tflm1cwlj8idhqsad0 (email);

-- Índice en username (único)
-- ALTER TABLE usuarios ADD UNIQUE INDEX UKm2dvbwfge291euvmk6vkkocao (username);

-- Índice en sku (único)
-- ALTER TABLE productos ADD UNIQUE INDEX UK8bwvjlh8b1xi4cc4ar819q61y (sku);

-- Índice en numero_pedido (único)
-- ALTER TABLE pedidos ADD UNIQUE INDEX UK6ywv5771tibn93splh6t3ft06 (numero_pedido);

-- ====================================================================
-- DATOS INICIALES (OPCIONAL)
-- ====================================================================

-- Insertar categorías de ejemplo
INSERT INTO categorias (nombre, descripcion, activo) VALUES 
('Computadoras', 'Laptops, desktops y accesorios', true),
('Telefonos', 'Smartphones y teléfonos móviles', true),
('Tablets', 'Tablets y iPad', true),
('Accesorios', 'Cables, cargadores y adaptadores', true),
('Gaming', 'Consolas, controles y accesorios gaming', true);

-- Insertar usuario administrador
-- Contraseña: Admin123! (hasheada con BCrypt)
INSERT INTO usuarios (username, email, password, rol, activo) VALUES 
('admin', 'admin@electronica.com', '$2a$10$slYQmyNdGzin7olVN3/p2OPST9/PgBkqquzi.Ss7KIUgO2t0jWMUe', 'ADMIN', true);

-- Insertar usuario regular
-- Contraseña: User123! (hasheada con BCrypt)
INSERT INTO usuarios (username, email, password, rol, activo) VALUES 
('usuario', 'usuario@electronica.com', '$2a$10$9.6A6.N5tVjdPXS1YeEgn.0yAz.Ky5uXSbdVB8lO2BH3R8j9dFUJO', 'USER', true);

-- Insertar productos de ejemplo
INSERT INTO productos (nombre, descripcion, precio, stock, categoria, sku, activo, rating) VALUES 
('Laptop HP Pavilion', 'Intel Core i7, 16GB RAM, 512GB SSD', 899.99, 10, 'Computadoras', 'HP-PAV-001', true, 4.5),
('iPhone 15 Pro', 'Apple iPhone 15 Pro, 256GB, Space Black', 1099.99, 5, 'Telefonos', 'IPHONE-15P-256', true, 4.8),
('iPad Air', 'iPad Air 11-inch, 128GB, Blue', 599.99, 8, 'Tablets', 'IPAD-AIR-11-128', true, 4.6),
('PlayStation 5', 'Consola PlayStation 5 con disco', 499.99, 3, 'Gaming', 'PS5-DISC', true, 4.7),
('Cable USB-C', 'Cable USB-C 2.0, 2 metros', 14.99, 100, 'Accesorios', 'USB-C-2M', true, 4.2);

-- Insertar pedidos de ejemplo
INSERT INTO pedidos (numero_pedido, email_cliente, monto_total, estado, notas, fecha_creacion) VALUES 
('PED-2025-001', 'cliente@example.com', 899.99, 'ENTREGADO', 'Entregado correctamente', NOW()),
('PED-2025-002', 'otro@example.com', 1599.98, 'ENVIADO', 'En tránsito', NOW()),
('PED-2025-003', 'comprador@example.com', 14.99, 'PENDIENTE', 'Pendiente de pago', NOW());

-- ====================================================================
-- CONSULTAS DE VERIFICACIÓN
-- ====================================================================

-- Ver todas las tablas
-- SHOW TABLES;

-- Ver estructura de tabla
-- DESCRIBE productos;
-- DESCRIBE categorias;
-- DESCRIBE usuarios;
-- DESCRIBE pedidos;

-- Ver todas las categorías
-- SELECT * FROM categorias;

-- Ver todos los usuarios
-- SELECT * FROM usuarios;

-- Ver todos los productos
-- SELECT * FROM productos;

-- Ver todos los pedidos
-- SELECT * FROM pedidos;

-- ====================================================================
-- ESTADÍSTICAS
-- ====================================================================

-- Total de registros por tabla
-- SELECT 'categorias' as tabla, COUNT(*) as total FROM categorias
-- UNION ALL
-- SELECT 'usuarios' as tabla, COUNT(*) as total FROM usuarios
-- UNION ALL
-- SELECT 'productos' as tabla, COUNT(*) as total FROM productos
-- UNION ALL
-- SELECT 'pedidos' as tabla, COUNT(*) as total FROM pedidos;

-- ====================================================================
-- REPORTE DE TABLAS CREADAS
-- ====================================================================

/*
RESUMEN DE TABLAS CREADAS:
===========================

1. CATEGORIAS (5 registros iniciales)
   - id (PK, AUTO_INCREMENT)
   - nombre (VARCHAR 50, UNIQUE, NOT NULL)
   - descripcion (VARCHAR 300)
   - activo (BOOLEAN, DEFAULT true)

2. USUARIOS (2 registros iniciales)
   - id (PK, AUTO_INCREMENT)
   - username (VARCHAR 50, UNIQUE, NOT NULL)
   - email (VARCHAR 255, UNIQUE, NOT NULL)
   - password (VARCHAR 255, NOT NULL)
   - rol (ENUM: ADMIN, USER)
   - activo (BOOLEAN, DEFAULT true)

3. PRODUCTOS (5 registros iniciales)
   - id (PK, AUTO_INCREMENT)
   - nombre (VARCHAR 100, NOT NULL)
   - descripcion (VARCHAR 500)
   - precio (DOUBLE, NOT NULL)
   - stock (INTEGER, NOT NULL, CHECK >= 0)
   - categoria (VARCHAR 255, NOT NULL)
   - sku (VARCHAR 255, UNIQUE, NOT NULL)
   - activo (BOOLEAN, DEFAULT true)
   - rating (DOUBLE, DEFAULT 0.0)

4. PEDIDOS (3 registros iniciales)
   - id (PK, AUTO_INCREMENT)
   - numero_pedido (VARCHAR 255, UNIQUE, NOT NULL)
   - email_cliente (VARCHAR 255, NOT NULL)
   - monto_total (FLOAT, NOT NULL)
   - estado (ENUM: PENDIENTE, PROCESANDO, ENVIADO, ENTREGADO, CANCELADO)
   - notas (VARCHAR 300)
   - fecha_creacion (TIMESTAMP, DEFAULT CURRENT_TIMESTAMP)
   - fecha_actualizacion (TIMESTAMP, DEFAULT CURRENT_TIMESTAMP)

TOTAL: 4 tablas, 15 registros iniciales de ejemplo
*/

-- ====================================================================
-- FIN DEL SCRIPT
-- ====================================================================
