
package co.edu.uniajc.logistics.state;

public class EstadoEnPreparacion extends EstadoBase {

    @Override
    public void enviar(ContextoPedido pedido) {
        pedido.cambiarEstado(new EstadoEnviado());
    }

    @Override
    public void cancelar(ContextoPedido pedido) {
        pedido.cambiarEstado(new EstadoCancelado());
    }

    @Override
    public String nombre() {
        return "EnPreparacion";
    }
}
