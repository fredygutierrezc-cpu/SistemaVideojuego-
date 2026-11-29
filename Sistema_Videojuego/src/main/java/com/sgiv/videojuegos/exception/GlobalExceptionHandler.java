
package com.sgiv.videojuegos.exception;

import jakarta.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // Errores de Jakarta Validation
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> manejarValidacion(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        Map<String, String> campos = new LinkedHashMap<>();

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(error -> campos.merge(
                        error.getField(),
                        error.getDefaultMessage() != null
                                ? error.getDefaultMessage()
                                : "Valor no valido",
                        (anterior, nuevo) -> anterior + "; " + nuevo));

        return construirRespuesta(
                HttpStatus.BAD_REQUEST,
                "Error de validacion",
                "Revise los campos enviados",
                request,
                campos);
    }

    // JSON incorrecto o valores incompatibles
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> manejarJsonIncorrecto(
            HttpMessageNotReadableException ex,
            HttpServletRequest request) {

        return construirRespuesta(
                HttpStatus.BAD_REQUEST,
                "Solicitud incorrecta",
                "El JSON contiene datos invalidos o incompatibles",
                request,
                Map.of());
    }

    // Parametros incorrectos en la URL
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> manejarTipoIncorrecto(
            MethodArgumentTypeMismatchException ex,
            HttpServletRequest request) {

        return construirRespuesta(
                HttpStatus.BAD_REQUEST,
                "Parametro incorrecto",
                "El parametro " + ex.getName() + " no es valido",
                request,
                Map.of());
    }

    // Conflictos de integridad en PostgreSQL
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> manejarIntegridad(
            DataIntegrityViolationException ex,
            HttpServletRequest request) {

        logger.warn("Conflicto de integridad en {}", request.getRequestURI());

        return construirRespuesta(
                HttpStatus.CONFLICT,
                "Conflicto de datos",
                "La operacion incumple una restriccion de la base de datos",
                request,
                Map.of());
    }

    // Errores de negocio conocidos temporalmente
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> manejarArgumentoIncorrecto(
            IllegalArgumentException ex,
            HttpServletRequest request) {

        return construirRespuesta(
                HttpStatus.BAD_REQUEST,
                "Solicitud incorrecta",
                "Los argumentos enviados no son validos",
                request,
                Map.of());
    }
    
    // Recursos que no existen
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> manejarRecursoNoEncontrado(
            ResourceNotFoundException ex,
            HttpServletRequest request) {

        return construirRespuesta(
                HttpStatus.NOT_FOUND,
                "Recurso no encontrado",
                ex.getMessage(),
                request,
                Map.of());
    }

    // Conflictos y registros duplicados
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorResponse> manejarConflicto(
            ConflictException ex,
            HttpServletRequest request) {

        return construirRespuesta(
                HttpStatus.CONFLICT,
                "Conflicto de datos",
                ex.getMessage(),
                request,
                Map.of());
    }

    // Incumplimiento de reglas de negocio
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> manejarReglaNegocio(
            BusinessException ex,
            HttpServletRequest request) {

        return construirRespuesta(
                HttpStatus.BAD_REQUEST,
                "Error de negocio",
                ex.getMessage(),
                request,
                Map.of());
    }
    // Errores inesperados del servidor
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> manejarErrorGeneral(
            Exception ex,
            HttpServletRequest request) {

        logger.error(
                "Error inesperado en " + request.getRequestURI(),
                ex);

        return construirRespuesta(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Error interno del servidor",
                "Ocurrio un error inesperado",
                request,
                Map.of());
    }

    // Metodo reutilizable para construir respuestas
    private ResponseEntity<ErrorResponse> construirRespuesta(
            HttpStatus status,
            String error,
            String mensaje,
            HttpServletRequest request,
            Map<String, String> campos) {

        ErrorResponse respuesta = new ErrorResponse(
                status.value(),
                error,
                mensaje,
                request.getRequestURI(),
                campos);

        return ResponseEntity
                .status(status)
                .body(respuesta);
    }
}
