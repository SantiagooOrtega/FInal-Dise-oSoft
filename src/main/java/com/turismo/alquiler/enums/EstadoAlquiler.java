// Paquete de enums: valores cerrados del dominio.
package com.turismo.alquiler.enums;

// Representa el estado del ciclo de vida de un alquiler.
public enum EstadoAlquiler {
    // El alquiler fue iniciado y aun no se ha devuelto la bicicleta.
    EN_CURSO,
    // El alquiler ya fue cerrado y tiene costos calculados.
    FINALIZADO
}
