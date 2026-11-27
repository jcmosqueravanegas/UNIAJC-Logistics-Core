package co.edu.uniajc.logistics.observer;

import java.util.ArrayList;
import java.util.List;

public class GestorEventosPedido {

    private final List<ObservadorPedido> observadores = new ArrayList<>();

    public void suscribir(ObservadorPedido observador) {
        if (observador == null) {
            throw new IllegalArgumentException(
                    "El observador no puede ser nulo"
            );
        }

        observadores.add(observador);
    }

    public void cancelarSuscripcion(ObservadorPedido observador) {
        observadores.remove(observador);
    }

    public void notificar(EventoPedido evento) {
        for (ObservadorPedido observador : observadores) {
            observador.actualizar(evento);
        }
    }
}