-- ============================================================
-- BASE DE DATOS: AUTOSTOCK
-- Sistema de gestión de inventario de repuestos automotrices
-- ============================================================

DROP DATABASE IF EXISTS autostock;

CREATE DATABASE autostock
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE autostock;


-- ============================================================
-- 1. TABLA: ROLES
-- Define los diferentes roles de los usuarios del sistema
-- ============================================================

CREATE TABLE roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE,
    descripcion VARCHAR(255),
    estado TINYINT(1) NOT NULL DEFAULT 1,
    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);


-- ============================================================
-- 2. TABLA: USUARIOS
-- Personas que utilizan el sistema
-- ============================================================

CREATE TABLE usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    documento VARCHAR(20) NOT NULL UNIQUE,
    correo VARCHAR(120) NOT NULL UNIQUE,
    username VARCHAR(50) NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL,
    telefono VARCHAR(20),
    rol_id BIGINT NOT NULL,
    estado TINYINT(1) NOT NULL DEFAULT 1,
    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_usuario_rol
        FOREIGN KEY (rol_id)
        REFERENCES roles(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);


-- ============================================================
-- 3. TABLA: CATEGORIAS
-- Clasificación de los repuestos
-- Ejemplo: Motor, Frenos, Suspensión, Eléctrico
-- ============================================================

CREATE TABLE categorias (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    descripcion VARCHAR(255),
    estado TINYINT(1) NOT NULL DEFAULT 1,
    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);


-- ============================================================
-- 4. TABLA: MARCAS
-- Marca comercial del repuesto
-- Ejemplo: Bosch, SKF, Valeo, Brembo
-- ============================================================

CREATE TABLE marcas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    descripcion VARCHAR(255),
    estado TINYINT(1) NOT NULL DEFAULT 1,
    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);


-- ============================================================
-- 5. TABLA: MARCAS_VEHICULO
-- Marca del vehículo
-- Ejemplo: Chevrolet, Renault, Toyota, Mazda
-- ============================================================

CREATE TABLE marcas_vehiculo (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    pais_origen VARCHAR(100),
    estado TINYINT(1) NOT NULL DEFAULT 1,
    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);


-- ============================================================
-- 6. TABLA: MODELOS_VEHICULO
-- Modelos pertenecientes a una marca de vehículo
-- Ejemplo: Chevrolet Spark, Renault Logan
-- ============================================================

