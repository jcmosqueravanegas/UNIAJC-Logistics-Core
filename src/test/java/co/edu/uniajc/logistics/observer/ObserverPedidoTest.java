package co.edu.uniajc.logistics.observer;

import co.edu.uniajc.logistics.state.ContextoPedido;
import co.edu.uniajc.logistics.state.EstadoPendiente;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ObserverPedidoTest {

    @Test
    void debeNotificarATodosLosObservadoresCuandoSePagaElPedido() {
        GestorEventosPedido gestor = new GestorEventosPedido();

        List<EventoPedido> eventosCliente = new ArrayList<>();
        List<EventoPedido> eventosBodega = new ArrayList<>();
        List<EventoPedido> eventosAuditoria = new ArrayList<>();

        gestor.suscribir(eventosCliente::add);
        gestor.suscribir(eventosBodega::add);
        gestor.suscribir(eventosAuditoria::add);

        ContextoPedido pedido = new ContextoPedido(
                "PED-001",
                new EstadoPendiente(),
                gestor
        );

        pedido.pagar();

        assertEquals(1, eventosCliente.size());
        assertEquals(1, eventosBodega.size());
        assertEquals(1, eventosAuditoria.size());

        EventoPedido evento = eventosCliente.get(0);

        assertEquals("PED-001", evento.pedidoId());
        assertEquals("Pendiente", evento.estadoAnterior());
        assertEquals("Pagado", evento.estadoNuevo());
        assertNotNull(evento.fecha());
    }

    @Test
    void bodegaDebeRecibirEventoDePago() {
        List<EventoPedido> eventos = new ArrayList<>();

        GestorEventosPedido gestor = new GestorEventosPedido();
        gestor.suscribir(eventos::add);

        ContextoPedido pedido = new ContextoPedido(
                "PED-002",
                new EstadoPendiente(),
                gestor
        );

        pedido.pagar();

        assertEquals("Pagado", eventos.get(0).estadoNuevo());
    }

    @Test
    void noDebeNotificarCuandoLaTransicionEsInvalida() {
        List<EventoPedido> eventos = new ArrayList<>();

        GestorEventosPedido gestor = new GestorEventosPedido();
        gestor.suscribir(eventos::add);

        ContextoPedido pedido = new ContextoPedido(
                "PED-003",
                new EstadoPendiente(),
                gestor
        );

        assertThrows(
                RuntimeException.class,
                pedido::enviar
        );

        assertTrue(eventos.isEmpty());
    }
}