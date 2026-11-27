
package co.edu.uniajc.logistics.state;

import co.edu.uniajc.logistics.exception.TransicionEstadoInvalidaException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContextoPedidoTest {

    @Test
    void debeIniciarEnEstadoPendiente() {
        ContextoPedido pedido =
                new ContextoPedido(new EstadoPendiente());

        assertEquals("Pendiente", pedido.obtenerEstado());
    }

    @Test
    void debePermitirPagarUnPedidoPendiente() {
        ContextoPedido pedido =
                new ContextoPedido(new EstadoPendiente());

        pedido.pagar();

        assertEquals("Pagado", pedido.obtenerEstado());
    }

    @Test
    void debePermitirPrepararSoloDespuesDelPago() {
        ContextoPedido pedido =
                new ContextoPedido(new EstadoPendiente());

        assertThrows(
                TransicionEstadoInvalidaException.class,
                pedido::iniciarPreparacion
        );

        pedido.pagar();
        pedido.iniciarPreparacion();

        assertEquals("EnPreparacion", pedido.obtenerEstado());
    }

    @Test
    void debePermitirEnviarYEntregarPedido() {
        ContextoPedido pedido =
                new ContextoPedido(new EstadoPendiente());

        pedido.pagar();
        pedido.iniciarPreparacion();
        pedido.enviar();
        pedido.entregar();

        assertEquals("Entregado", pedido.obtenerEstado());
    }

    @Test
    void debePermitirCancelarPedidoPendiente() {
        ContextoPedido pedido =
                new ContextoPedido(new EstadoPendiente());

        pedido.cancelar();

        assertEquals("Cancelado", pedido.obtenerEstado());
    }

    @Test
    void noDebePermitirCancelarPedidoEnviado() {
        ContextoPedido pedido =
                new ContextoPedido(new EstadoPendiente());

        pedido.pagar();
        pedido.iniciarPreparacion();
        pedido.enviar();

        assertThrows(
                TransicionEstadoInvalidaException.class,
                pedido::cancelar
        );

        assertEquals("Enviado", pedido.obtenerEstado());
    }

    @Test
    void noDebePermitirModificarPedidoEntregado() {
        ContextoPedido pedido =
                new ContextoPedido(new EstadoPendiente());

        pedido.pagar();
        pedido.iniciarPreparacion();
        pedido.enviar();
        pedido.entregar();

        assertThrows(
                TransicionEstadoInvalidaException.class,
                pedido::cancelar
        );

        assertEquals("Entregado", pedido.obtenerEstado());
    }
}
