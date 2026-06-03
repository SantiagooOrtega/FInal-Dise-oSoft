// Paquete de DTOs de respuesta.
package com.turismo.alquiler.dto;

// Fecha y hora del error.
import java.time.LocalDateTime;

// DTO comun para devolver errores de forma consistente.
public class ErrorResponse {
    // Codigo HTTP numerico, por ejemplo 404.
    private int status;
    // Mensaje legible para explicar el error.
    private String message;
    // Momento en que se genero la respuesta de error.
    private LocalDateTime timestamp;

    public ErrorResponse() {
    }

    // Constructor usado por el manejador global de excepciones.
    public ErrorResponse(int status, String message) {
        // Guarda codigo HTTP.
        this.status = status;
        // Guarda mensaje de error.
        this.message = message;
        // Asigna fecha y hora actual.
        this.timestamp = LocalDateTime.now();
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
