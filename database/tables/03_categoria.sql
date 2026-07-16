CREATE TABLE categoria (

    id_categoria INT AUTO_INCREMENT,

    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255),

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_categoria
        PRIMARY KEY (id_categoria),

    CONSTRAINT uq_categoria_nombre
        UNIQUE (nombre)

);