
package co.edu.uniajc.logistics.state;

public class EstadoEnviado extends EstadoBase {

    @Override
    public void entregar(ContextoPedido pedido) {
        pedido.cambiarEstado(new EstadoEntregado());
    }

    @Override
    public String nombre() {
        return "Enviado";
    }
}
