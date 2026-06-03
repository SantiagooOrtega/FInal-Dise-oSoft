// Paquete de estrategias de cálculo.
package com.turismo.alquiler.service.calculo;

import com.turismo.alquiler.model.VehiculoAlquilable;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Implementación estándar de CalculadoraCosto.
 * Aplica las reglas de negocio RN-02 y RN-03 del caso de estudio.
 *
 * POLIMORFISMO: Implementa CalculadoraCosto. Si en el futuro se necesita
 *   una CalculadoraConDescuento o CalculadoraTemporada, solo se crea otra
 *   clase que implemente la misma interfaz y se inyecta sin tocar el servicio.
 *
 * HERENCIA INDIRECTA: Recibe un VehiculoAlquilable; al llamar vehiculo.getTarifaHora()
 *   se ejecuta el método polimórfico de la subclase concreta (Bicicleta, Patineta…).
 */
@Component
public class CalculadoraEstandar implements CalculadoraCosto {

    /**
     * RN-02: costo base = horas reales redondeadas al alza × tarifa del vehículo.
     * El polimorfismo actúa aquí: vehiculo.calcularCostoBase() llama internamente
     * a vehiculo.getTarifaHora(), que cada subclase implementa diferente.
     */
    @Override
    public BigDecimal calcularCostoBase(VehiculoAlquilable vehiculo,
                                        LocalDateTime horaInicio,
                                        LocalDateTime horaFinReal) {
        // Calcula minutos transcurridos y los convierte en horas decimales.
        double duracionHoras = Duration.between(horaInicio, horaFinReal).toMinutes() / 60.0;
        // Redondeo al alza: 1h10min → 2h (RN-02).
        long horasRedondeadas = (long) Math.ceil(duracionHoras);
        // Delega la multiplicación a VehiculoAlquilable, que usa getTarifaHora() polimórfico.
        return vehiculo.calcularCostoBase(horasRedondeadas);
    }

    /**
     * RN-03: multa = horas de retraso redondeadas al alza × 50% de la tarifa.
     * Sin retraso → BigDecimal.ZERO.
     */
    @Override
    public BigDecimal calcularMulta(VehiculoAlquilable vehiculo,
                                    LocalDateTime horaFinEstimada,
                                    LocalDateTime horaFinReal) {
        // Si devolvió a tiempo o antes, no hay multa.
        if (!horaFinReal.isAfter(horaFinEstimada)) {
            return BigDecimal.ZERO;
        }
        // Minutos de retraso redondeados al alza a horas completas.
        double minutosRetraso = Duration.between(horaFinEstimada, horaFinReal).toMinutes();
        long   horasRetraso   = (long) Math.ceil(minutosRetraso / 60.0);
        // 50% de la tarifa/hora del vehículo — usa getTarifaHora() polimórfico.
        BigDecimal multaPorHora = vehiculo.getTarifaHora()
                                          .divide(BigDecimal.valueOf(2));
        return multaPorHora.multiply(BigDecimal.valueOf(horasRetraso));
    }
}
