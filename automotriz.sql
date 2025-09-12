DROP DATABASE IF EXISTS TiendaAutomotriz;
CREATE DATABASE TiendaAutomotriz;
USE TiendaAutomotriz;

CREATE TABLE clientes (
    codigo_Cliente INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(255),
    apellido VARCHAR(255),
    correo VARCHAR(255),
    telefono VARCHAR(20)
);

CREATE TABLE productos (
    codigo_Productos INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(255),
    descripcion VARCHAR(255),
    precio DECIMAL(10, 2),
    stock INT
);

CREATE TABLE proveedores (
    codigo_Proveedor INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(255),
    direccion VARCHAR(255),
    telefono VARCHAR(20),
    correo VARCHAR(255)
);
CREATE TABLE detalles (
    codigo_Detalles INT PRIMARY KEY AUTO_INCREMENT,
    producto INT,
    cantidad INT,
    precio DECIMAL(10, 2),
    FOREIGN KEY (producto) REFERENCES productos(codigo_Productos)
);
select *from detalles;

DELIMITER $$
CREATE PROCEDURE sp_AgregarCliente (
    IN p_nombre VARCHAR(255),
    IN p_apellido VARCHAR(255),
    IN p_correo VARCHAR(255),
    IN p_telefono VARCHAR(20)
)
BEGIN
    INSERT INTO clientes (nombre, apellido, correo, telefono)
    VALUES (p_nombre, p_apellido, p_correo, p_telefono);
END$$
DELIMITER ;

CALL sp_AgregarCliente('Juan', 'Perez', 'juan.perez@correo.com', '555-1234');
CALL sp_AgregarCliente('Maria', 'Gomez', 'maria.gomez@correo.com', '555-5678');
CALL sp_AgregarCliente('Carlos', 'Lopez', 'carlos.lopez@correo.com', '555-9012');
CALL sp_AgregarCliente('Ana', 'Diaz', 'ana.diaz@correo.com', '555-3456');
CALL sp_AgregarCliente('Pedro', 'Rodriguez', 'pedro.rodriguez@correo.com', '555-7890');
CALL sp_AgregarCliente('Sofia', 'Fernandez', 'sofia.fernandez@correo.com', '555-1122');
CALL sp_AgregarCliente('Jorge', 'Martine', 'jorge.martinez@correo.com', '555-3344');
CALL sp_AgregarCliente('Luisa', 'Sanchez', 'luisa.sanchez@correo.com', '555-5566');
CALL sp_AgregarCliente('Javier', 'Ramirez', 'javier.ramirez@correo.com', '555-7788');
CALL sp_AgregarCliente('Valeria', 'Torres', 'valeria.torres@correo.com', '555-9900');

DELIMITER $$
CREATE PROCEDURE sp_AgregarProducto (
    IN p_nombre VARCHAR(255),
    IN p_descripcion VARCHAR(255),
    IN p_precio DECIMAL(10, 2),
    IN p_stock INT
)
BEGIN
    INSERT INTO productos (nombre, descripcion, precio, stock)
    VALUES (p_nombre, p_descripcion, p_precio, p_stock);
END$$
DELIMITER ;
CALL sp_AgregarProducto('Aceite de Motor', 'Aceite sintético 5W-30', 45.50, 200);
CALL sp_AgregarProducto('Filtro de Aire', 'Filtro de aire de alto rendimiento', 15.00, 150);
CALL sp_AgregarProducto('Batería', 'Batería de 12V para auto', 120.00, 50);
CALL sp_AgregarProducto('Llanta Michelin', 'Llanta radial para todo tipo de clima', 95.75, 80);
CALL sp_AgregarProducto('Pastillas de Freno', 'Pastillas de cerámica para frenos', 35.20, 100);
CALL sp_AgregarProducto('Bujía', 'Bujía de iridio para encendido', 8.50, 300);
CALL sp_AgregarProducto('Líquido de Frenos', 'Líquido de frenos DOT 4', 12.80, 75);
CALL sp_AgregarProducto('Lámpara LED', 'Lámpara LED para faro', 25.90, 120);
CALL sp_AgregarProducto('Limpiaparabrisas', 'Juego de limpiaparabrisas delanteros', 18.30, 90);
CALL sp_AgregarProducto('Cables de Batería', 'Cables de arranque de 20 pies', 50.00, 40);


DELIMITER $$
CREATE PROCEDURE sp_AgregarProveedor (
    IN p_nombre VARCHAR(255),
    IN p_direccion VARCHAR(255),
    IN p_telefono VARCHAR(20),
    IN p_correo VARCHAR(255)
)
BEGIN
    INSERT INTO proveedores (nombre, direccion, telefono, correo)
    VALUES (p_nombre, p_direccion, p_telefono, p_correo);
END$$
DELIMITER ;

CALL sp_AgregarProveedor('Repuestos S.A.', 'Zona 1, Guatemala', '555-1001', 'contacto@repuestos.com');
CALL sp_AgregarProveedor('AutoPartes GT', 'Zona 4, Guatemala', '555-2002', 'ventas@autopartesgt.com');
CALL sp_AgregarProveedor('Motores y Más', 'Zona 7, Guatemala', '555-3003', 'info@motoresymas.com');
CALL sp_AgregarProveedor('Frenos Express', 'Zona 10, Guatemala', '555-4004', 'servicio@frenosexpress.com');
CALL sp_AgregarProveedor('Lubricantes Premium', 'Mixco, Guatemala', '555-5005', 'soporte@lubricantespremium.com');
CALL sp_AgregarProveedor('Llantas del Norte', 'Quetzaltenango', '555-6006', 'ventas@llantasnorte.com');
CALL sp_AgregarProveedor('Baterías Ultra', 'Escuintla', '555-7007', 'info@bateriasultra.com');
CALL sp_AgregarProveedor('Iluminación Carros', 'Zona 12, Guatemala', '555-8008', 'ventas@iluminacioncarros.com');
CALL sp_AgregarProveedor('Accesorios GT', 'Antigua Guatemala', '555-9009', 'contacto@accesoriosgt.com');
CALL sp_AgregarProveedor('Refacciones Rápidas', 'Zona 6, Guatemala', '555-1010', 'ventas@refaccionesrapidas.com');


DELIMITER $$
CREATE PROCEDURE sp_AgregarDetalle (
    IN p_producto INT,
    IN p_cantidad INT,
    IN p_precio DECIMAL(10, 2)
)
BEGIN
    INSERT INTO detalles ( producto, cantidad, precio)
    VALUES ( p_producto, p_cantidad, p_precio);
END$$
DELIMITER ;

CALL sp_AgregarDetalle( 1, 1, 45.50);
CALL sp_AgregarDetalle( 2, 1, 15.00);
CALL sp_AgregarDetalle( 4, 1, 95.75);
CALL sp_AgregarDetalle( 3, 1, 120.00);
CALL sp_AgregarDetalle( 5, 1, 35.20);
CALL sp_AgregarDetalle( 6, 2, 8.50);
CALL sp_AgregarDetalle( 7, 1, 12.80);
CALL sp_AgregarDetalle( 7, 1, 12.80);
CALL sp_AgregarDetalle( 8, 1, 25.90);
CALL sp_AgregarDetalle( 1, 1, 45.50);
Select * from clientes;