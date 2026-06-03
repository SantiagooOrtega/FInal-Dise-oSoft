// Paquete de enums: valores fijos del dominio.
package com.turismo.alquiler.enums;

// Enum que define tipos de bicicleta y su tarifa por hora.
public enum TipoBicicleta {
    // Bicicleta urbana con tarifa de 3500 por hora.
    URBANA(3500),
    // Bicicleta de montana con tarifa de 5000 por hora.
    MONTAÑA(5000),
    // Bicicleta electrica con tarifa de 7500 por hora.
    ELÉCTRICA(7500);

    // Tarifa cobrada por cada hora o fraccion redondeada.
    private final int tarifaPorHora;

    // Constructor privado del enum: cada valor define su propia tarifa.
    TipoBicicleta(int tarifaPorHora) {
        // Guarda la tarifa recibida.
        this.tarifaPorHora = tarifaPorHora;
    }

    // Permite consultar la tarifa desde servicios de negocio.
    public int getTarifaPorHora() {
        // Devuelve la tarifa asociada al tipo.
        return tarifaPorHora;
    }
}
