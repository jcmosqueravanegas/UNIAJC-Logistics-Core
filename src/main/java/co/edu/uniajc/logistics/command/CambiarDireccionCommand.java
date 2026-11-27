package co.edu.uniajc.logistics.command;

public class CambiarDireccionCommand implements ComandoPedido {

    private final DatosAdministrativosPedido pedido;
    private final String nuevaDireccion;
    private String direccionAnterior;
    private boolean ejecutado;

    public CambiarDireccionCommand(
            DatosAdministrativosPedido pedido,
            String nuevaDireccion) {

        if (pedido == null) {
            throw new IllegalArgumentException(
                    "El pedido es obligatorio"
            );
        }

        this.pedido = pedido;
        this.nuevaDireccion = nuevaDireccion;
        this.ejecutado = false;
    }

    @Override
    public void execute() {
        if (ejecutado) {
            throw new IllegalStateException(
                    "Este comando ya fue ejecutado"
            );
        }

        direccionAnterior = pedido.obtenerDireccionEntrega();
        pedido.cambiarDireccion(nuevaDireccion);
        ejecutado = true;
    }

    @Override
    public void undo() {
        if (!ejecutado) {
            throw new IllegalStateException(
                    "No se puede deshacer un comando no ejecutado"
            );
        }

        pedido.restaurarDireccion(direccionAnterior);
        ejecutado = false;
    }
}
