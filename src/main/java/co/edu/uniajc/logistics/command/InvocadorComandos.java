package co.edu.uniajc.logistics.command;

import java.util.ArrayDeque;
import java.util.Deque;

public class InvocadorComandos {

    private final Deque<ComandoPedido> historial = new ArrayDeque<>();

    public void ejecutar(ComandoPedido comando) {
        if (comando == null) {
            throw new IllegalArgumentException(
                    "El comando no puede ser nulo"
            );
        }

        comando.execute();
        historial.push(comando);
    }

    public void deshacerUltimo() {
        if (historial.isEmpty()) {
            throw new IllegalStateException(
                    "No hay comandos para deshacer"
            );
        }

        ComandoPedido comando = historial.peek();
        comando.undo();
        historial.pop();
    }

    public int cantidadComandosEjecutados() {
        return historial.size();
    }
}