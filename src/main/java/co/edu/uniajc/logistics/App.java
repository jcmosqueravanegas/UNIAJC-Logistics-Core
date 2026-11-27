package co.edu.uniajc.logistics;

import co.edu.uniajc.logistics.command.AplicarDescuentoCommand;
import co.edu.uniajc.logistics.command.CambiarDireccionCommand;
import co.edu.uniajc.logistics.command.DatosAdministrativosPedido;
import co.edu.uniajc.logistics.command.InvocadorComandos;

import co.edu.uniajc.logistics.model.Cliente;
import co.edu.uniajc.logistics.model.ItemPedido;
import co.edu.uniajc.logistics.model.Pedido;

import co.edu.uniajc.logistics.observer.AuditoriaLogger;
import co.edu.uniajc.logistics.observer.BodegaListener;
import co.edu.uniajc.logistics.observer.ClienteNotificador;
import co.edu.uniajc.logistics.observer.GestorEventosPedido;

import co.edu.uniajc.logistics.shipping.CalculadoraEnvio;
import co.edu.uniajc.logistics.shipping.EnvioEstandar;
import co.edu.uniajc.logistics.shipping.EnvioExpress;

import co.edu.uniajc.logistics.state.ContextoPedido;
import co.edu.uniajc.logistics.state.EstadoPendiente;

import co.edu.uniajc.logistics.validation.CadenaValidacionPedido;
import co.edu.uniajc.logistics.validation.ResultadoValidacion;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class App {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       SISTEMA LOGÍSTICO UNIAJC");
        System.out.println("======================================");

        // 1. CREACIÓN DEL PEDIDO

        Cliente cliente = new Cliente("Juan Camilo", true);

        Pedido pedido = new Pedido(
                "PED-001",
                cliente,
                List.of(
                        new ItemPedido("PROD-001", 2)
                ),
                new BigDecimal("100000"),
                "Bogota"
        );

        System.out.println("\n[1] PEDIDO CREADO");
        System.out.println("Identificador: " + pedido.getId());
        System.out.println("Cliente: " + pedido.getCliente().getNombre());
        System.out.println("Monto: $" + pedido.getMonto());

        // 2. CHAIN OF RESPONSIBILITY

        System.out.println("\n[2] VALIDANDO PEDIDO");

        CadenaValidacionPedido cadena = new CadenaValidacionPedido(
                Map.of("PROD-001", 10),
                new BigDecimal("500000"),
                Set.of("Bogota")
        );

        ResultadoValidacion resultado = cadena.validar(pedido);

        System.out.println("Resultado: " + resultado.motivo());

        if (!resultado.aprobado()) {
            System.out.println("El pedido no puede continuar.");
            return;
        }

        // 3. STRATEGY

        System.out.println("\n[3] CALCULANDO ENVÍO");

        CalculadoraEnvio calculadora = new CalculadoraEnvio(
                new EnvioEstandar(
                        new BigDecimal("5000"),
                        new BigDecimal("2000")
                )
        );

        BigDecimal peso = new BigDecimal("3");

        BigDecimal costoEnvio = calculadora.calcular(peso);

        System.out.println("Modalidad: " + calculadora.obtenerModalidad());
        System.out.println("Costo de envío: $" + costoEnvio);

        calculadora.cambiarEstrategia(
                new EnvioExpress(
                        new BigDecimal("10000"),
                        new BigDecimal("5000")
                )
        );

        costoEnvio = calculadora.calcular(peso);

        System.out.println("Nueva modalidad: " + calculadora.obtenerModalidad());
        System.out.println("Nuevo costo: $" + costoEnvio);

        // 4. COMMAND

        System.out.println("\n[4] MODIFICACIONES ADMINISTRATIVAS");

        DatosAdministrativosPedido datosPedido =
                new DatosAdministrativosPedido(
                        pedido.getMonto(),
                        pedido.getDestino()
                );

        InvocadorComandos invocador = new InvocadorComandos();

        invocador.ejecutar(
                new AplicarDescuentoCommand(
                        datosPedido,
                        new BigDecimal("10")
                )
        );

        System.out.println("Monto con descuento: $"
                + datosPedido.obtenerMonto());

        invocador.ejecutar(
                new CambiarDireccionCommand(
                        datosPedido,
                        "Carrera 20 # 10-15"
                )
        );

        System.out.println("Dirección temporal: "
                + datosPedido.obtenerDireccionEntrega());

        invocador.deshacerUltimo();

        System.out.println("Dirección restaurada: "
                + datosPedido.obtenerDireccionEntrega());

        System.out.println("Comandos pendientes de deshacer: "
                + invocador.cantidadComandosEjecutados());

        // 5. OBSERVER

        System.out.println("\n[5] REGISTRANDO OBSERVADORES");

        GestorEventosPedido gestorEventos = new GestorEventosPedido();

        gestorEventos.suscribir(new ClienteNotificador());
        gestorEventos.suscribir(new BodegaListener());
        gestorEventos.suscribir(new AuditoriaLogger());

        // 6. STATE

        System.out.println("\n[6] RECORRIDO DE ESTADOS");

        ContextoPedido contexto = new ContextoPedido(
                pedido.getId(),
                new EstadoPendiente(),
                gestorEventos
        );

        System.out.println("Estado inicial: "
                + contexto.obtenerEstado());

        contexto.pagar();
        calculadora.confirmarPago();

        System.out.println("Estado actual: "
                + contexto.obtenerEstado());

        contexto.iniciarPreparacion();

        System.out.println("Estado actual: "
                + contexto.obtenerEstado());

        contexto.enviar();

        System.out.println("Estado actual: "
                + contexto.obtenerEstado());

        contexto.entregar();

        System.out.println("Estado final: "
                + contexto.obtenerEstado());

        System.out.println("\n======================================");
        System.out.println("       PROCESO FINALIZADO");
        System.out.println("======================================");
    }
}