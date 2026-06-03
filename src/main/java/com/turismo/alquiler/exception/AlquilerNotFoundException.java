// Paquete de excepciones del dominio.
package com.turismo.alquiler.exception;

// Excepcion lanzada cuando no existe un alquiler con el id solicitado.
public class AlquilerNotFoundException extends RuntimeException {
    // Recibe el mensaje especifico del error.
    public AlquilerNotFoundException(String message) {
        // Entrega el mensaje a RuntimeException para que pueda consultarse con getMessage().
        super(message);
    }
}
