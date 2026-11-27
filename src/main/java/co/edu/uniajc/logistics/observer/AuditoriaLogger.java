package co.edu.uniajc.logistics.observer;

public class AuditoriaLogger implements ObservadorPedido {

    @Override
    public void actualizar(EventoPedido evento) {
        System.out.println(
            "[AUDITORÍA] Fecha: " + evento.fecha()
            + " | Pedido: " + evento.pedidoId()
            + " | Estado anterior: " + evento.estadoAnterior()
            + " | Estado nuevo: " + evento.estadoNuevo()
        );
    }
}