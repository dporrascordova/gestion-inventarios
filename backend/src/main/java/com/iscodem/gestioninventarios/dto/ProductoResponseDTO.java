package com.iscodem.gestioninventarios.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO para retornar datos de un producto en las respuestas de la API.
 * Contiene todos los campos incluyendo los de auditoría.
 *
 * @author Iscodem
 * @version 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductoResponseDTO {

    /**
     * Identificador único del producto.
     */
    private Long id;

    /**
     * Nombre del producto.
     */
    private String nombre;

    /**
     * Descripción del producto.
     */
    private String descripcion;

    /**
     * Precio del producto.
     */
    private BigDecimal precio;

    /**
     * Stock disponible.
     */
    private Integer stock;

    /**
     * Fecha y hora de creación.
     */
    private LocalDateTime fechaCreacion;

    /**
     * Fecha y hora de última actualización.
     */
    private LocalDateTime fechaActualizacion;

    /**
     * Usuario que creó el registro.
     */
    private String usuarioCreacion;

    /**
     * Usuario que realizó la última actualización.
     */
    private String usuarioActualizacion;
}
