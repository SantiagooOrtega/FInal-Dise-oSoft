// Paquete de estrategias de cálculo de costos.
package com.turismo.alquiler.service.calculo;

import com.turismo.alquiler.model.VehiculoAlquilable;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Interfaz que define el contrato para cualquier estrategia de cálculo de costo.
 *
 * POLIMORFISMO por interfaz: el sistema puede tener múltiples implementaciones
 * (estándar, con descuento, promocional) que se intercambian sin cambiar el servicio.
 *
 * ABSTRACCIÓN: oculta los detalles del cálculo detrás de una firma simple.
 * MODULARIDAD: permite agregar nuevas estrategias de cobro sin modificar código existente.
 */
public interface CalculadoraCosto {

    /**
     * Calcula el costo base del alquiler.
     * Tiempo real redondeado al alza × tarifa del vehículo.
     *
     * @param vehiculo     Vehículo alquilado (polimórfico: puede ser Bicicleta, Patineta…)
     * @param horaInicio   Momento en que inició el alquiler.
     * @param horaFinReal  Momento en que se devolvió el vehículo.
     * @return Costo base en BigDecimal para precisión monetaria.
     */
    BigDecimal calcularCostoBase(VehiculoAlquilable vehiculo,
                                 LocalDateTime horaInicio,
                                 LocalDateTime horaFinReal);

    /**
     * Calcula la multa por devolución tardía.
     * 50% de la tarifa/hora × horas de retraso redondeadas al alza.
     *
     * @param vehiculo          Vehículo alquilado.
     * @param horaFinEstimada   Hora acordada de devolución.
     * @param horaFinReal       Hora real de devolución.
     * @return Multa o BigDecimal.ZERO si no hay retraso.
     */
    BigDecimal calcularMulta(VehiculoAlquilable vehiculo,
                             LocalDateTime horaFinEstimada,
                             LocalDateTime horaFinReal);
}
