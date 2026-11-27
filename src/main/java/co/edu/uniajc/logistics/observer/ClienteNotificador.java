package co.edu.uniajc.logistics.observer;

public class ClienteNotificador implements ObservadorPedido {

    @Override
    public void actualizar(EventoPedido evento) {
        System.out.println(
                "[NOTIFICACIÓN AL CLIENTE] Pedido "
                        + evento.pedidoId()
                        + ": el estado cambió de "
                        + evento.estadoAnterior()
                        + " a "
                        + evento.estadoNuevo()
        );
    }
}