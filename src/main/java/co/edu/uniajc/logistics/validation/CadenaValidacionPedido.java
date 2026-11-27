package co.edu.uniajc.logistics.validation;

import co.edu.uniajc.logistics.model.Pedido;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Set;

public class CadenaValidacionPedido {

    private final ValidadorPedido inicio;

    public CadenaValidacionPedido(
            Map<String, Integer> inventario,
            BigDecimal montoSospechoso,
            Set<String> destinosCubiertos) {

        ValidadorStock stock = new ValidadorStock(inventario);

        ValidadorFraude fraude =
                new ValidadorFraude(montoSospechoso);

        ValidadorCobertura cobertura =
                new ValidadorCobertura(destinosCubiertos);

        stock.establecerSiguiente(fraude);
        fraude.establecerSiguiente(cobertura);

        this.inicio = stock;
    }

    public ResultadoValidacion validar(Pedido pedido) {
        return inicio.validar(pedido);
    }
}
