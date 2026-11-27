
package co.edu.uniajc.logistics.model;

public class ItemPedido {

    private final String productoId;
    private final int cantidad;

    public ItemPedido(String productoId, int cantidad) {
        if (productoId == null || productoId.isBlank()) {
            throw new IllegalArgumentException("El producto debe tener un identificador");
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }

        this.productoId = productoId;
        this.cantidad = cantidad;
    }

    public String getProductoId() {
        return productoId;
    }

    public int getCantidad() {
        return cantidad;
    }
}
