// Paquete model: jerarquía de vehículos del dominio.
package com.turismo.alquiler.model;

import com.turismo.alquiler.enums.EstadoBicicleta;
import com.turismo.alquiler.enums.TipoBicicleta;

import java.math.BigDecimal;

/**
 * Representa una Bicicleta como vehículo alquilable concreto.
 *
 * HERENCIA:     Extiende VehiculoAlquilable heredando código, estado, tipo
 *               y los métodos concretos estaDisponible() y calcularCostoBase().
 * POLIMORFISMO: Sobreescribe getTarifaHora() y getDescripcion() con
 *               comportamiento específico para bicicletas.
 *
 * NOTA: Esta clase del modelo (model) es diferente a la entidad de MongoDB (entity).
 *       El modelo encapsula reglas de dominio puras; la entidad maneja persistencia.
 *       El servicio BicicletaService los coordina.
 */
public class BicicletaAlquilable extends VehiculoAlquilable {

    // ── Constructor ────────────────────────────────────────────────────────
    public BicicletaAlquilable(String codigo, TipoBicicleta tipo, EstadoBicicleta estado) {
        // Llama al constructor de la superclase para inicializar los campos comunes.
        super(codigo, tipo, estado);
    }

    // Constructor vacío por compatibilidad.
    public BicicletaAlquilable() {
        super();
    }

    // ── Polimorfismo: sobreescritura de métodos abstractos ─────────────────

    /**
     * Devuelve la tarifa por hora según el TipoBicicleta.
     * POLIMORFISMO: este método tiene una implementación distinta en cada
     * subclase de VehiculoAlquilable (hoy BicicletaAlquilable).
     *
     * Para bicicletas la tarifa viene directamente del enum TipoBicicleta.
     */
    @Override
    public BigDecimal getTarifaHora() {
        // Delega en el enum: cada TipoBicicleta conoce su propia tarifa.
        return BigDecimal.valueOf(tipo.getTarifaPorHora());
    }

    /**
     * Descripción legible del vehículo para logs, errores y respuestas.
     * POLIMORFISMO: otra subclase de VehiculoAlquilable daría su propia descripción.
     */
    @Override
    public String getDescripcion() {
        // Construye la descripción combinando tipo en minúsculas y la palabra "bicicleta".
        return "Bicicleta " + tipo.name().charAt(0)
             + tipo.name().substring(1).toLowerCase();
    }
}
