CREATE TABLE detalle_venta (

    id_detalle_venta INT AUTO_INCREMENT,

    id_venta INT NOT NULL,
    id_producto INT NOT NULL,

    cantidad INT NOT NULL,

    precio_unitario DECIMAL(10,2) NOT NULL,

    descuento DECIMAL(10,2) NOT NULL DEFAULT 0,

    subtotal DECIMAL(12,2) NOT NULL,

    CONSTRAINT pk_detalle_venta
        PRIMARY KEY (id_detalle_venta),

    CONSTRAINT fk_detalle_venta_venta
        FOREIGN KEY (id_venta)
        REFERENCES venta(id_venta),

    CONSTRAINT fk_detalle_venta_producto
        FOREIGN KEY (id_producto)
        REFERENCES producto(id_producto)

);