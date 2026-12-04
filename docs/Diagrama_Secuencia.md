
# Diagrama de secuencia – UNIAJC Logistics Core

Este diagrama representa el flujo de procesamiento de un pedido, desde su validación hasta su entrega, mostrando la participación de los cinco patrones de diseño de comportamiento implementados en el proyecto.

```mermaid
sequenceDiagram
    autonumber
    actor Cliente
    participant Pedido as Pedido
    participant Cadena as Cadena de validación
    participant Stock as Validador de stock
    participant Fraude as Validador de fraude
    participant Cobertura as Validador de cobertura
    participant Envio as Calculadora de envío
    participant Invocador as Invocador de comandos
    participant Comando as Comando del pedido
    participant Contexto as Contexto del pedido
    participant Eventos as Gestor de eventos
    participant Notificador as Cliente notificador
    participant Bodega as Bodega listener
    participant Auditoria as Auditoría

    Cliente->>Pedido: Solicita crear pedido
    Cliente->>Cadena: validar(pedido)
    Cadena->>Stock: validar(pedido)
    Stock->>Fraude: validar(pedido)
    Fraude->>Cobertura: validar(pedido)
    Cobertura-->>Cadena: Resultado aprobado
    Cadena-->>Cliente: Pedido validado

    Cliente->>Envio: calcular(peso)
    Envio-->>Cliente: Costo del envío

    Cliente->>Envio: cambiarEstrategia(nuevaEstrategia)
    Cliente->>Envio: calcular(peso)
    Envio-->>Cliente: Nuevo costo del envío

    Cliente->>Invocador: ejecutar(comando)
    Invocador->>Comando: execute()
    Comando-->>Invocador: Comando ejecutado

    Cliente->>Invocador: deshacerUltimo()
    Invocador->>Comando: undo()
    Comando-->>Invocador: Cambios deshechos

    Cliente->>Contexto: pagar()
    Contexto->>Eventos: notificar cambio de estado
    Eventos-->>Notificador: actualizar(evento)
    Eventos-->>Bodega: actualizar(evento)
    Eventos-->>Auditoria: actualizar(evento)

    Cliente->>Contexto: iniciarPreparacion()
    Contexto->>Eventos: notificar cambio de estado
    Eventos-->>Notificador: actualizar(evento)
    Eventos-->>Auditoria: actualizar(evento)

    Cliente->>Contexto: enviar()
    Contexto->>Eventos: notificar cambio de estado
    Eventos-->>Notificador: actualizar(evento)
    Eventos-->>Auditoria: actualizar(evento)

    Cliente->>Contexto: entregar()
    Contexto->>Eventos: notificar cambio de estado
    Eventos-->>Notificador: actualizar(evento)
    Eventos-->>Auditoria: actualizar(evento)
```
