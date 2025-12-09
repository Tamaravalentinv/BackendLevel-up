# 🗄️ Creación de Base de Datos a través de Entities

## 📋 Resumen

Las entities de tu proyecto generan automáticamente las tablas en la base de datos gracias a **JPA/Hibernate**. Las tablas se crean desde **Java entities** sin necesidad de escribir SQL manualmente.

---

## 🏗️ ¿Cómo Funciona?

### Flujo de Creación de BD

```
Java Entity (.java)
    ↓
@Entity + @Table annotations
    ↓
JPA/Hibernate
    ↓
DDL (SQL CREATE TABLE)
    ↓
Base de Datos H2/MySQL
    ↓
Tabla Creada Automáticamente
```

### Configuración en application.properties

```properties
spring.jpa.hibernate.ddl-auto=update
```

**Opciones disponibles**:
- `create`: Crea tablas nuevas (borra las existentes)
- `create-drop`: Crea al iniciar, borra al cerrar
- `update`: Crea o actualiza tablas (RECOMENDADO para desarrollo)
- `validate`: Solo valida, no crea
- `none`: No hace nada

**Tu configuración actual**: `update` ✅ (Perfecta para desarrollo)

---

## 📦 Entities del Proyecto

Tu proyecto tiene **5 entities** que generan automáticamente 5 tablas:

### 1. 📦 **Producto** → Tabla `productos`

```java
@Entity
@Table(name = "productos")
public class Producto {
    @Id @GeneratedValue
    private Long id;
    
    @NotBlank
    @Size(min = 3, max = 100)
    private String nombre;
    
    @Size(max = 500)
    private String descripcion;
    
    @NotNull @DecimalMin("0.01")
    private Double precio;
    
    @NotNull @Min(0)
    private Integer stock;
    
    @NotBlank
    private String categoria;
    
    @NotBlank @Column(unique = true)
    private String sku;
    
    @Builder.Default
    private Boolean activo = true;
    
    @Builder.Default
    private Double rating = 0.0;
}
```

**SQL Generado**:
```sql
CREATE TABLE productos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(500),
    precio DOUBLE NOT NULL,
    stock INT NOT NULL CHECK (stock >= 0),
    categoria VARCHAR(255) NOT NULL,
    sku VARCHAR(255) NOT NULL UNIQUE,
    activo BOOLEAN DEFAULT true,
    rating DOUBLE DEFAULT 0.0
);
```

---

### 2. 🏷️ **Categoria** → Tabla `categorias`

```java
@Entity
@Table(name = "categorias")
public class Categoria {
    @Id @GeneratedValue
    private Long id;
    
    @NotBlank
    @Size(min = 2, max = 50)
    @Column(unique = true)
    private String nombre;
    
    @Size(max = 300)
    private String descripcion;
    
    @Builder.Default
    private Boolean activo = true;
}
```

**SQL Generado**:
```sql
CREATE TABLE categorias (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(50) NOT NULL UNIQUE,
    descripcion VARCHAR(300),
    activo BOOLEAN DEFAULT true
);
```

---

### 3. 📦 **Pedido** → Tabla `pedidos`

```java
@Entity
@Table(name = "pedidos")
public class Pedido {
    @Id @GeneratedValue
    private Long id;
    
    @NotBlank
    @Column(unique = true)
    private String numeroPedido;
    
    @NotBlank
    @Email
    private String emailCliente;
    
    @NotNull @DecimalMin("0.01")
    private Float montoTotal;
    
    @Enumerated(EnumType.STRING)
    private EstadoPedido estado;
    
    @Size(max = 300)
    private String notas;
    
    @Builder.Default
    @CreationTimestamp
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    
    @Builder.Default
    @UpdateTimestamp
    private LocalDateTime fechaActualizacion = LocalDateTime.now();
}
```

**SQL Generado**:
```sql
CREATE TABLE pedidos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    numero_pedido VARCHAR(255) NOT NULL UNIQUE,
    email_cliente VARCHAR(255) NOT NULL,
    monto_total FLOAT NOT NULL,
    estado ENUM('PENDIENTE', 'PROCESANDO', 'ENVIADO', 'ENTREGADO', 'CANCELADO'),
    notas VARCHAR(300),
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

---

### 4. 👤 **Usuario** → Tabla `usuarios`

```java
@Entity
@Table(name = "usuarios")
public class Usuario implements UserDetails {
    @Id @GeneratedValue
    private Long id;
    
    @NotBlank
    @Size(min = 3, max = 50)
    @Column(unique = true)
    private String username;
    
    @NotBlank
    @Email
    @Column(unique = true)
    private String email;
    
    @NotBlank
    private String password;
    
    @Enumerated(EnumType.STRING)
    private Rol rol;
    
