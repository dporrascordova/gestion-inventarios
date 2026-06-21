package com.iscodem.gestioninventarios.service;

import com.iscodem.gestioninventarios.dto.ProductoRequestDTO;
import com.iscodem.gestioninventarios.dto.ProductoResponseDTO;
import com.iscodem.gestioninventarios.exception.RecursoNoEncontradoException;
import com.iscodem.gestioninventarios.model.entity.Producto;
import com.iscodem.gestioninventarios.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación del servicio de productos.
 * Contiene la lógica de negocio para las operaciones CRUD.
 *
 * @author Iscodem
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponseDTO> listarTodos() {
        log.debug("Listando todos los productos");
        return productoRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public ProductoResponseDTO obtenerPorId(Long id) {
        log.debug("Buscando producto con id: {}", id);
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado con id: " + id));
        return convertirADTO(producto);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public ProductoResponseDTO crear(ProductoRequestDTO dto) {
        log.debug("Creando nuevo producto: {}", dto.getNombre());

        Producto producto = Producto.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .precio(dto.getPrecio())
                .stock(dto.getStock())
                .usuarioCreacion(dto.getUsuarioCreacion())
                .build();

        Producto productoGuardado = productoRepository.save(producto);
        log.info("Producto creado exitosamente con id: {}", productoGuardado.getId());

        return convertirADTO(productoGuardado);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public ProductoResponseDTO actualizar(Long id, ProductoRequestDTO dto) {
        log.debug("Actualizando producto con id: {}", id);

        Producto productoExistente = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado con id: " + id));

        productoExistente.setNombre(dto.getNombre());
        productoExistente.setDescripcion(dto.getDescripcion());
        productoExistente.setPrecio(dto.getPrecio());
        productoExistente.setStock(dto.getStock());
        productoExistente.setUsuarioActualizacion(dto.getUsuarioCreacion());

        Producto productoActualizado = productoRepository.save(productoExistente);
        log.info("Producto actualizado exitosamente con id: {}", id);

        return convertirADTO(productoActualizado);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void eliminar(Long id) {
        log.debug("Eliminando producto con id: {}", id);

        if (!productoRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Producto no encontrado con id: " + id);
        }

        productoRepository.deleteById(id);
        log.info("Producto eliminado exitosamente con id: {}", id);
    }

    /**
     * Convierte una entidad Producto a un DTO de respuesta.
     *
     * @param producto Entidad Producto
     * @return ProductoResponseDTO
     */
    private ProductoResponseDTO convertirADTO(Producto producto) {
        return ProductoResponseDTO.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .descripcion(producto.getDescripcion())
                .precio(producto.getPrecio())
                .stock(producto.getStock())
                .fechaCreacion(producto.getFechaCreacion())
                .fechaActualizacion(producto.getFechaActualizacion())
                .usuarioCreacion(producto.getUsuarioCreacion())
                .usuarioActualizacion(producto.getUsuarioActualizacion())
                .build();
    }
}
