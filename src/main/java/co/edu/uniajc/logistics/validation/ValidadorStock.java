
package co.edu.uniajc.logistics.validation;

import co.edu.uniajc.logistics.model.ItemPedido;
import co.edu.uniajc.logistics.model.Pedido;

import java.util.Map;

public class ValidadorStock extends ValidadorBase {

    private final Map<String, Integer> inventario;

    public ValidadorStock(Map<String, Integer> inventario) {
        this.inventario = Map.copyOf(inventario);
    }

    @Override
    protected ResultadoValidacion validarActual(Pedido pedido) {

        for (ItemPedido item : pedido.getItems()) {

            int disponible = inventario.getOrDefault(
                    item.getProductoId(), 0
            );

            if (disponible < item.getCantidad()) {
                return ResultadoValidacion.rechazado(
                        "Stock insuficiente para el producto: "
                                + item.getProductoId()
                );
            }
        }

        return ResultadoValidacion.exitoso();
    }
}
