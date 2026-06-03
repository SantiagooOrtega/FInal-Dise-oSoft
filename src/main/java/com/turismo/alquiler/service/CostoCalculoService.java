// Paquete de servicios: encapsula fórmulas de costos.
package com.turismo.alquiler.service;

import com.turismo.alquiler.enums.TipoBicicleta;
import com.turismo.alquiler.model.BicicletaAlquilable;
import com.turismo.alquiler.model.VehiculoAlquilable;
import com.turismo.alquiler.service.calculo.CalculadoraEstandar;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Servicio de cálculo de costos — mantiene compatibilidad con los tests existentes
 * y además demuestra el uso de la nueva jerarquía de clases (HERENCIA + POLIMORFISMO).
 *
 * REFINAMIENTO: esta clase coordina y delega en CalculadoraEstandar cuando
 * se trabaja con el modelo de dominio, pero también expone los métodos originales
 * para que los tests existentes sigan funcionando sin cambios.
 */
@Service
public class CostoCalculoService {

    // Calculadora polimórfica del dominio.
    @Autowired
    private CalculadoraEstandar calculadoraEstandar;

    // ── Métodos originales (mantienen compatibilidad con tests existentes) ──

    /**
     * RN-02: tiempo real redondeado al alza × tarifa por hora.
     * Conservado para compatibilidad con CostoCalculoServiceTest.
     */
    public BigDecimal calcularCostoBase(LocalDateTime horaInicio, LocalDateTime horaFinReal,
                                        TipoBicicleta tipo) {
        double duracionHoras = Duration.between(horaInicio, horaFinReal).toMinutes() / 60.0;
        long   horasRedondeadas = (long) Math.ceil(duracionHoras);
        return BigDecimal.valueOf(horasRedondeadas * tipo.getTarifaPorHora());
    }

    /**
     * RN-03: 50% de tarifa por horas de retraso redondeadas al alza.
     * Conservado para compatibilidad con CostoCalculoServiceTest.
     */
    public BigDecimal calcularMulta(LocalDateTime horaFinEstimada, LocalDateTime horaFinReal,
                                    TipoBicicleta tipo) {
        if (!horaFinReal.isAfter(horaFinEstimada)) {
            return BigDecimal.ZERO;
        }
        double minutosRetraso = Duration.between(horaFinEstimada, horaFinReal).toMinutes();
        long   horasRetraso   = (long) Math.ceil(minutosRetraso / 60.0);
        long   multaPorHora   = (long) (tipo.getTarifaPorHora() * 0.5);
        return BigDecimal.valueOf(horasRetraso * multaPorHora);
    }

    // Suma costo base y multa.
    public BigDecimal calcularCostoTotal(BigDecimal costoBase, BigDecimal multa) {
        return costoBase.add(multa != null ? multa : BigDecimal.ZERO);
    }

    // ── Métodos nuevos que usan HERENCIA + POLIMORFISMO ────────────────────

    /**
     * Calcula el costo base usando el modelo de dominio (VehiculoAlquilable).
     * POLIMORFISMO: vehiculo.getTarifaHora() se ejecuta en la subclase concreta.
     * Permite que en el futuro se calculen costos de Patinetas, Scooters, etc.
     */
    public BigDecimal calcularCostoBaseDesdeVehiculo(VehiculoAlquilable vehiculo,
                                                      LocalDateTime horaInicio,
                                                      LocalDateTime horaFinReal) {
        return calculadoraEstandar.calcularCostoBase(vehiculo, horaInicio, horaFinReal);
    }

    /**
     * Calcula la multa usando el modelo de dominio.
     * POLIMORFISMO: vehiculo.getTarifaHora() es el método sobreescrito de la subclase.
     */
    public BigDecimal calcularMultaDesdeVehiculo(VehiculoAlquilable vehiculo,
                                                  LocalDateTime horaFinEstimada,
                                                  LocalDateTime horaFinReal) {
        return calculadoraEstandar.calcularMulta(vehiculo, horaFinEstimada, horaFinReal);
    }

    /**
     * Método utilitario que demuestra polimorfismo:
     * construye un BicicletaAlquilable y calcula el costo total en un solo paso.
     * Útil para cotizaciones rápidas.
     */
    public BigDecimal cotizarAlquiler(TipoBicicleta tipo,
                                       LocalDateTime horaInicio,
                                       LocalDateTime horaFinReal,
                                       LocalDateTime horaFinEstimada) {
        // HERENCIA: BicicletaAlquilable extiende VehiculoAlquilable.
        // POLIMORFISMO: getTarifaHora() devuelve la tarifa según el enum TipoBicicleta.
        VehiculoAlquilable vehiculo = new BicicletaAlquilable(
            "COTIZACION", tipo, com.turismo.alquiler.enums.EstadoBicicleta.DISPONIBLE
        );
        BigDecimal base  = calculadoraEstandar.calcularCostoBase(vehiculo, horaInicio, horaFinReal);
        BigDecimal multa = calculadoraEstandar.calcularMulta(vehiculo, horaFinEstimada, horaFinReal);
        return calcularCostoTotal(base, multa);
    }
}
