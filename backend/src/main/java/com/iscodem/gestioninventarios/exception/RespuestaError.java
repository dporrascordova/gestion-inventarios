package com.iscodem.gestioninventarios.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * POJO para respuestas de error estandarizadas de la API.
 * Proporciona información estructurada cuando ocurre una excepción.
 *
 * @author Iscodem
 * @version 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RespuestaError {

    /**
     * Timestamp de cuando ocurrió el error.
     */
    private LocalDateTime timestamp;

    /**
     * Código de estado HTTP del error.
     */
    private int status;

    /**
     * Tipo/nombre del error HTTP.
     */
    private String error;

    /**
     * Mensaje descriptivo del error.
     */
    private String mensaje;

    /**
     * Ruta URI donde ocurrió el error.
     */
    private String ruta;
}
