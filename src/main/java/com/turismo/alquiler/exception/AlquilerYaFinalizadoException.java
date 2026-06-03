// Paquete de excepciones del dominio.
package com.turismo.alquiler.exception;

// Excepcion lanzada cuando se intenta finalizar un alquiler que ya esta FINALIZADO.
public class AlquilerYaFinalizadoException extends RuntimeException {
    // Recibe el mensaje descriptivo del conflicto.
    public AlquilerYaFinalizadoException(String message) {
        // Guarda el mensaje en la clase base RuntimeException.
        super(message);
    }
}
