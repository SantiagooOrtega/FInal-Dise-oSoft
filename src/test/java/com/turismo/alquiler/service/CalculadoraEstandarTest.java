package com.turismo.alquiler.service;

import com.turismo.alquiler.enums.EstadoBicicleta;
import com.turismo.alquiler.enums.TipoBicicleta;
import com.turismo.alquiler.model.BicicletaAlquilable;
import com.turismo.alquiler.model.VehiculoAlquilable;
import com.turismo.alquiler.service.calculo.CalculadoraCosto;
import com.turismo.alquiler.service.calculo.CalculadoraEstandar;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Pruebas de las reglas de cobro (RN-02 costo base y RN-03 multa)
 * sobre la estrategia real que usa AlquilerService: CalculadoraEstandar.
 */
class CalculadoraEstandarTest {

    private final CalculadoraCosto calculadora = new CalculadoraEstandar();

    private VehiculoAlquilable bicicleta(TipoBicicleta tipo) {
        return new BicicletaAlquilable("BIC-TEST", tipo, EstadoBicicleta.DISPONIBLE);
    }

    private void assertMonto(long esperado, BigDecimal real) {
        assertEquals(0, BigDecimal.valueOf(esperado).compareTo(real),
            "Se esperaba " + esperado + " pero fue " + real);
    }

    @Test
    void testCalcularCostoBaseRedondeAlza() {
        // 1h 10min debe redondearse a 2 horas
        LocalDateTime inicio = LocalDateTime.of(2026, 4, 28, 10, 0);
        LocalDateTime fin = LocalDateTime.of(2026, 4, 28, 11, 10);

        BigDecimal costo = calculadora.calcularCostoBase(bicicleta(TipoBicicleta.URBANA), inicio, fin);

        assertMonto(7000, costo); // 2 horas × $3.500
    }

    @Test
    void testCalcularCostoBaseExacto() {
        // 2h exactas
        LocalDateTime inicio = LocalDateTime.of(2026, 4, 28, 10, 0);
        LocalDateTime fin = LocalDateTime.of(2026, 4, 28, 12, 0);

        BigDecimal costo = calculadora.calcularCostoBase(bicicleta(TipoBicicleta.MONTAÑA), inicio, fin);

        assertMonto(10000, costo); // 2 horas × $5.000
    }

    @Test
    void testCalcularCostoBase3HorasYMedia() {
        // 3h 30min redondeado = 4 horas
        LocalDateTime inicio = LocalDateTime.of(2026, 4, 28, 10, 0);
        LocalDateTime fin = LocalDateTime.of(2026, 4, 28, 13, 30);

        BigDecimal costo = calculadora.calcularCostoBase(bicicleta(TipoBicicleta.ELÉCTRICA), inicio, fin);

        assertMonto(30000, costo); // 4 horas × $7.500
    }

    @Test
    void testCalcularMultaPorRetraso() {
        // Estimada 2h, devuelta a las 3h 20min → retraso 1h 20min → ceil = 2h
        LocalDateTime estimada = LocalDateTime.of(2026, 4, 28, 10, 0).plusHours(2);
        LocalDateTime real = LocalDateTime.of(2026, 4, 28, 10, 0).plusHours(3).plusMinutes(20);

        BigDecimal multa = calculadora.calcularMulta(bicicleta(TipoBicicleta.MONTAÑA), estimada, real);

        // 2 horas × ($5.000 × 50%) = $5.000
        assertMonto(5000, multa);
    }

    @Test
    void testCalcularMultaSinRetraso() {
        LocalDateTime estimada = LocalDateTime.of(2026, 4, 28, 12, 0);
        LocalDateTime real = LocalDateTime.of(2026, 4, 28, 11, 0);

        BigDecimal multa = calculadora.calcularMulta(bicicleta(TipoBicicleta.URBANA), estimada, real);

        assertMonto(0, multa);
    }

    @Test
    void testCalcularMultaExactamente() {
        LocalDateTime estimada = LocalDateTime.of(2026, 4, 28, 12, 0);
        LocalDateTime real = LocalDateTime.of(2026, 4, 28, 12, 0);

        BigDecimal multa = calculadora.calcularMulta(bicicleta(TipoBicicleta.URBANA), estimada, real);

        assertMonto(0, multa);
    }

    @Test
    void testCostoTotalConMulta() {
        // URBANA 4h + 2h de retraso: 14.000 + 3.500 = 17.500
        LocalDateTime inicio = LocalDateTime.of(2026, 4, 28, 8, 0);
        LocalDateTime estimada = LocalDateTime.of(2026, 4, 28, 10, 0);
        LocalDateTime real = LocalDateTime.of(2026, 4, 28, 12, 0);
        VehiculoAlquilable urbana = bicicleta(TipoBicicleta.URBANA);

        BigDecimal total = calculadora.calcularCostoBase(urbana, inicio, real)
            .add(calculadora.calcularMulta(urbana, estimada, real));

        assertMonto(17500, total);
    }

    @Test
    void testCostoTotalSinMulta() {
        LocalDateTime inicio = LocalDateTime.of(2026, 4, 28, 10, 0);
        LocalDateTime fin = LocalDateTime.of(2026, 4, 28, 12, 0);
        VehiculoAlquilable urbana = bicicleta(TipoBicicleta.URBANA);

        BigDecimal total = calculadora.calcularCostoBase(urbana, inicio, fin)
            .add(calculadora.calcularMulta(urbana, fin, fin));

        assertMonto(7000, total);
    }
}