CREATE TABLE modelos_vehiculo (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    marca_vehiculo_id BIGINT NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    anio_inicio INT,
    anio_fin INT,
    motor VARCHAR(100),
    estado TINYINT(1) NOT NULL DEFAULT 1,
    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_modelo_marca_vehiculo
        FOREIGN KEY (marca_vehiculo_id)
        REFERENCES marcas_vehiculo(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT uk_modelo_marca
        UNIQUE (marca_vehiculo_id, nombre, anio_inicio, motor)
);


-- ============================================================
-- 7. TABLA: PROVEEDORES
-- Empresas o personas que suministran repuestos
-- ============================================================

CREATE TABLE proveedores (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nit VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(150) NOT NULL,
    contacto VARCHAR(100),
    telefono VARCHAR(30),
    correo VARCHAR(120),
    direccion VARCHAR(200),
    ciudad VARCHAR(100),
    estado TINYINT(1) NOT NULL DEFAULT 1,
    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);


-- ============================================================
-- 8. TABLA: REPUESTOS
-- Tabla principal del catálogo de AutoStock
-- ============================================================

CREATE TABLE repuestos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(50) NOT NULL UNIQUE,
    nombre VARCHAR(150) NOT NULL,
    descripcion VARCHAR(255),
    categoria_id BIGINT NOT NULL,
    marca_id BIGINT NOT NULL,
    precio_compra DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    precio_venta DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    ubicacion VARCHAR(100),
    estado TINYINT(1) NOT NULL DEFAULT 1,
    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_repuesto_categoria
        FOREIGN KEY (categoria_id)
        REFERENCES categorias(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT fk_repuesto_marca
        FOREIGN KEY (marca_id)
        REFERENCES marcas(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);


-- ============================================================
-- 9. TABLA: REPUESTO_VEHICULO
-- Relación N:M entre repuestos y modelos de vehículos
--
-- Un repuesto puede servir para varios vehículos
-- Un vehículo puede utilizar varios repuestos
-- ============================================================

CREATE TABLE repuesto_vehiculo (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    repuesto_id BIGINT NOT NULL,
    modelo_vehiculo_id BIGINT NOT NULL,

    CONSTRAINT fk_repuesto_vehiculo_repuesto
        FOREIGN KEY (repuesto_id)
        REFERENCES repuestos(id)
        ON UPDATE CASCADE
        ON DELETE CASCADE,

    CONSTRAINT fk_repuesto_vehiculo_modelo
        FOREIGN KEY (modelo_vehiculo_id)
        REFERENCES modelos_vehiculo(id)
        ON UPDATE CASCADE
        ON DELETE CASCADE,

    CONSTRAINT uk_repuesto_modelo
        UNIQUE (repuesto_id, modelo_vehiculo_id)
);


-- ============================================================
-- 10. TABLA: PROVEEDOR_REPUESTO
-- Relación N:M entre proveedores y repuestos
--
-- Permite saber qué proveedor vende cada repuesto
-- ============================================================

CREATE TABLE proveedor_repuesto (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    proveedor_id BIGINT NOT NULL,
    repuesto_id BIGINT NOT NULL,
    codigo_proveedor VARCHAR(50),
    precio_compra DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    tiempo_entrega_dias INT DEFAULT 0,
    estado TINYINT(1) NOT NULL DEFAULT 1,

    CONSTRAINT fk_proveedor_repuesto_proveedor
        FOREIGN KEY (proveedor_id)
        REFERENCES proveedores(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT fk_proveedor_repuesto_repuesto
        FOREIGN KEY (repuesto_id)
        REFERENCES repuestos(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT uk_proveedor_repuesto
        UNIQUE (proveedor_id, repuesto_id)
);


-- ============================================================
-- 11. TABLA: INVENTARIO
-- Existencias actuales de cada repuesto
-- ============================================================

CREATE TABLE inventario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    repuesto_id BIGINT NOT NULL UNIQUE,
    cantidad INT NOT NULL DEFAULT 0,
    stock_minimo INT NOT NULL DEFAULT 0,
    stock_maximo INT,
    ubicacion VARCHAR(100),
    fecha_actualizacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_inventario_repuesto
        FOREIGN KEY (repuesto_id)
        REFERENCES repuestos(id)
        ON UPDATE CASCADE
        ON DELETE CASCADE,

    CONSTRAINT chk_inventario_cantidad
        CHECK (cantidad >= 0),

    CONSTRAINT chk_inventario_minimo
        CHECK (stock_minimo >= 0),

    CONSTRAINT chk_inventario_maximo
        CHECK (stock_maximo IS NULL OR stock_maximo >= stock_minimo)
);


-- ============================================================
-- 12. TABLA: MOVIMIENTOS_INVENTARIO
-- Registra entradas, salidas, ajustes y devoluciones
-- ============================================================

CREATE TABLE movimientos_inventario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id BIGINT NOT NULL,
    tipo VARCHAR(30) NOT NULL,
    motivo VARCHAR(100),
    observacion VARCHAR(255),
    fecha DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_movimiento_usuario
        FOREIGN KEY (usuario_id)
        REFERENCES usuarios(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);


-- ============================================================
-- 13. TABLA: DETALLE_MOVIMIENTO
-- Repuestos incluidos en cada movimiento
-- ============================================================

CREATE TABLE detalle_movimiento (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    movimiento_id BIGINT NOT NULL,
    repuesto_id BIGINT NOT NULL,
    cantidad INT NOT NULL,
    costo_unitario DECIMAL(12,2) NOT NULL DEFAULT 0.00,

    CONSTRAINT fk_detalle_movimiento_movimiento
        FOREIGN KEY (movimiento_id)
        REFERENCES movimientos_inventario(id)
        ON UPDATE CASCADE
        ON DELETE CASCADE,

    CONSTRAINT fk_detalle_movimiento_repuesto
        FOREIGN KEY (repuesto_id)
        REFERENCES repuestos(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT chk_detalle_movimiento_cantidad
        CHECK (cantidad > 0)
);


-- ============================================================
-- 14. TABLA: CLIENTES
-- Personas o empresas que realizan compras
-- ============================================================

CREATE TABLE clientes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100),
    documento VARCHAR(20) UNIQUE,
    telefono VARCHAR(30),
    correo VARCHAR(120),
    direccion VARCHAR(200),
    estado TINYINT(1) NOT NULL DEFAULT 1,
    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);


-- ============================================================
-- 15. TABLA: VENTAS
-- Encabezado de cada venta realizada
-- ============================================================

CREATE TABLE ventas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id BIGINT NOT NULL,
    cliente_id BIGINT,
    total DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    estado VARCHAR(30) NOT NULL DEFAULT 'COMPLETADA',
    fecha DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_venta_usuario
        FOREIGN KEY (usuario_id)
        REFERENCES usuarios(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT fk_venta_cliente
        FOREIGN KEY (cliente_id)
        REFERENCES clientes(id)
        ON UPDATE CASCADE
        ON DELETE SET NULL
);


-- ============================================================
-- 16. TABLA: DETALLE_VENTA
-- Repuestos incluidos en cada venta
-- ============================================================

CREATE TABLE detalle_venta (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    venta_id BIGINT NOT NULL,
    repuesto_id BIGINT NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(12,2) NOT NULL,
    subtotal DECIMAL(12,2) NOT NULL,

    CONSTRAINT fk_detalle_venta_venta
        FOREIGN KEY (venta_id)
        REFERENCES ventas(id)
        ON UPDATE CASCADE
        ON DELETE CASCADE,

    CONSTRAINT fk_detalle_venta_repuesto
        FOREIGN KEY (repuesto_id)
        REFERENCES repuestos(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT chk_detalle_venta_cantidad
        CHECK (cantidad > 0),

    CONSTRAINT chk_detalle_venta_precio
        CHECK (precio_unitario >= 0),

    CONSTRAINT chk_detalle_venta_subtotal
        CHECK (subtotal >= 0)
);


-- ============================================================
-- ÍNDICES ADICIONALES
-- Ayudan a mejorar búsquedas y relaciones
-- ============================================================

CREATE INDEX idx_usuarios_rol
    ON usuarios(rol_id);

CREATE INDEX idx_repuestos_categoria
    ON repuestos(categoria_id);

CREATE INDEX idx_repuestos_marca
    ON repuestos(marca_id);

CREATE INDEX idx_modelos_marca
    ON modelos_vehiculo(marca_vehiculo_id);

CREATE INDEX idx_repuesto_vehiculo_repuesto
    ON repuesto_vehiculo(repuesto_id);

CREATE INDEX idx_repuesto_vehiculo_modelo
    ON repuesto_vehiculo(modelo_vehiculo_id);

CREATE INDEX idx_proveedor_repuesto_proveedor
    ON proveedor_repuesto(proveedor_id);

CREATE INDEX idx_proveedor_repuesto_repuesto
    ON proveedor_repuesto(repuesto_id);

CREATE INDEX idx_movimientos_usuario
    ON movimientos_inventario(usuario_id);

CREATE INDEX idx_movimientos_fecha
    ON movimientos_inventario(fecha);

CREATE INDEX idx_detalle_movimiento_movimiento
    ON detalle_movimiento(movimiento_id);

CREATE INDEX idx_detalle_movimiento_repuesto
    ON detalle_movimiento(repuesto_id);

CREATE INDEX idx_ventas_usuario
    ON ventas(usuario_id);

CREATE INDEX idx_ventas_cliente
    ON ventas(cliente_id);

CREATE INDEX idx_ventas_fecha
    ON ventas(fecha);

CREATE INDEX idx_detalle_venta_venta
    ON detalle_venta(venta_id);

CREATE INDEX idx_detalle_venta_repuesto
    ON detalle_venta(repuesto_id);


-- ============================================================
-- VERIFICACIÓN
-- ============================================================

SHOW TABLES;