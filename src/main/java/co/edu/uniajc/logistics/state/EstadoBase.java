
package co.edu.uniajc.logistics.state;

import co.edu.uniajc.logistics.exception.TransicionEstadoInvalidaException;

public abstract class EstadoBase implements EstadoPedido {

    protected void transicionNoPermitida(String operacion) {
        throw new TransicionEstadoInvalidaException(
                "No se puede realizar la operación '"
                        + operacion + "' desde el estado "
                        + nombre()
        );
    }

    @Override
    public void pagar(ContextoPedido pedido) {
        transicionNoPermitida("pagar");
    }

    @Override
    public void iniciarPreparacion(ContextoPedido pedido) {
        transicionNoPermitida("iniciar preparación");
    }

    @Override
    public void enviar(ContextoPedido pedido) {
        transicionNoPermitida("enviar");
    }

    @Override
    public void entregar(ContextoPedido pedido) {
        transicionNoPermitida("entregar");
    }

    @Override
    public void cancelar(ContextoPedido pedido) {
        transicionNoPermitida("cancelar");
    }
}
