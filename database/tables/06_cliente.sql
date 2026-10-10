CREATE TABLE cliente (

    id_cliente INT AUTO_INCREMENT,

    nombre VARCHAR(150) NOT NULL,
    documento VARCHAR(20) NOT NULL,

    telefono VARCHAR(20),
    correo VARCHAR(150),

    direccion VARCHAR(200),
    ciudad VARCHAR(100),

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_cliente
        PRIMARY KEY (id_cliente),

    CONSTRAINT uq_cliente_documento
        UNIQUE (documento)
);