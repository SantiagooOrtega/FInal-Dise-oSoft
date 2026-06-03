// Paquete de DTOs: modelos de datos que se exponen por JSON.
package com.turismo.alquiler.dto;

// Estado publico del alquiler.
import com.turismo.alquiler.enums.EstadoAlquiler;

// BigDecimal para valores monetarios.
import java.math.BigDecimal;
// Tipo de dato para fechas y horas.
import java.time.LocalDateTime;

// DTO de respuesta para alquileres.
public class AlquilerDTO {
    // Id del alquiler.
    private String id;
    // Codigo de la bicicleta alquilada.
    private String codigoBicicleta;
    // Nombre del cliente.
    private String cliente;
    // Fecha y hora de inicio.
    private LocalDateTime horaInicio;
    // Fecha y hora estimada de devolucion.
    private LocalDateTime horaFinEstimada;
    // Fecha y hora real de devolucion; null si sigue en curso.
    private LocalDateTime horaFinReal;
    // Duracion real en horas decimales.
    private double duracionRealHoras;
    // Costo sin multa.
    private BigDecimal costoBase;
    // Multa por retraso.
    private BigDecimal multa;
    // Total a pagar.
    private BigDecimal costoTotal;
    // Estado del alquiler.
    private EstadoAlquiler estado;
    // Fecha en que se creo el registro.
    private LocalDateTime fechaCreacion;

    public AlquilerDTO() {
    }

    public AlquilerDTO(String id, String codigoBicicleta, String cliente,
                       LocalDateTime horaInicio, LocalDateTime horaFinEstimada,
                       LocalDateTime horaFinReal, double duracionRealHoras,
                       BigDecimal costoBase, BigDecimal multa, BigDecimal costoTotal,
                       EstadoAlquiler estado, LocalDateTime fechaCreacion) {
        this.id = id;
        this.codigoBicicleta = codigoBicicleta;
        this.cliente = cliente;
        this.horaInicio = horaInicio;
        this.horaFinEstimada = horaFinEstimada;
        this.horaFinReal = horaFinReal;
        this.duracionRealHoras = duracionRealHoras;
        this.costoBase = costoBase;
        this.multa = multa;
        this.costoTotal = costoTotal;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public LocalDateTime getHoraFinEstimada() {
        return horaFinEstimada;
    }

    public void setHoraFinEstimada(LocalDateTime horaFinEstimada) {
        this.horaFinEstimada = horaFinEstimada;
    }

    public LocalDateTime getHoraFinReal() {
        return horaFinReal;
    }

    public void setHoraFinReal(LocalDateTime horaFinReal) {
        this.horaFinReal = horaFinReal;
    }

    public double getDuracionRealHoras() {
        return duracionRealHoras;
    }

    public void setDuracionRealHoras(double duracionRealHoras) {
        this.duracionRealHoras = duracionRealHoras;
    }

    public BigDecimal getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(BigDecimal costoBase) {
        this.costoBase = costoBase;
    }

    public BigDecimal getMulta() {
        return multa;
    }

    public void setMulta(BigDecimal multa) {
        this.multa = multa;
    }

    public BigDecimal getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(BigDecimal costoTotal) {
        this.costoTotal = costoTotal;
    }

    public EstadoAlquiler getEstado() {
        return estado;
    }

    public void setEstado(EstadoAlquiler estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}
