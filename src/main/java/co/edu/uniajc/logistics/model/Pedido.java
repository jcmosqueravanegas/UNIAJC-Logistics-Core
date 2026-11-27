
package co.edu.uniajc.logistics.model;

import java.math.BigDecimal;
import java.util.List;

public class Pedido {

    private final String id;
    private final Cliente cliente;
    private final List<ItemPedido> items;
    private final BigDecimal monto;
    private final String destino;

    public Pedido(
            String id,
            Cliente cliente,
            List<ItemPedido> items,
            BigDecimal monto,
            String destino) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El pedido debe tener un identificador");
        }

        if (cliente == null) {
            throw new IllegalArgumentException("El cliente es obligatorio");
        }

        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("El pedido debe contener productos");
        }

        if (monto == null || monto.signum() < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo");
        }

        if (destino == null || destino.isBlank()) {
            throw new IllegalArgumentException("El destino es obligatorio");
        }

        this.id = id;
        this.cliente = cliente;
        this.items = List.copyOf(items);
        this.monto = monto;
        this.destino = destino;
    }

    public String getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<ItemPedido> getItems() {
        return items;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public String getDestino() {
        return destino;
    }
}