    @Builder.Default
    private Boolean activo = true;
}
```

**SQL Generado**:
```sql
CREATE TABLE usuarios (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    rol ENUM('ADMIN', 'USER') NOT NULL,
    activo BOOLEAN DEFAULT true
);
```

---

## 🎯 ¿Cómo se Crean las Tablas?

### Paso 1: Hibernate Descubre las Entities
```
Spring Boot escanea:
src/main/java/com/example/electronica_api/entity/
    ├── Producto.java      ✓ @Entity detectada
    ├── Categoria.java     ✓ @Entity detectada
    ├── Pedido.java        ✓ @Entity detectada
    └── Usuario.java       ✓ @Entity detectada
```

### Paso 2: Lee las Anotaciones
```
@Entity              → Es una entidad persistente
@Table(name="...")   → Nombre de la tabla
@Id                  → Clave primaria
@GeneratedValue      → Auto-incremento
@Column(unique=true) → Constraint UNIQUE
@NotBlank            → NOT NULL en BD
@Size(min, max)      → VARCHAR(n)
@Email               → Validación de formato
```

### Paso 3: Genera SQL
```sql
Hibernate genera:

CREATE TABLE productos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    ...
)

CREATE TABLE categorias (...)
CREATE TABLE pedidos (...)
CREATE TABLE usuarios (...)
```

### Paso 4: Ejecuta en la BD
```
H2 Database (desarrollo):
    jdbc:h2:mem:testdb
    
MySQL/PostgreSQL (producción):
    jdbc:mysql://localhost:3306/electronica
```

---

## 📊 Diagrama de Relaciones

```
┌─────────────────┐
│   CATEGORIAS    │
├─────────────────┤
│ id (PK)         │
│ nombre (UNIQUE) │
│ descripcion     │
│ activo          │
└─────────────────┘
         ▲
         │
         │ (categoría)
         │
┌─────────────────┐
│   PRODUCTOS     │
├─────────────────┤
│ id (PK)         │
│ nombre          │
│ descripcion     │
│ precio          │
│ stock (>= 0)    │
│ categoria (FK)  │
│ sku (UNIQUE)    │
│ activo          │
│ rating          │
└─────────────────┘

┌─────────────────┐
│   USUARIOS      │
├─────────────────┤
│ id (PK)         │
│ username (UNIQ) │
│ email (UNIQUE)  │
│ password        │
│ rol             │
│ activo          │
└─────────────────┘

┌─────────────────┐
│    PEDIDOS      │
├─────────────────┤
│ id (PK)         │
│ numeroPedido    │
│ emailCliente    │
│ montoTotal      │
│ estado          │
│ notas           │
│ fechaCreacion   │
│ fechaActualiz.  │
└─────────────────┘
```

---

## 🚀 Proceso de Creación Paso a Paso

### 1️⃣ Al Iniciar la Aplicación

```bash
mvn spring-boot:run
```

**Lo que pasa**:
```
1. Spring Boot inicia
2. Lee application.properties
3. Lee spring.jpa.hibernate.ddl-auto=update
4. Escanea @Entity annotations
5. Conecta a H2 (jdbc:h2:mem:testdb)
6. Ejecuta:
   - CREATE TABLE productos (...)
   - CREATE TABLE categorias (...)
   - CREATE TABLE pedidos (...)
   - CREATE TABLE usuarios (...)
7. Base de datos lista ✓
```

### 2️⃣ Ver las Tablas Creadas

**Opción 1: Consola H2**
```
http://localhost:8080/h2-console

URL: jdbc:h2:mem:testdb
Usuario: sa
Contraseña: (vacío)
```

**Opción 2: Ver SQL Generado**
```properties
# En application.properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Console Output:
```sql
Hibernate: create table categorias (
    id bigint generated by default as identity,
    activo boolean,
    descripcion varchar(300),
    nombre varchar(50) not null,
    primary key (id)
)

Hibernate: create table pedidos (
    id bigint generated by default as identity,
    email_cliente varchar(255) not null,
    estado varchar(255),
    ...
)

Hibernate: create table productos (
    id bigint generated by default as identity,
    activo boolean,
    ...
)

Hibernate: create table usuarios (
    id bigint generated by default as identity,
    activo boolean,
    ...
)
```

### 3️⃣ Insertar Datos

**Automáticamente (DataLoader)**:
```java
// Opcional: Crear un CommandLineRunner
@Component
public class DataLoader implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        // Insertar datos iniciales
        Categoria electronica = Categoria.builder()
            .nombre("Electrónica")
            .descripcion("Productos electrónicos")
            .activo(true)
            .build();
        categoriaService.guardar(electronica);
    }
}
```

**Manualmente (REST API)**:
```bash
curl -X POST http://localhost:8080/api/v1/productos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {token}" \
  -d '{
    "nombre": "Laptop",
    "precio": 999.99,
    "stock": 5,
    "categoria": "Computadoras",
    "sku": "LAP-001"
  }'
```

---

## 🔧 Configuración Detallada

### application.properties

