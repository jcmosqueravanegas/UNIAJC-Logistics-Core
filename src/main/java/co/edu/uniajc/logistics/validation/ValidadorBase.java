
package co.edu.uniajc.logistics.validation;

import co.edu.uniajc.logistics.model.Pedido;

public abstract class ValidadorBase implements ValidadorPedido {

    private ValidadorPedido siguiente;

    @Override
    public ValidadorPedido establecerSiguiente(ValidadorPedido siguiente) {
        this.siguiente = siguiente;
        return siguiente;
    }

    @Override
    public ResultadoValidacion validar(Pedido pedido) {
        ResultadoValidacion resultado = validarActual(pedido);

        if (!resultado.aprobado()) {
            return resultado;
        }

        if (siguiente == null) {
            return ResultadoValidacion.exitoso();
        }

        return siguiente.validar(pedido);
    }

    protected abstract ResultadoValidacion validarActual(Pedido pedido);
}
