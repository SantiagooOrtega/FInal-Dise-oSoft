// Paquete de excepciones y manejo de errores.
package com.turismo.alquiler.exception;

// DTO comun para devolver errores.
import com.turismo.alquiler.dto.ErrorResponse;
// Codigos HTTP de Spring.
import org.springframework.http.HttpStatus;
// Respuesta HTTP con estado y cuerpo.
import org.springframework.http.ResponseEntity;
// Excepcion lanzada cuando falla @Valid en un request.
import org.springframework.web.bind.MethodArgumentNotValidException;
// Anotacion que registra metodos que manejan excepciones.
import org.springframework.web.bind.annotation.ExceptionHandler;
// Advice global para todos los controllers REST.
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Collector para unir mensajes de validacion.
import java.util.stream.Collectors;

// Intercepta excepciones lanzadas por controllers y services.
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Maneja bicicleta no encontrada.
    @ExceptionHandler(BicicletaNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleBicicletaNotFound(BicicletaNotFoundException e) {
        // Devuelve 404 con mensaje controlado.
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(new ErrorResponse(404, e.getMessage()));
    }

    // Maneja bicicleta existente pero no disponible para alquilar.
    @ExceptionHandler(BicicletaNoDisponibleException.class)
    public ResponseEntity<ErrorResponse> handleBicicletaNoDisponible(BicicletaNoDisponibleException e) {
        // Devuelve 400 porque la peticion no cumple reglas de negocio.
        return ResponseEntity.badRequest()
            .body(new ErrorResponse(400, e.getMessage()));
    }

    // Maneja alquiler no encontrado.
    @ExceptionHandler(AlquilerNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleAlquilerNotFound(AlquilerNotFoundException e) {
        // Devuelve 404 con detalle.
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(new ErrorResponse(404, e.getMessage()));
    }

    // Maneja intento de finalizar un alquiler ya cerrado.
    @ExceptionHandler(AlquilerYaFinalizadoException.class)
    public ResponseEntity<ErrorResponse> handleAlquilerYaFinalizado(AlquilerYaFinalizadoException e) {
        // Devuelve 409 Conflict porque el estado actual choca con la operacion.
        return ResponseEntity.status(HttpStatus.CONFLICT)
            .body(new ErrorResponse(409, e.getMessage()));
    }

    // Maneja errores de validacion de DTOs.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException e) {
        // Toma todos los mensajes de validacion y los une en una sola cadena.
        String mensaje = e.getBindingResult().getAllErrors().stream()
            .map(error -> error.getDefaultMessage())
            .collect(Collectors.joining(", "));
        // Devuelve 400 con el detalle de validacion.
        return ResponseEntity.badRequest()
            .body(new ErrorResponse(400, "Error de validacion: " + mensaje));
    }

    // Maneja argumentos invalidos lanzados manualmente.
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException e) {
        // Devuelve 400 porque el input no es aceptable.
        return ResponseEntity.badRequest()
            .body(new ErrorResponse(400, e.getMessage()));
    }

    // Captura cualquier excepcion no manejada explicitamente.
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception e) {
        // Imprime el stack trace completo en el log del servidor.
        e.printStackTrace();
        // Devuelve 500 con el mensaje real para facilitar el diagnóstico.
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(new ErrorResponse(500, "Error interno: " + e.getClass().getSimpleName() + " - " + e.getMessage()));
    }
}
