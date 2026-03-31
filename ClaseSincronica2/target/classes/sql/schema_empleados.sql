-- Base de datos: empleados
-- Ejecutar en MySQL/MariaDB (cliente, Workbench, phpMyAdmin, etc.)

CREATE DATABASE IF NOT EXISTS empleados
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE empleados;

-- Tabla para los datos del formulario (motor MyISAM)
CREATE TABLE IF NOT EXISTS empleado (
    id_empleado INT UNSIGNED NOT NULL AUTO_INCREMENT,
    nombre      VARCHAR(120) NOT NULL,
    direccion   VARCHAR(200) NOT NULL DEFAULT '',
    comuna      VARCHAR(80)  NOT NULL DEFAULT '',
    telefono    VARCHAR(30)  NOT NULL DEFAULT '',
    PRIMARY KEY (id_empleado)
) ENGINE=MyISAM DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
