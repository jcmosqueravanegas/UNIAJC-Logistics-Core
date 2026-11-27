package co.edu.uniajc.logistics.state;

import co.edu.uniajc.logistics.observer.EventoPedido;
import co.edu.uniajc.logistics.observer.GestorEventosPedido;

import java.time.LocalDateTime;

public class ContextoPedido {

    private EstadoPedido estado;
    private final String pedidoId;
    private final GestorEventosPedido gestorEventos;

    public ContextoPedido(EstadoPedido estadoInicial) {
        this(
                "PEDIDO-SIN-ID",
                estadoInicial,
                new GestorEventosPedido()
        );
    }

    public ContextoPedido(
            String pedidoId,
            EstadoPedido estadoInicial,
            GestorEventosPedido gestorEventos) {

        if (pedidoId == null || pedidoId.isBlank()) {
            throw new IllegalArgumentException(
                    "El identificador del pedido es obligatorio"
            );
        }

        if (estadoInicial == null) {
            throw new IllegalArgumentException(
                    "El estado inicial es obligatorio"
            );
        }

        if (gestorEventos == null) {
            throw new IllegalArgumentException(
                    "El gestor de eventos es obligatorio"
            );
        }

        this.pedidoId = pedidoId;
        this.estado = estadoInicial;
        this.gestorEventos = gestorEventos;
    }

    public void pagar() {
        estado.pagar(this);
    }

    public void iniciarPreparacion() {
        estado.iniciarPreparacion(this);
    }

    public void enviar() {
        estado.enviar(this);
    }

    public void entregar() {
        estado.entregar(this);
    }

    public void cancelar() {
        estado.cancelar(this);
    }

    public String obtenerEstado() {
        return estado.nombre();
    }

    public void cambiarEstado(EstadoPedido nuevoEstado) {
        if (nuevoEstado == null) {
            throw new IllegalArgumentException(
                    "El nuevo estado es obligatorio"
            );
        }

        String estadoAnterior = estado.nombre();

        this.estado = nuevoEstado;

        EventoPedido evento = new EventoPedido(
                pedidoId,
                estadoAnterior,
                nuevoEstado.nombre(),
                LocalDateTime.now()
        );

        gestorEventos.notificar(evento);
    }
}