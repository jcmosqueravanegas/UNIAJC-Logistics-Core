
package co.edu.uniajc.logistics.shipping;

import java.math.BigDecimal;

public interface EstrategiaEnvio {

    BigDecimal calcularCosto(BigDecimal peso);
    
    String nombre();
}
