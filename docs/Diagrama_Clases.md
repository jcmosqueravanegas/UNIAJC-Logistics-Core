# Diagrama de clases – UNIAJC Logistics Core

Este diagrama representa la arquitectura del sistema y las relaciones entre los cinco patrones de diseño de comportamiento GoF implementados en el proyecto.

```mermaid
classDiagram
    direction TB

    class Cliente {
        -String nombre
        -boolean tieneHistorialPedidos
        +getNombre() String
        +tieneHistorialPedidos() boolean
    }

    class ItemPedido {
        -String productoId
        -int cantidad
        +getProductoId() String
        +getCantidad() int
    }

    class Pedido {
        -String id
        -Cliente cliente
        -List~ItemPedido~ items
        -BigDecimal monto
        -String destino
        +getId() String
        +getCliente() Cliente
        +getItems() List
        +getMonto() BigDecimal
        +getDestino() String
    }

    class ValidadorPedido {
        <<interface>>
        +establecerSiguiente(ValidadorPedido)
        +validar(Pedido) ResultadoValidacion
    }

    class ValidadorBase {
        <<abstract>>
        -ValidadorPedido siguiente
        +establecerSiguiente(ValidadorPedido)
        +validar(Pedido) ResultadoValidacion
        #validarActual(Pedido) ResultadoValidacion
    }

    class ValidadorStock
    class ValidadorFraude
    class ValidadorCobertura

    class CadenaValidacionPedido {
        -ValidadorPedido inicio
        +validar(Pedido) ResultadoValidacion
    }

    class ResultadoValidacion {
        <<record>>
        +boolean aprobado
        +String motivo
    }

    class EstadoPedido {
        <<interface>>
        +pagar(ContextoPedido)
        +iniciarPreparacion(ContextoPedido)
        +enviar(ContextoPedido)
        +entregar(ContextoPedido)
        +cancelar(ContextoPedido)
        +nombre() String
    }

    class EstadoBase {
        <<abstract>>
    }

    class EstadoPendiente
    class EstadoPagado
    class EstadoEnPreparacion
    class EstadoEnviado
    class EstadoEntregado
    class EstadoCancelado

    class ContextoPedido {
        -EstadoPedido estado
        -String pedidoId
        -GestorEventosPedido gestorEventos
        +pagar()
        +iniciarPreparacion()
        +enviar()
        +entregar()
        +cancelar()
        +obtenerEstado() String
        +cambiarEstado(EstadoPedido)
    }

    class EstrategiaEnvio {
        <<interface>>
        +calcularCosto(BigDecimal) BigDecimal
        +nombre() String
    }

    class EnvioEstandar
    class EnvioExpress
    class EnvioInternacional

    class CalculadoraEnvio {
        -EstrategiaEnvio estrategia
        -boolean pagoConfirmado
        +cambiarEstrategia(EstrategiaEnvio)
        +calcular(BigDecimal) BigDecimal
        +obtenerModalidad() String
        +confirmarPago()
    }

    class ObservadorPedido {
        <<interface>>
        +actualizar(EventoPedido)
    }

    class EventoPedido {
        <<record>>
        +String pedidoId
        +String estadoAnterior
        +String estadoNuevo
        +LocalDateTime fecha
    }

    class GestorEventosPedido {
        -List~ObservadorPedido~ observadores
        +suscribir(ObservadorPedido)
        +desuscribir(ObservadorPedido)
        +notificar(EventoPedido)
    }

    class ClienteNotificador
    class BodegaListener
    class AuditoriaLogger

    class ComandoPedido {
        <<interface>>
        +execute()
        +undo()
    }

    class DatosAdministrativosPedido {
        -BigDecimal monto
        -String direccionEntrega
        -boolean enviado
        +obtenerMonto() BigDecimal
        +obtenerDireccionEntrega() String
        +estaEnviado() boolean
        +aplicarDescuento(BigDecimal)
        +cambiarDireccion(String)
        +restaurarMonto(BigDecimal)
        +restaurarDireccion(String)
        +marcarComoEnviado()
    }

    class AplicarDescuentoCommand {
        -DatosAdministrativosPedido receptor
        -BigDecimal porcentaje
        +execute()
        +undo()
    }

    class CambiarDireccionCommand {
        -DatosAdministrativosPedido receptor
        -String nuevaDireccion
        +execute()
        +undo()
    }

    class InvocadorComandos {
        -Stack~ComandoPedido~ historial
        +ejecutar(ComandoPedido)
        +deshacerUltimo()
        +cantidadComandosEjecutados() int
    }

    ValidadorPedido <|.. ValidadorBase
    ValidadorBase <|-- ValidadorStock
    ValidadorBase <|-- ValidadorFraude
    ValidadorBase <|-- ValidadorCobertura
    CadenaValidacionPedido --> ValidadorPedido
    ValidadorBase --> ValidadorPedido
    ValidadorPedido --> ResultadoValidacion

    Pedido --> Cliente
    Pedido *-- ItemPedido

    EstadoPedido <|.. EstadoBase
    EstadoBase <|-- EstadoPendiente
    EstadoBase <|-- EstadoPagado
    EstadoBase <|-- EstadoEnPreparacion
    EstadoBase <|-- EstadoEnviado
    EstadoBase <|-- EstadoEntregado
    EstadoBase <|-- EstadoCancelado
    ContextoPedido o-- EstadoPedido
    ContextoPedido --> GestorEventosPedido

    EstrategiaEnvio <|.. EnvioEstandar
    EstrategiaEnvio <|.. EnvioExpress
    EstrategiaEnvio <|.. EnvioInternacional
    CalculadoraEnvio o-- EstrategiaEnvio

    ObservadorPedido <|.. ClienteNotificador
    ObservadorPedido <|.. BodegaListener
    ObservadorPedido <|.. AuditoriaLogger
    GestorEventosPedido o-- ObservadorPedido
    GestorEventosPedido --> EventoPedido

    ComandoPedido <|.. AplicarDescuentoCommand
    ComandoPedido <|.. CambiarDireccionCommand
    AplicarDescuentoCommand --> DatosAdministrativosPedido
    CambiarDireccionCommand --> DatosAdministrativosPedido
    InvocadorComandos o-- ComandoPedido
```
