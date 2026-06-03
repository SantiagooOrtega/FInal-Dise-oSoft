// Paquete de DTOs: objetos usados para recibir datos por JSON.
package com.turismo.alquiler.dto;

// Valida valor numerico minimo.
import jakarta.validation.constraints.Min;
// Valida texto obligatorio.
import jakarta.validation.constraints.NotBlank;
// Valida objeto obligatorio.
import jakarta.validation.constraints.NotNull;

// Tipo de dato para fecha y hora.
import java.time.LocalDateTime;

// DTO que representa el JSON para iniciar un alquiler.
public class CrearAlquilerRequest {

    // Codigo de la bicicleta que se quiere alquilar.
    @NotBlank(message = "El codigo de la bicicleta es requerido")
    private String codigoBicicleta;

    // Nombre del cliente que alquila.
    @NotBlank(message = "El nombre del cliente es requerido")
    private String cliente;

    // Fecha y hora en la que inicia el alquiler.
    @NotNull(message = "La hora de inicio es requerida")
    private LocalDateTime horaInicio;

    // Duracion estimada en horas; minimo 1.
    @Min(value = 1, message = "La duracion estimada debe ser mayor a 0")
    private int duracionEstimadaHoras;

    public CrearAlquilerRequest() {
    }

    public CrearAlquilerRequest(String codigoBicicleta, String cliente,
                                LocalDateTime horaInicio, int duracionEstimadaHoras) {
        this.codigoBicicleta = codigoBicicleta;
        this.cliente = cliente;
        this.horaInicio = horaInicio;
        this.duracionEstimadaHoras = duracionEstimadaHoras;
    }

    public String getCodigoBicicleta() {
        return codigoBicicleta;
    }

    public void setCodigoBicicleta(String codigoBicicleta) {
        this.codigoBicicleta = codigoBicicleta;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public LocalDateTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalDateTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public int getDuracionEstimadaHoras() {
        return duracionEstimadaHoras;
    }

    public void setDuracionEstimadaHoras(int duracionEstimadaHoras) {
        this.duracionEstimadaHoras = duracionEstimadaHoras;
    }
}
