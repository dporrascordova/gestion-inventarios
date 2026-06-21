-- Script DDL para PostgreSQL
-- Tabla de productos para el sistema de gestión de inventarios

CREATE TABLE IF NOT EXISTS productos (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    descripcion TEXT,
    precio NUMERIC(10,2) NOT NULL,
    stock INT NOT NULL,
    fecha_creacion TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMPTZ,
    usuario_creacion VARCHAR(50) NOT NULL,
    usuario_actualizacion VARCHAR(50)
);

-- Comentarios para documentación
COMMENT ON TABLE productos IS 'Tabla maestro de productos del sistema de inventarios';
COMMENT ON COLUMN productos.id IS 'Identificador único del producto';
COMMENT ON COLUMN productos.nombre IS 'Nombre comercial del producto';
COMMENT ON COLUMN productos.descripcion IS 'Descripción detallada del producto';
COMMENT ON COLUMN productos.precio IS 'Precio unitario del producto';
COMMENT ON COLUMN productos.stock IS 'Cantidad disponible en inventario';
COMMENT ON COLUMN productos.fecha_creacion IS 'Fecha y hora de creación del registro';
COMMENT ON COLUMN productos.fecha_actualizacion IS 'Fecha y hora de última modificación';
COMMENT ON COLUMN productos.usuario_creacion IS 'Usuario que creó el registro';
COMMENT ON COLUMN productos.usuario_actualizacion IS 'Usuario que realizó la última modificación';

-- Índices para optimizar consultas frecuentes
CREATE INDEX IF NOT EXISTS idx_productos_nombre ON productos(nombre);
CREATE INDEX IF NOT EXISTS idx_productos_fecha_creacion ON productos(fecha_creacion);
