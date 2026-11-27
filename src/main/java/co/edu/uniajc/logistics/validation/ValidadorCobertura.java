package co.edu.uniajc.logistics.validation;

import co.edu.uniajc.logistics.model.Pedido;

import java.util.Set;

public class ValidadorCobertura extends ValidadorBase {

    private final Set<String> destinosCubiertos;

    public ValidadorCobertura(Set<String> destinosCubiertos) {
        this.destinosCubiertos = Set.copyOf(destinosCubiertos);
    }

    @Override
    protected ResultadoValidacion validarActual(Pedido pedido) {

        if (!destinosCubiertos.contains(pedido.getDestino())) {
            return ResultadoValidacion.rechazado(
                    "No existe cobertura logística para el destino: "
                            + pedido.getDestino()
            );
        }

        return ResultadoValidacion.exitoso();
    }
}