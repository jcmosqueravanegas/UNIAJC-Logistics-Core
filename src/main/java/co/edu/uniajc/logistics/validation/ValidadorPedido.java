
package co.edu.uniajc.logistics.validation;

import co.edu.uniajc.logistics.model.Pedido;

public interface ValidadorPedido {

    ValidadorPedido establecerSiguiente(ValidadorPedido siguiente);

    ResultadoValidacion validar(Pedido pedido);
}
