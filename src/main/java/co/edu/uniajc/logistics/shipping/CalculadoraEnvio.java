package co.edu.uniajc.logistics.shipping;

import java.math.BigDecimal;

public class CalculadoraEnvio {

    private EstrategiaEnvio estrategia;
    private boolean pagoConfirmado;

    public CalculadoraEnvio(EstrategiaEnvio estrategiaInicial) {
        if (estrategiaInicial == null) {
            throw new IllegalArgumentException(
                    "La estrategia de envío es obligatoria"
            );
        }

        this.estrategia = estrategiaInicial;
        this.pagoConfirmado = false;
    }

    public void cambiarEstrategia(EstrategiaEnvio nuevaEstrategia) {
        if (pagoConfirmado) {
            throw new IllegalStateException(
                    "No se puede cambiar el envío después del pago"
            );
        }

        if (nuevaEstrategia == null) {
            throw new IllegalArgumentException(
                    "La nueva estrategia es obligatoria"
            );
        }

        this.estrategia = nuevaEstrategia;
    }

    public BigDecimal calcular(BigDecimal peso) {
        if (peso == null || peso.signum() < 0) {
            throw new IllegalArgumentException(
                    "El peso no puede ser nulo ni negativo"
            );
        }

        return estrategia.calcularCosto(peso);
    }

    public String obtenerModalidad() {
        return estrategia.nombre();
    }

    public void confirmarPago() {
        this.pagoConfirmado = true;
    }
}