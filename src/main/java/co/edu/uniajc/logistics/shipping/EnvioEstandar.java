
package co.edu.uniajc.logistics.shipping;

import java.math.BigDecimal;

public class EnvioEstandar implements EstrategiaEnvio {

    private final BigDecimal tarifaBase;
    private final BigDecimal costoPorKilo;

    public EnvioEstandar(
            BigDecimal tarifaBase,
            BigDecimal costoPorKilo) {

        this.tarifaBase = tarifaBase;
        this.costoPorKilo = costoPorKilo;
    }

    @Override
    public BigDecimal calcularCosto(BigDecimal peso) {
        return tarifaBase.add(costoPorKilo.multiply(peso));
    }

    @Override
    public String nombre() {
        return "Estándar";
    }
}