```properties
# ===== JPA/HIBERNATE CONFIGURATION =====

# Dialecto de la base de datos
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect

# Estrategia de creación/actualización de BD
# create: Crea nuevas, borra las antiguas
# create-drop: Crea al iniciar, borra al salir
# update: Crea o actualiza (RECOMENDADO)
# validate: Solo valida, no crea
# none: No hace nada
spring.jpa.hibernate.ddl-auto=update

# Mostrar SQL generado
spring.jpa.show-sql=true

# Formatear SQL para mejor legibilidad
spring.jpa.properties.hibernate.format_sql=true

# Agregar comentarios en SQL
spring.jpa.properties.hibernate.use_sql_comments=true

# Propiedades adicionales
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect
spring.jpa.properties.hibernate.use_nationalized_character_data=false
```

---

## 📝 Anotaciones Importantes

### @Entity
```java
@Entity
public class Producto { }
// Convierte la clase en una entidad persistente
```

### @Table
```java
@Table(name = "productos")
public class Producto { }
// Define el nombre de la tabla en la BD
```

### @Id
```java
@Id
private Long id;
// Define la clave primaria
```

### @GeneratedValue
```java
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
// Auto-incremento: 1, 2, 3, 4, ...
```

### @Column
```java
@Column(name = "nombre_columna", unique = true, nullable = false)
private String nombre;
// Define propiedades de la columna
```

### @NotBlank, @NotNull, @Size, @Email
```java
@NotBlank(message = "Campo obligatorio")
@Size(min = 3, max = 100)
@Email
private String email;
// Validaciones (se convierten a NOT NULL en BD)
```

### @Enumerated
```java
@Enumerated(EnumType.STRING)
private EstadoPedido estado;
// Almacena enum como STRING en la BD
```

### @Temporal, @CreationTimestamp, @UpdateTimestamp
```java
@CreationTimestamp
private LocalDateTime fechaCreacion;

@UpdateTimestamp
private LocalDateTime fechaActualizacion;
// Timestamps automáticos
```

---

## ✅ Verificación

### 1. ¿Se crearon las tablas?

```bash
# Inicia la aplicación
mvn spring-boot:run

# En los logs, deberías ver:
Hibernate: create table productos (...)
Hibernate: create table categorias (...)
Hibernate: create table pedidos (...)
Hibernate: create table usuarios (...)
```

### 2. ¿Acceder a H2 Console?

```
http://localhost:8080/h2-console

JDBC URL: jdbc:h2:mem:testdb
Usuario: sa
Contraseña: (vacío)

SELECT * FROM productos;
SELECT * FROM categorias;
SELECT * FROM pedidos;
SELECT * FROM usuarios;
```

### 3. ¿Insertar Datos?

```bash
# Registrarse
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","email":"admin@test.com","password":"Admin123!"}'

# Crear categoría
curl -X POST http://localhost:8080/api/v1/categorias \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {token}" \
  -d '{"nombre":"Computadoras","descripcion":"Laptops y desktops","activo":true}'
```

---

## 🗄️ Cambiar a MySQL (Producción)

### 1. Dependencia en pom.xml
```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>
```

### 2. Configuración en application.properties
```properties
# H2 (Desarrollo)
# spring.datasource.url=jdbc:h2:mem:testdb

# MySQL (Producción)
spring.datasource.url=jdbc:mysql://localhost:3306/electronica_db
spring.datasource.driverClassName=com.mysql.cj.jdbc.Driver
spring.datasource.username=root
spring.datasource.password=tucontraseña

spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3. Crear Base de Datos
```sql
CREATE DATABASE electronica_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 4. Reiniciar Aplicación
```bash
mvn spring-boot:run
```

Hibernate creará las tablas automáticamente en MySQL.

---

## 📊 Orden de Creación de Tablas

```
1. categorias       (Sin dependencias)
2. usuarios         (Sin dependencias)
3. productos        (Referencia a categoria)
4. pedidos          (Independiente)
```

---

## 🎯 Resumen

| Aspecto | Descripción |
|--------|------------|
| **Método** | JPA/Hibernate DDL Auto |
| **Configuración** | spring.jpa.hibernate.ddl-auto=update |
| **Entities** | 4 (Producto, Categoria, Pedido, Usuario) |
| **Tablas Generadas** | 4 |
| **BD Actual** | H2 (desarrollo) |
| **BD Soportada** | MySQL, PostgreSQL, etc. |
| **SQL Generado** | Automático desde Java |
| **Verificación** | H2 Console en /h2-console |

---

## 💡 Tips

✅ **Desarrollo**: Usa `ddl-auto=update` (crea y actualiza sin borrar)
✅ **Testing**: Usa `ddl-auto=create-drop` (crea y limpia)
✅ **Producción**: Usa `ddl-auto=validate` (solo valida, no modifica)
✅ **Logs**: Activa `spring.jpa.show-sql=true` para ver SQL
✅ **H2 Console**: Accede a `/h2-console` para ver tablas
✅ **Backups**: Guarda SQL antes de cambiar configuración

---

**¡Tu base de datos se crea automáticamente desde las Entities! 🚀**
