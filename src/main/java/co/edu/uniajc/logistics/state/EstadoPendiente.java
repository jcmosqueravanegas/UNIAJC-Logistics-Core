
package co.edu.uniajc.logistics.state;

public class EstadoPendiente extends EstadoBase {

    @Override
    public void pagar(ContextoPedido pedido) {
        pedido.cambiarEstado(new EstadoPagado());
    }

    @Override
    public void cancelar(ContextoPedido pedido) {
        pedido.cambiarEstado(new EstadoCancelado());
    }

    @Override
    public String nombre() {
        return "Pendiente";
    }
}
