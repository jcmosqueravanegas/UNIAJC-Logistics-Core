package co.edu.uniajc.logistics.command;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CommandPedidoTest {

    @Test
    void debeAplicarDescuentoAlPedido() {
        DatosAdministrativosPedido pedido = new DatosAdministrativosPedido(
                new BigDecimal("100000"),
                "Calle 10"
        );

        AplicarDescuentoCommand comando = new AplicarDescuentoCommand(
                pedido,
                new BigDecimal("10")
        );

        comando.execute();

        assertEquals(
                0,
                new BigDecimal("90000").compareTo(pedido.obtenerMonto())
        );
    }

    @Test
    void debeRestaurarMontoAlDeshacerDescuento() {
        DatosAdministrativosPedido pedido = new DatosAdministrativosPedido(
                new BigDecimal("100000"),
                "Calle 10"
        );

        AplicarDescuentoCommand comando = new AplicarDescuentoCommand(
                pedido,
                new BigDecimal("20")
        );

        comando.execute();
        comando.undo();

        assertEquals(
                0,
                new BigDecimal("100000").compareTo(pedido.obtenerMonto())
        );
    }

    @Test
    void debeCambiarDireccionDelPedido() {
        DatosAdministrativosPedido pedido = new DatosAdministrativosPedido(
                new BigDecimal("50000"),
                "Calle 10"
        );

        CambiarDireccionCommand comando = new CambiarDireccionCommand(
                pedido,
                "Carrera 20"
        );

        comando.execute();

        assertEquals("Carrera 20", pedido.obtenerDireccionEntrega());
    }

    @Test
    void debeRestaurarDireccionAlDeshacerCambio() {
        DatosAdministrativosPedido pedido = new DatosAdministrativosPedido(
                new BigDecimal("50000"),
                "Calle 10"
        );

        CambiarDireccionCommand comando = new CambiarDireccionCommand(
                pedido,
                "Carrera 20"
        );

        comando.execute();
        comando.undo();

        assertEquals("Calle 10", pedido.obtenerDireccionEntrega());
    }

    @Test
    void noDebePermitirModificarPedidoEnviado() {
        DatosAdministrativosPedido pedido = new DatosAdministrativosPedido(
                new BigDecimal("50000"),
                "Calle 10"
        );

        pedido.marcarComoEnviado();

        assertThrows(
                IllegalStateException.class,
                () -> pedido.cambiarDireccion("Carrera 20")
        );
    }

    @Test
    void invocadorDebeEjecutarYDeshacerComandos() {
        DatosAdministrativosPedido pedido = new DatosAdministrativosPedido(
                new BigDecimal("100000"),
                "Calle 10"
        );

        InvocadorComandos invocador = new InvocadorComandos();

        invocador.ejecutar(
                new AplicarDescuentoCommand(
                        pedido,
                        new BigDecimal("10")
                )
        );

        assertEquals(1, invocador.cantidadComandosEjecutados());

        invocador.deshacerUltimo();

        assertEquals(
                0,
                new BigDecimal("100000").compareTo(pedido.obtenerMonto())
        );

        assertEquals(0, invocador.cantidadComandosEjecutados());
    }

    @Test
    void noDebePermitirDescuentoFueraDelRango() {
        DatosAdministrativosPedido pedido = new DatosAdministrativosPedido(
                new BigDecimal("100000"),
                "Calle 10"
        );

        AplicarDescuentoCommand comando = new AplicarDescuentoCommand(
                pedido,
                new BigDecimal("120")
        );

        assertThrows(
                IllegalArgumentException.class,
                comando::execute
        );
    }

    @Test
    void noDebePermitirDeshacerDespuesDelEnvio() {
        DatosAdministrativosPedido pedido = new DatosAdministrativosPedido(
                new BigDecimal("100000"),
                "Calle 10"
        );

        AplicarDescuentoCommand comando = new AplicarDescuentoCommand(
                pedido,
                new BigDecimal("10")
        );

        comando.execute();
        pedido.marcarComoEnviado();

        assertThrows(
                IllegalStateException.class,
                comando::undo
        );
    }
}