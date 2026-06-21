package com.iscodem.gestioninventarios.exception;

/**
 * Excepción personalizada para indicar que un recurso no fue encontrado.
 * Se lanza cuando se intenta acceder a un producto que no existe.
 *
 * @author Iscodem
 * @version 1.0.0
 */
public class RecursoNoEncontradoException extends RuntimeException {

    /**
     * Constructor con mensaje de error.
     *
     * @param mensaje Mensaje descriptivo del error
     */
    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }

    /**
     * Constructor con mensaje y causa raíz.
     *
     * @param mensaje Mensaje descriptivo del error
     * @param causa   Causa original de la excepción
     */
    public RecursoNoEncontradoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
