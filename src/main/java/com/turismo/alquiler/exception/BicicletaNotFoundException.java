// Paquete de excepciones del dominio.
package com.turismo.alquiler.exception;

// Excepcion lanzada cuando no existe una bicicleta con el codigo solicitado.
public class BicicletaNotFoundException extends RuntimeException {
    // Recibe el mensaje especifico del error.
    public BicicletaNotFoundException(String message) {
        // Guarda el mensaje en RuntimeException.
        super(message);
    }
}
