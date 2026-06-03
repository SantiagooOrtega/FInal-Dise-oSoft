// Paquete de enums: valores permitidos por el dominio.
package com.turismo.alquiler.enums;

// Representa el estado operativo de una bicicleta.
public enum EstadoBicicleta {
    // Puede ser alquilada.
    DISPONIBLE,
    // Esta ocupada en un alquiler activo.
    ALQUILADA,
    // No se puede alquilar porque esta en revision o reparacion.
    EN_MANTENIMIENTO
}
