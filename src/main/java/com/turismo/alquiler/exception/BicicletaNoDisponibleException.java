// Paquete de excepciones del dominio.
package com.turismo.alquiler.exception;

// Excepcion lanzada cuando la bicicleta existe, pero no esta DISPONIBLE.
public class BicicletaNoDisponibleException extends RuntimeException {
    // Recibe el mensaje que explica por que no se puede alquilar.
    public BicicletaNoDisponibleException(String message) {
        // Pasa el mensaje a RuntimeException.
        super(message);
    }
}
