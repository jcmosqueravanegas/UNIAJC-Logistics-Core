package co.edu.uniajc.logistics.command;

import java.math.BigDecimal;

public class DatosAdministrativosPedido {

    private BigDecimal monto;
    private String direccionEntrega;
    private boolean enviado;

    public DatosAdministrativosPedido(
            BigDecimal monto,
            String direccionEntrega) {

        if (monto == null || monto.signum() < 0) {
            throw new IllegalArgumentException(
                    "El monto no puede ser nulo ni negativo"
            );
        }

        validarDireccion(direccionEntrega);

        this.monto = monto;
        this.direccionEntrega = direccionEntrega;
        this.enviado = false;
    }

    public BigDecimal obtenerMonto() {
        return monto;
    }

    public String obtenerDireccionEntrega() {
        return direccionEntrega;
    }

    public boolean estaEnviado() {
        return enviado;
    }

    public void aplicarDescuento(BigDecimal porcentaje) {
        verificarQueNoEsteEnviado();

        if (porcentaje == null
                || porcentaje.compareTo(BigDecimal.ZERO) < 0
                || porcentaje.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException(
                    "El descuento debe estar entre 0 y 100"
            );
        }

        BigDecimal descuento = monto
                .multiply(porcentaje)
                .divide(new BigDecimal("100"));

        monto = monto.subtract(descuento);
    }

    public void cambiarDireccion(String nuevaDireccion) {
        verificarQueNoEsteEnviado();
        validarDireccion(nuevaDireccion);

        this.direccionEntrega = nuevaDireccion;
    }

    public void restaurarMonto(BigDecimal montoAnterior) {
        verificarQueNoEsteEnviado();

        if (montoAnterior == null || montoAnterior.signum() < 0) {
            throw new IllegalArgumentException(
                    "El monto anterior no es válido"
            );
        }

        this.monto = montoAnterior;
    }

    public void restaurarDireccion(String direccionAnterior) {
        verificarQueNoEsteEnviado();
        validarDireccion(direccionAnterior);

        this.direccionEntrega = direccionAnterior;
    }

    public void marcarComoEnviado() {
        this.enviado = true;
    }

    private void verificarQueNoEsteEnviado() {
        if (enviado) {
            throw new IllegalStateException(
                    "No se permiten modificaciones después de enviar el pedido"
            );
        }
    }

    private void validarDireccion(String direccion) {
        if (direccion == null || direccion.isBlank()) {
            throw new IllegalArgumentException(
                    "La dirección de entrega es obligatoria"
            );
        }
    }
}