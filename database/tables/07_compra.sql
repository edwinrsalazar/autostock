CREATE TABLE compra (

    id_compra INT AUTO_INCREMENT,

    id_proveedor INT NOT NULL,
    id_usuario INT NOT NULL,

    numero_factura VARCHAR(50),

    fecha_compra TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    total DECIMAL(12,2) NOT NULL,

    observaciones VARCHAR(255),

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    CONSTRAINT pk_compra
        PRIMARY KEY (id_compra),

    CONSTRAINT fk_compra_proveedor
        FOREIGN KEY (id_proveedor)
        REFERENCES proveedor(id_proveedor),

    CONSTRAINT fk_compra_usuario
        FOREIGN KEY (id_usuario)
        REFERENCES usuario(id_usuario)

);