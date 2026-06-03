// Paquete de DTOs.
package com.turismo.alquiler.dto;

// Valida que la fecha no sea null.
import jakarta.validation.constraints.NotNull;

// Tipo de dato para fecha y hora.
import java.time.LocalDateTime;

// DTO que representa el JSON para finalizar un alquiler.
public class FinalizarAlquilerRequest {

    // Hora real en que el cliente devuelve la bicicleta.
    @NotNull(message = "La hora de fin real es requerida")
    private LocalDateTime horaFinReal;

    public FinalizarAlquilerRequest() {
    }

    public FinalizarAlquilerRequest(LocalDateTime horaFinReal) {
        this.horaFinReal = horaFinReal;
    }

    public LocalDateTime getHoraFinReal() {
        return horaFinReal;
    }

    public void setHoraFinReal(LocalDateTime horaFinReal) {
        this.horaFinReal = horaFinReal;
    }
}
