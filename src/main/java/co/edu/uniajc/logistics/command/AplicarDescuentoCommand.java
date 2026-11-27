package co.edu.uniajc.logistics.command;

import java.math.BigDecimal;

public class AplicarDescuentoCommand implements ComandoPedido {

    private final DatosAdministrativosPedido pedido;
    private final BigDecimal porcentaje;
    private BigDecimal montoAnterior;
    private boolean ejecutado;

    public AplicarDescuentoCommand(
            DatosAdministrativosPedido pedido,
            BigDecimal porcentaje) {

        if (pedido == null) {
            throw new IllegalArgumentException(
                    "El pedido es obligatorio"
            );
        }

        this.pedido = pedido;
        this.porcentaje = porcentaje;
        this.ejecutado = false;
    }

    @Override
    public void execute() {
        if (ejecutado) {
            throw new IllegalStateException(
                    "Este comando ya fue ejecutado"
            );
        }

        montoAnterior = pedido.obtenerMonto();
        pedido.aplicarDescuento(porcentaje);
        ejecutado = true;
    }

    @Override
    public void undo() {
        if (!ejecutado) {
            throw new IllegalStateException(
                    "No se puede deshacer un comando no ejecutado"
            );
        }

        pedido.restaurarMonto(montoAnterior);
        ejecutado = false;
    }
}