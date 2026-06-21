package com.iscodem.gestioninventarios.controller;

import com.iscodem.gestioninventarios.dto.ProductoRequestDTO;
import com.iscodem.gestioninventarios.dto.ProductoResponseDTO;
import com.iscodem.gestioninventarios.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controlador REST para la gestión de productos.
 * Expone endpoints para operaciones CRUD bajo la ruta /api/v1/productos.
 *
 * @author Iscodem
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/v1/productos")
@RequiredArgsConstructor
@Slf4j
public class ProductoController {

    private final ProductoService productoService;

    /**
     * Lista todos los productos disponibles.
     *
     * @return Lista de productos con estado 200 OK
     */
    @GetMapping
    public ResponseEntity<List<ProductoResponseDTO>> listarTodos() {
        log.info("Solicitud GET /api/v1/productos - Listar todos los productos");
        List<ProductoResponseDTO> productos = productoService.listarTodos();
        return ResponseEntity.ok(productos);
    }

    /**
     * Busca un producto por su identificador único.
     *
     * @param id Identificador del producto
     * @return Producto encontrado con estado 200 OK, o 404 si no existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> obtenerPorId(@PathVariable Long id) {
        log.info("Solicitud GET /api/v1/productos/{} - Buscar producto por ID", id);
        ProductoResponseDTO producto = productoService.obtenerPorId(id);
        return ResponseEntity.ok(producto);
    }

    /**
     * Crea un nuevo producto.
     *
     * @param dto Datos del producto a crear (validado)
     * @return Producto creado con estado 201 Created
     */
    @PostMapping
    public ResponseEntity<ProductoResponseDTO> crear(@Valid @RequestBody ProductoRequestDTO dto) {
        log.info("Solicitud POST /api/v1/productos - Crear nuevo producto: {}", dto.getNombre());
        ProductoResponseDTO productoCreado = productoService.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(productoCreado);
    }

    /**
     * Actualiza un producto existente.
     *
     * @param id  Identificador del producto a actualizar
     * @param dto Nuevos datos del producto (validado)
     * @return Producto actualizado con estado 200 OK, o 404 si no existe
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProductoRequestDTO dto) {
        log.info("Solicitud PUT /api/v1/productos/{} - Actualizar producto", id);
        ProductoResponseDTO productoActualizado = productoService.actualizar(id, dto);
        return ResponseEntity.ok(productoActualizado);
    }

    /**
     * Elimina un producto del sistema (eliminación física).
     *
     * @param id Identificador del producto a eliminar
     * @return Respuesta vacía con estado 204 No Content, o 404 si no existe
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("Solicitud DELETE /api/v1/productos/{} - Eliminar producto", id);
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
