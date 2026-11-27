package co.edu.uniajc.logistics.observer;

public class BodegaListener implements ObservadorPedido {

    @Override
    public void actualizar(EventoPedido evento) {

        if ("Pagado".equals(evento.estadoNuevo())) {
            System.out.println(
                    "[BODEGA] Orden de alistamiento generada para el pedido: "
                            + evento.pedidoId()
            );
        }
    }
}