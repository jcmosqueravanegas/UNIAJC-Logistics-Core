
package co.edu.uniajc.logistics.shipping;

import java.math.BigDecimal;

public class EnvioExpress implements EstrategiaEnvio {

    private final BigDecimal tarifaBase;
    private final BigDecimal prioridadDespacho;

    public EnvioExpress(
            BigDecimal tarifaBase,
            BigDecimal prioridadDespacho) {

        this.tarifaBase = tarifaBase;
        this.prioridadDespacho = prioridadDespacho;
    }

    @Override
    public BigDecimal calcularCosto(BigDecimal peso) {
        return tarifaBase
                .multiply(new BigDecimal("1.8"))
                .add(prioridadDespacho);
    }

    @Override
    public String nombre() {
        return "Express";
    }
}
