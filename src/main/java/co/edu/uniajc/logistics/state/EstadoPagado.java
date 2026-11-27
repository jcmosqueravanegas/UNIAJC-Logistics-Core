
package co.edu.uniajc.logistics.state;

public class EstadoPagado extends EstadoBase {

    @Override
    public void iniciarPreparacion(ContextoPedido pedido) {
        pedido.cambiarEstado(new EstadoEnPreparacion());
    }

    @Override
    public void cancelar(ContextoPedido pedido) {
        pedido.cambiarEstado(new EstadoCancelado());
    }

    @Override
    public String nombre() {
        return "Pagado";
    }
}
