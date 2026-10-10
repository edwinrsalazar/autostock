CREATE TABLE detalle_compra (

    id_detalle_compra INT AUTO_INCREMENT,

    id_compra INT NOT NULL,
    id_producto INT NOT NULL,

    cantidad INT NOT NULL,

    precio_unitario DECIMAL(10,2) NOT NULL,

    subtotal DECIMAL(12,2) NOT NULL,

    CONSTRAINT pk_detalle_compra
        PRIMARY KEY (id_detalle_compra),

    CONSTRAINT fk_detalle_compra_compra
        FOREIGN KEY (id_compra)
        REFERENCES compra(id_compra),

    CONSTRAINT fk_detalle_compra_producto
        FOREIGN KEY (id_producto)
        REFERENCES producto(id_producto)

);