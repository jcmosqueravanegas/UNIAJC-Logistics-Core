
package co.edu.uniajc.logistics.state;

public interface EstadoPedido {

    void pagar(ContextoPedido pedido);

    void iniciarPreparacion(ContextoPedido pedido);

    void enviar(ContextoPedido pedido);

    void entregar(ContextoPedido pedido);

    void cancelar(ContextoPedido pedido);

    String nombre();
}
