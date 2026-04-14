-- ==== SETUP (no ejecutar siempre) ====
-- CREATE DATABASE IF NOT EXISTS empleados;
-- ALTER USER 'root'@'localhost' IDENTIFIED BY 'root1234';
-- FLUSH PRIVILEGES;

-- ==== TRABAJO NORMAL ====
-- USE empleados;

-- SHOW TABLES;

-- SELECT * FROM employees;
USE empleados;
SELECT id, nombre, puesto, manager_id
FROM employees;

-- ON DELETE--
-- DELETE FROM employees WHERE id = 1;
-- SELECT id, nombre, puesto, manager_id FROM employees;
-- ==== LIMPIEZA (solo si se necesita) ====
-- TRUNCATE TABLE employees;