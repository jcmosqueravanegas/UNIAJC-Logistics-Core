package co.edu.uniajc.logistics.shipping;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraEnvioTest {

    @Test
    void debeCalcularEnvioEstandar() {
        EstrategiaEnvio estrategia = new EnvioEstandar(
                new BigDecimal("5000"),
                new BigDecimal("2000")
        );

        CalculadoraEnvio calculadora = new CalculadoraEnvio(estrategia);

        assertEquals(
                new BigDecimal("11000"),
                calculadora.calcular(new BigDecimal("3"))
        );
    }

    @Test
    void debeCalcularEnvioExpress() {
        EstrategiaEnvio estrategia = new EnvioExpress(
                new BigDecimal("10000"),
                new BigDecimal("5000")
        );

        CalculadoraEnvio calculadora = new CalculadoraEnvio(estrategia);

        assertEquals(
                new BigDecimal("23000.0"),
                calculadora.calcular(new BigDecimal("3"))
        );
    }

    @Test
    void debeCalcularEnvioInternacional() {
        EstrategiaEnvio estrategia = new EnvioInternacional(
                "Zona 1",
                new BigDecimal("80000"),
                new BigDecimal("20000")
        );

        CalculadoraEnvio calculadora = new CalculadoraEnvio(estrategia);

        assertEquals(
                new BigDecimal("100000"),
                calculadora.calcular(new BigDecimal("3"))
        );
    }

    @Test
    void debePermitirCambiarEstrategiaAntesDelPago() {
        EstrategiaEnvio estandar = new EnvioEstandar(
                new BigDecimal("5000"),
                new BigDecimal("2000")
        );

        EstrategiaEnvio express = new EnvioExpress(
                new BigDecimal("10000"),
                new BigDecimal("5000")
        );

        CalculadoraEnvio calculadora = new CalculadoraEnvio(estandar);
        calculadora.cambiarEstrategia(express);

        assertEquals("Express", calculadora.obtenerModalidad());
        assertEquals(
                new BigDecimal("23000.0"),
                calculadora.calcular(new BigDecimal("3"))
        );
    }

    @Test
    void noDebePermitirCambiarEstrategiaDespuesDelPago() {
        EstrategiaEnvio estandar = new EnvioEstandar(
                new BigDecimal("5000"),
                new BigDecimal("2000")
        );

        EstrategiaEnvio express = new EnvioExpress(
                new BigDecimal("10000"),
                new BigDecimal("5000")
        );

        CalculadoraEnvio calculadora = new CalculadoraEnvio(estandar);
        calculadora.confirmarPago();

        assertThrows(
                IllegalStateException.class,
                () -> calculadora.cambiarEstrategia(express)
        );
    }

    @Test
    void debeRechazarPesoNegativo() {
        EstrategiaEnvio estrategia = new EnvioEstandar(
                new BigDecimal("5000"),
                new BigDecimal("2000")
        );

        CalculadoraEnvio calculadora = new CalculadoraEnvio(estrategia);

        assertThrows(
                IllegalArgumentException.class,
                () -> calculadora.calcular(new BigDecimal("-2"))
        );
    }

    @Test
    void debeRechazarPesoNulo() {
        EstrategiaEnvio estrategia = new EnvioEstandar(
                new BigDecimal("5000"),
                new BigDecimal("2000")
        );

        CalculadoraEnvio calculadora = new CalculadoraEnvio(estrategia);

        assertThrows(
                IllegalArgumentException.class,
                () -> calculadora.calcular(null)
        );
    }
}