-- =========================================================
-- Script de creación de BD y tabla para el microservicio
-- =========================================================
-- Requisitos:
--  - MySQL instalado localmente
--  - Usuario: root
--  - Password: root
--
-- Nombre de la base de datos (debe coincidir con application.properties):
--   productos_db
-- =========================================================

-- 1) Crear la base de datos
CREATE DATABASE IF NOT EXISTS productos_db
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

-- 2) Seleccionar la base de datos
USE productos_db;

-- 3) Crear la tabla de productos
--    - id: clave primaria autoincremental
--    - nombre: texto obligatorio
--    - precio: decimal con 2 decimales
CREATE TABLE IF NOT EXISTS productos (
  id BIGINT NOT NULL AUTO_INCREMENT,
  nombre VARCHAR(120) NOT NULL,
  precio DECIMAL(10,2) NOT NULL,
  PRIMARY KEY (id)
);
