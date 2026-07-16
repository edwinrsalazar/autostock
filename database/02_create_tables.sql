-- ============================================================
-- BASE DE DATOS: AUTOSTOCK
-- TABLAS: ROLES Y USUARIOS
-- ============================================================

-- ============================================================
-- TABLA: ROLES
-- ============================================================

CREATE TABLE roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    nombre VARCHAR(50) NOT NULL UNIQUE,
    descripcion VARCHAR(255),

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME NULL DEFAULT NULL
);

-- ============================================================
-- TABLA: USUARIOS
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

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME NULL DEFAULT NULL,

    INDEX idx_rol (rol_id),

    CONSTRAINT fk_usuario_rol
        FOREIGN KEY (rol_id)
        REFERENCES roles(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

-- ============================================================
-- TABLA: CATEGORIAS
-- ============================================================

CREATE TABLE categorias (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    nombre VARCHAR(100) NOT NULL UNIQUE,
    descripcion VARCHAR(255),

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME NULL DEFAULT NULL
);

-- ============================================================
-- TABLA: MARCAS
-- ============================================================

CREATE TABLE marcas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    nombre VARCHAR(100) NOT NULL UNIQUE,
    descripcion VARCHAR(255),

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME NULL DEFAULT NULL
);

-- ============================================================
-- TABLA: MARCAS_VEHICULO
-- ============================================================

CREATE TABLE marcas_vehiculo (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    nombre VARCHAR(100) NOT NULL UNIQUE,
    pais_origen VARCHAR(100),

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME NULL DEFAULT NULL
);

-- ============================================================
-- TABLA: PROVEEDORES
-- ============================================================

CREATE TABLE proveedores (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    nit VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(150) NOT NULL,

    contacto VARCHAR(100),
    telefono VARCHAR(20),
    correo VARCHAR(120),
    direccion VARCHAR(200),
    ciudad VARCHAR(100),

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME NULL DEFAULT NULL
);pref

-- ============================================================
-- TABLA: VEHICULOS
-- ============================================================

CREATE TABLE vehiculos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    marca_id BIGINT NOT NULL,

    modelo VARCHAR(100) NOT NULL,
    version VARCHAR(100),

    anio_inicio YEAR NOT NULL,
    anio_fin YEAR,

    motor VARCHAR(50),
    cilindraje DECIMAL(3,1),

    combustible VARCHAR(30),
    transmision VARCHAR(30),

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME NULL DEFAULT NULL,

    INDEX idx_marca (marca_id),
    INDEX idx_modelo (modelo),

    CONSTRAINT fk_vehiculo_marca
        FOREIGN KEY (marca_id)
        REFERENCES marcas_vehiculo(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);