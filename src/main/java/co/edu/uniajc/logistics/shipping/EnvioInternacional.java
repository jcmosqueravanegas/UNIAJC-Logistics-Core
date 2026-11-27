
package co.edu.uniajc.logistics.shipping;

import java.math.BigDecimal;

public class EnvioInternacional implements EstrategiaEnvio {

    private final String zona;
    private final BigDecimal tarifaZona;
    private final BigDecimal recargoArancelario;

    public EnvioInternacional(
            String zona,
            BigDecimal tarifaZona,
            BigDecimal recargoArancelario) {

        this.zona = zona;
        this.tarifaZona = tarifaZona;
        this.recargoArancelario = recargoArancelario;
    }

    @Override
    public BigDecimal calcularCosto(BigDecimal peso) {
        return tarifaZona.add(recargoArancelario);
    }

    @Override
    public String nombre() {
        return "Internacional - " + zona;
    }
}
