package co.edu.uniajc.logistics.observer;

import java.time.LocalDateTime;

public record EventoPedido(
        String pedidoId,
        String estadoAnterior,
        String estadoNuevo,
        LocalDateTime fecha
) {
}