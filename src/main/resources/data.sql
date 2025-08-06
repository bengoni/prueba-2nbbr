-- Proveedores
INSERT INTO PROVEEDOR (id, nombre) VALUES (1, 'Proveedor 1');
INSERT INTO PROVEEDOR (id, nombre) VALUES (2, 'Proveedor 2');

-- Productos
INSERT INTO PRODUCTO (id, nombre, precio, proveedor_id) VALUES (1, 'Paracetamol', 3.50, 1);
INSERT INTO PRODUCTO (id, nombre, precio, proveedor_id) VALUES (2, 'Ibuprofeno', 5.00, 2);

-- Ventas
INSERT INTO VENTA (id, fecha) VALUES (1, CURRENT_TIMESTAMP);
INSERT INTO VENTA (id, fecha) VALUES (2, CURRENT_TIMESTAMP);

-- Relación Venta - Productos
INSERT INTO VENTA_PRODUCTO (venta_id, producto_id) VALUES (1, 1);
INSERT INTO VENTA_PRODUCTO (venta_id, producto_id) VALUES (1, 2);
INSERT INTO VENTA_PRODUCTO (venta_id, producto_id) VALUES (2, 2);
