CREATE TABLE proveedor (

    id_proveedor INT AUTO_INCREMENT,

    nombre VARCHAR(150) NOT NULL,
    contacto VARCHAR(150),

    nit VARCHAR(20),
    telefono VARCHAR(20),
    correo VARCHAR(150),

    direccion VARCHAR(200),
    ciudad VARCHAR(100),

    estado BOOLEAN NOT NULL DEFAULT TRUE,
    fecha_creacion TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_proveedor
        PRIMARY KEY (id_proveedor),

    CONSTRAINT uq_proveedor_nit
        UNIQUE (nit)
);