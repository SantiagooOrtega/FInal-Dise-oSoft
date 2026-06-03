// Paquete de estrategias de cálculo.
package com.turismo.alquiler.service.calculo;

import com.turismo.alquiler.model.VehiculoAlquilable;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Estrategia alternativa de cálculo: aplica un descuento porcentual al costo base.
 * La multa se mantiene igual que en la calculadora estándar.
 *
 * POLIMORFISMO: misma interfaz CalculadoraCosto, comportamiento diferente en
 *   calcularCostoBase(). El servicio puede recibir cualquier implementación
 *   sin cambiar una sola línea de su propio código.
 *
 * REFINAMIENTO: esta clase es un refinamiento de CalculadoraEstandar;
 *   reutiliza el cálculo de multa heredándolo vía composición.
 *
 * USO TÍPICO: inyectar esta calculadora cuando el cliente tiene convenio
 *   corporativo o es usuario frecuente.
 */
public class CalculadoraConDescuento implements CalculadoraCosto {

    // La calculadora estándar se usa para delegar el cálculo de multa.
    private final CalculadoraEstandar base = new CalculadoraEstandar();

    // Porcentaje de descuento sobre el costo base (0.0 a 1.0).
    private final double porcentajeDescuento;

    // Constructor: el descuento se configura al crear la calculadora.
    public CalculadoraConDescuento(double porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }

    /**
     * Calcula el costo base aplicando descuento.
     * POLIMORFISMO: misma firma que CalculadoraEstandar, resultado diferente.
     */
    @Override
    public BigDecimal calcularCostoBase(VehiculoAlquilable vehiculo,
                                        LocalDateTime horaInicio,
                                        LocalDateTime horaFinReal) {
        // Calcula el costo estándar primero.
        BigDecimal costoBase = base.calcularCostoBase(vehiculo, horaInicio, horaFinReal);
        // Aplica el descuento: si descuento = 0.10, el cliente paga el 90%.
        BigDecimal factor = BigDecimal.valueOf(1.0 - porcentajeDescuento);
        return costoBase.multiply(factor);
    }

    /**
     * La multa no tiene descuento: se delega a la calculadora base.
     * Esto refleja la política de que las penalizaciones no se reducen.
     */
    @Override
    public BigDecimal calcularMulta(VehiculoAlquilable vehiculo,
                                    LocalDateTime horaFinEstimada,
                                    LocalDateTime horaFinReal) {
        return base.calcularMulta(vehiculo, horaFinEstimada, horaFinReal);
    }
}
