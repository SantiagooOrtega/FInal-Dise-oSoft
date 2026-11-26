// Paquete model: contiene la jerarquía de clases del dominio (herencia).
package com.turismo.alquiler.model;

// Tipos de bicicleta con sus tarifas.
import com.turismo.alquiler.enums.EstadoBicicleta;
import com.turismo.alquiler.enums.TipoBicicleta;

import java.math.BigDecimal;

/**
 * Clase base abstracta que representa cualquier vehículo alquilable
 * en el sistema de turismo urbano.
 *
 * ABSTRACCIÓN: Define el contrato común para todos los vehículos.
 * HERENCIA:    Bicicleta extiende esta clase heredando código y comportamiento.
 * POLIMORFISMO: getTarifaHora() y getDescripcion() son sobreescritos por cada subclase.
 */
public abstract class VehiculoAlquilable {

    // ── Atributos comunes a cualquier vehículo alquilable ──────────────────
    // El código único de negocio (BIC-001, PAT-001, etc.)
    protected String codigo;
    // Estado operativo: DISPONIBLE, ALQUILADA, EN_MANTENIMIENTO.
    protected EstadoBicicleta estado;
    // El tipo determina la tarifa; cada subclase lo interpreta a su manera.
    protected TipoBicicleta tipo;

    // ── Constructor ────────────────────────────────────────────────────────
    // Inicializa los campos comunes que toda subclase debe proveer.
    public VehiculoAlquilable(String codigo, TipoBicicleta tipo, EstadoBicicleta estado) {
        this.codigo = codigo;
        this.tipo   = tipo;
        this.estado = estado;
    }

    // Constructor vacío requerido por algunas integraciones y tests.
    public VehiculoAlquilable() {}

    // ── Métodos abstractos (POLIMORFISMO) ──────────────────────────────────

    /**
     * Devuelve la tarifa por hora en pesos.
     * Cada subclase la calcula según sus propias reglas de negocio.
     * POLIMORFISMO: cada subclase de VehiculoAlquilable puede tener una fórmula distinta.
     */
    public abstract BigDecimal getTarifaHora();

    /**
     * Devuelve una descripción amigable del vehículo.
     * Cada tipo de vehículo tiene su propia representación textual.
     */
    public abstract String getDescripcion();

    // ── Métodos concretos heredados por todas las subclases ────────────────

    /**
     * Indica si el vehículo puede ser alquilado ahora mismo.
     * Regla común a todos los vehículos: solo si está DISPONIBLE.
     */
    public boolean estaDisponible() {
        return EstadoBicicleta.DISPONIBLE.equals(this.estado);
    }

    /**
     * Calcula el costo base de un alquiler dado un número de horas.
     * Método concreto reutilizado por todas las subclases.
     * Llama a getTarifaHora() que es polimórfico.
     */
    public BigDecimal calcularCostoBase(long horasRedondeadas) {
        return getTarifaHora().multiply(BigDecimal.valueOf(horasRedondeadas));
    }

    // ── Getters y Setters ──────────────────────────────────────────────────

    public String getCodigo()            { return codigo; }
    public void   setCodigo(String c)    { this.codigo = c; }

    public EstadoBicicleta getEstado()         { return estado; }
    public void            setEstado(EstadoBicicleta e) { this.estado = e; }

    public TipoBicicleta getTipo()            { return tipo; }
    public void          setTipo(TipoBicicleta t) { this.tipo = t; }

    // toString para facilitar depuración.
    @Override
    public String toString() {
        return getDescripcion() + " [" + codigo + "] — estado: " + estado;
    }
}
