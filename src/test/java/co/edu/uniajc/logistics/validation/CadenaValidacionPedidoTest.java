
package co.edu.uniajc.logistics.validation;

import co.edu.uniajc.logistics.model.Cliente;
import co.edu.uniajc.logistics.model.ItemPedido;
import co.edu.uniajc.logistics.model.Pedido;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CadenaValidacionPedidoTest {

    private Pedido crearPedido(
            boolean historial,
            BigDecimal monto,
            String destino) {

        Cliente cliente = new Cliente("Camilo", historial);

        ItemPedido item = new ItemPedido("PROD-01", 2);

        return new Pedido(
                "PED-001",
                cliente,
                List.of(item),
                monto,
                destino
        );
    }

    private CadenaValidacionPedido crearCadena() {
        return new CadenaValidacionPedido(
                Map.of("PROD-01", 10),
                new BigDecimal("1000000"),
                Set.of("Cali", "Bogota")
        );
    }

    // PRUEBA 1: Pedido válido
    @Test
    void debeAprobarPedidoValido() {
        var resultado = crearCadena().validar(
                crearPedido(
                        true,
                        new BigDecimal("500000"),
                        "Cali"
                )
        );

        assertTrue(resultado.aprobado());
        assertEquals("Pedido aprobado", resultado.motivo());
    }

    // PRUEBA 2: Stock insuficiente
    @Test
    void debeRechazarPedidoPorFaltaDeStock() {
        var cadena = new CadenaValidacionPedido(
                Map.of("PROD-01", 1),
                new BigDecimal("1000000"),
                Set.of("Cali")
        );

        var resultado = cadena.validar(
                crearPedido(
                        true,
                        new BigDecimal("500000"),
                        "Cali"
                )
        );

        assertFalse(resultado.aprobado());
        assertTrue(resultado.motivo().contains("Stock insuficiente"));
    }

    // PRUEBA 3: Riesgo de fraude
    @Test
    void debeRechazarPedidoPorRiesgoDeFraude() {
        var resultado = crearCadena().validar(
                crearPedido(
                        false,
                        new BigDecimal("1500000"),
                        "Cali"
                )
        );

        assertFalse(resultado.aprobado());
        assertTrue(resultado.motivo().contains("riesgo de fraude"));
    }

    // PRUEBA 4: Destino sin cobertura
    @Test
    void debeRechazarPedidoPorFaltaDeCobertura() {
        var resultado = crearCadena().validar(
                crearPedido(
                        true,
                        new BigDecimal("500000"),
                        "Medellin"
                )
        );

        assertFalse(resultado.aprobado());
        assertTrue(resultado.motivo().contains("No existe cobertura"));
    }
}
