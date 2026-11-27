package co.edu.uniajc.logistics.validation;

import co.edu.uniajc.logistics.model.Pedido;

import java.math.BigDecimal;

public class ValidadorFraude extends ValidadorBase {

    private final BigDecimal montoSospechoso;

    public ValidadorFraude(BigDecimal montoSospechoso) {
        this.montoSospechoso = montoSospechoso;
    }

    @Override
    protected ResultadoValidacion validarActual(Pedido pedido) {

        boolean montoElevado = pedido.getMonto()
                .compareTo(montoSospechoso) >= 0;

        boolean sinHistorial = !pedido.getCliente()
                .tieneHistorialPedidos();

        if (montoElevado && sinHistorial) {
            return ResultadoValidacion.rechazado(
                    "Pedido rechazado por riesgo de fraude: "
                            + "cliente sin historial y monto elevado"
            );
        }

        return ResultadoValidacion.exitoso();
    }
}