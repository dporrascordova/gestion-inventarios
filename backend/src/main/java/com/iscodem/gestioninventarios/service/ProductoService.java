package com.iscodem.gestioninventarios.service;

import com.iscodem.gestioninventarios.dto.ProductoRequestDTO;
import com.iscodem.gestioninventarios.dto.ProductoResponseDTO;

import java.util.List;

/**
 * Interfaz del servicio de productos.
 * Define las operaciones CRUD disponibles para la gestión de productos.
 *
 * @author Iscodem
 * @version 1.0.0
 */
public interface ProductoService {

    /**
     * Lista todos los productos disponibles en el sistema.
     *
     * @return Lista de productos en formato DTO
     */
    List<ProductoResponseDTO> listarTodos();

    /**
     * Busca un producto por su identificador único.
     *
     * @param id Identificador del producto
     * @return Producto en formato DTO
     * @throws com.iscodem.gestioninventarios.exception.RecursoNoEncontradoException si no se encuentra el producto
     */
    ProductoResponseDTO obtenerPorId(Long id);

    /**
     * Crea un nuevo producto en el sistema.
     *
     * @param dto Datos del producto a crear
     * @return Producto creado en formato DTO
     */
    ProductoResponseDTO crear(ProductoRequestDTO dto);

    /**
     * Actualiza un producto existente.
     *
     * @param id  Identificador del producto a actualizar
     * @param dto Nuevos datos del producto
     * @return Producto actualizado en formato DTO
     * @throws RecursoNoEncontradoException si no se encuentra el producto
     */
    ProductoResponseDTO actualizar(Long id, ProductoRequestDTO dto);

    /**
     * Elimina un producto del sistema.
     *
     * @param id Identificador del producto a eliminar
     * @throws RecursoNoEncontradoException si no se encuentra el producto
     */
    void eliminar(Long id);
}
