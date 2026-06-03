// Paquete model: jerarquía de vehículos del dominio.
package com.turismo.alquiler.model;

import com.turismo.alquiler.enums.EstadoBicicleta;
import com.turismo.alquiler.enums.TipoBicicleta;

import java.math.BigDecimal;

/**
 * Representa una Patineta como vehículo alquilable.
 *
 * HERENCIA:     Extiende VehiculoAlquilable igual que BicicletaAlquilable,
 *               reutilizando todos los atributos y métodos comunes.
 * POLIMORFISMO: Sobreescribe getTarifaHora() con una tarifa fija de $2.000/h
 *               y getDescripcion() con texto específico para patinetas.
 *
 * Esta clase ilustra el poder del polimorfismo: el sistema puede tratar
 * Bicicletas y Patinetas de la misma manera a través de VehiculoAlquilable,
 * pero cada una calcula su tarifa de forma diferente.
 */
public class PatinetaAlquilable extends VehiculoAlquilable {

    // Tarifa fija por hora para cualquier patineta.
    private static final BigDecimal TARIFA_PATINETA = BigDecimal.valueOf(2000);

    // ── Constructor ────────────────────────────────────────────────────────
    public PatinetaAlquilable(String codigo, TipoBicicleta tipo, EstadoBicicleta estado) {
        super(codigo, tipo, estado);
    }

    public PatinetaAlquilable() {
        super();
    }

    // ── Polimorfismo: sobreescritura de métodos abstractos ─────────────────

    /**
     * Tarifa de patineta: siempre $2.000/hora, independiente del tipo.
     * POLIMORFISMO: misma firma que en BicicletaAlquilable, comportamiento distinto.
     */
    @Override
    public BigDecimal getTarifaHora() {
        return TARIFA_PATINETA;
    }

    /**
     * Descripción específica para patinetas.
     * POLIMORFISMO: mismo método, diferente resultado.
     */
    @Override
    public String getDescripcion() {
        return "Patineta eléctrica urbana";
    }
}
