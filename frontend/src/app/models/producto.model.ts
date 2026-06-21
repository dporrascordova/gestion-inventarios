/**
 * Interfaz que representa un producto en el sistema.
 */
export interface Producto {
    id: number;
    nombre: string;
    descripcion: string;
    precio: number;
    stock: number;
    fechaCreacion: string;
    fechaActualizacion: string | null;
    usuarioCreacion: string;
    usuarioActualizacion: string | null;
}

/**
 * Tipo para crear un nuevo producto.
 * Omite los campos autogenerados por el sistema.
 */
export type ProductoCrear = Omit<Producto, 'id' | 'fechaCreacion' | 'fechaActualizacion' | 'usuarioCreacion' | 'usuarioActualizacion'>;

/**
 * Tipo para editar un producto.
 * Todos los campos excepto id son opcionales.
 */
export type ProductoEditar = Partial<Omit<ProductoCrear, 'id'>>;

/**
 * Interfaz para respuestas de error de la API.
 */
export interface RespuestaError {
    timestamp: string;
    status: number;
    error: string;
    mensaje: string;
    ruta: string;
}
