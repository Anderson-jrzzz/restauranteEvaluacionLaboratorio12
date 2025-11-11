-- Tabla USUARIO (contraseña para todos: 123456)
-- Columnas: id_usuario, username, password, nombre_completo, rol, activo
-- Hash BCrypt CORRECTO de "123456": $2a$10$5vgrriTtW83FpwMUwSQsrO/oriCzeT7Z3doVA8gzHQbd0cDTLjck6
INSERT INTO usuario (username, password, nombre_completo, rol, activo)
VALUES
    ('admin', '$2a$10$5vgrriTtW83FpwMUwSQsrO/oriCzeT7Z3doVA8gzHQbd0cDTLjck6', 'Administrador del Sistema', 'ADMIN', true),
    ('mozo1', '$2a$10$5vgrriTtW83FpwMUwSQsrO/oriCzeT7Z3doVA8gzHQbd0cDTLjck6', 'Juan Pérez - Mozo', 'MOZO', true),
    ('cocinero1', '$2a$10$5vgrriTtW83FpwMUwSQsrO/oriCzeT7Z3doVA8gzHQbd0cDTLjck6', 'María García - Cocinera', 'COCINERO', true),
    ('cajero1', '$2a$10$5vgrriTtW83FpwMUwSQsrO/oriCzeT7Z3doVA8gzHQbd0cDTLjck6', 'Pedro López - Cajero', 'CAJERO', true);

-- Tabla CLIENTE
-- Columnas: id_cliente, dni, nombres, apellidos, telefono, correo, estado
INSERT INTO cliente (dni, nombres, apellidos, telefono, correo, estado)
VALUES
    ('74561234', 'Carlos', 'Ramírez López', '987654321', 'carlos.ramirez@gmail.com', true),
    ('75893456', 'María', 'Torres Silva', '998877665', 'maria.torres@hotmail.com', true),
    ('76981234', 'Jorge', 'Pérez Díaz', '912345678', 'jorge.perez@yahoo.com', true),
    ('77123456', 'Ana', 'García Morales', '923456789', 'ana.garcia@gmail.com', true),
    ('78234567', 'Luis', 'Martínez Ruiz', '934567890', 'luis.martinez@hotmail.com', false);

-- Tabla MESA
-- Columnas: id_mesa, numero, capacidad, estado
INSERT INTO mesa (numero, capacidad, estado)
VALUES
    ('1', 4, 'DISPONIBLE'),
    ('2', 2, 'DISPONIBLE'),
    ('3', 6, 'DISPONIBLE'),
    ('4', 4, 'OCUPADA'),
    ('5', 8, 'RESERVADA'),
    ('6', 2, 'MANTENIMIENTO');
