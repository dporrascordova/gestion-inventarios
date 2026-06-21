package com.iscodem.gestioninventarios.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

/**
 * Controlador de excepciones global para toda la aplicación.
 * Intercepta y maneja las excepciones de forma centralizada,
 * retornando respuestas JSON estandarizadas.
 *
 * @author Iscodem
 * @version 1.0.0
 */
@RestControllerAdvice
@Slf4j
public class ControladorExcepcionesGlobal {

    /**
     * Maneja excepciones de recursos no encontrados.
     *
     * @param ex      Excepción RecursoNoEncontradoException
     * @param request Solicitud HTTP original
     * @return Respuesta de error con estado 404
     */
    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<RespuestaError> manejarRecursoNoEncontrado(
            RecursoNoEncontradoException ex,
            HttpServletRequest request) {

        log.error("Recurso no encontrado: {}", ex.getMessage());

        RespuestaError respuesta = RespuestaError.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value())
                .error("Not Found")
                .mensaje(ex.getMessage())
                .ruta(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(respuesta);
    }

    /**
     * Maneja excepciones de validación de argumentos.
     *
     * @param ex      Excepción de validación de Spring
     * @param request Solicitud HTTP original
     * @return Respuesta de error con estado 400 y detalles de validación
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RespuestaError> manejarErroresValidacion(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        String mensajeDetallado = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("; "));

        log.error("Error de validación: {}", mensajeDetallado);

        RespuestaError respuesta = RespuestaError.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error("Bad Request")
                .mensaje("Error de validación: " + mensajeDetallado)
                .ruta(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuesta);
    }

    /**
     * Maneja excepciones genéricas no controladas.
     *
     * @param ex      Excepción genérica
     * @param request Solicitud HTTP original
     * @return Respuesta de error con estado 500
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<RespuestaError> manejarExcepcionGeneral(
            Exception ex,
            HttpServletRequest request) {

        log.error("Error interno del servidor: ", ex);

        RespuestaError respuesta = RespuestaError.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .error("Internal Server Error")
                .mensaje("Ocurrió un error interno en el servidor")
                .ruta(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(respuesta);
    }
}
