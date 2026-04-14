-- Script para insertar empleados
-- Manager
INSERT INTO employees (nombre, puesto, direccion, telefono)
VALUES ('Laura Martínez', 'Manager', 'Av. Central 123', '555-123-4567');

-- Subordinados
INSERT INTO employees (nombre, puesto, manager_id)
VALUES ('Ana Gómez', 'Developer', 1);

INSERT INTO employees (nombre, puesto, manager_id)
VALUES ('Luis Pérez', 'Tester', 1);
