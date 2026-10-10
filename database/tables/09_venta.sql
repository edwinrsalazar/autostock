CREATE TABLE venta (

    id_venta INT AUTO_INCREMENT,

    id_cliente INT NOT NULL,
    id_usuario INT NOT NULL,

    numero_documento VARCHAR(50),

    fecha_venta TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    total DECIMAL(12,2) NOT NULL,

    observaciones VARCHAR(255),

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    CONSTRAINT pk_venta
        PRIMARY KEY (id_venta),

    CONSTRAINT fk_venta_cliente
        FOREIGN KEY (id_cliente)
        REFERENCES cliente(id_cliente),

    CONSTRAINT fk_venta_usuario
        FOREIGN KEY (id_usuario)
        REFERENCES usuario(id_usuario)

);