package com.iscodem.gestioninventarios.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO para recibir datos de entrada en operaciones de creación y actualización de productos.
 * Contiene validaciones para asegurar la integridad de los datos.
 *
 * @author Iscodem
 * @version 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductoRequestDTO {

    /**
     * Nombre del producto. Es obligatorio.
     */
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    /**
     * Descripción detallada del producto. Es opcional.
     */
    private String descripcion;

    /**
     * Precio del producto. Debe ser mayor a cero.
     */
    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    private BigDecimal precio;

    /**
     * Stock disponible del producto. No puede ser negativo.
     */
    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    /**
     * Usuario que realiza la creación o actualización.
     */
    @NotBlank(message = "El usuario de creación es obligatorio")
    private String usuarioCreacion;
}
