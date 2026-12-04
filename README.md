# UNIAJC Logistics Core

## Descripción

UNIAJC Logistics Core es una aplicación desarrollada en Java que simula el procesamiento de pedidos de un sistema logístico de comercio electrónico.

El proyecto implementa patrones de diseño de comportamiento para organizar la validación, gestión de estados, cálculo de envíos, notificaciones y modificaciones administrativas de los pedidos.

## Tecnólogas utilizadas

- Java 25.
- Maven.
- JUnit 5.
- Programación orientada a objetos.

## Patrones de diseño implementados

### 1. Chain of Responsibility (Cadena de responsabilidad)

Permite validar un pedido mediante una cadena de validadores independientes:

- Validación de inventario.
- Validación de fraude.
- Validación de cobertura.

Si una validación falla, el proceso se detiene y devuelve el motivo del rechazo.

### 2. State (Estado)

Controla el ciclo de vida del pedido mediante los siguientes estados:

- Pendiente.
- Pagado.
- En preparación.
- Enviado.
- Entregado.
- Cancelado.

Cada estado define las transiciones permitidas y evita operaciones no vidas.

### 3. Strategy (Estrategia)

Permite seleccionar y cambiar dinámicamente la modalidad de envío:

- Estándar.
- Express.
- Internacional.

Cada estrategia implementa su propio cálculo del costo de envío.

### 4. Observer (Observador)

Notifica automáticamente los cambios de estado del pedido a diferentes componentes:

- ClienteNotificador.
- BodegaListener.
- AuditoriaLogger.

La bodega genera una orden de alistamiento cuando el pedido pasa al estado Pagado.

### 5. Command (Comando)

Encapsula las modificaciones administrativas como objetos independientes.

Se implementan los siguientes comandos:

- AplicarDescuentoCommand.
- CambiarDireccionCommand.

También permite deshacer la última operación y restringe las modificaciones cuando el pedido ya fue enviado.

## Estructura del proyecto

```text
src/
+-- main/
   +-- java/
       +-- co/edu/uniajc/logistics/
           +-- command/
           +-- exception/
           +-- model/
           +-- observer/
           +-- shipping/
           +-- state/
           +-- validation/
           +-- App.java
+-- test/
    +-- java/
        +-- co/edu/uniajc/logistics/
            +-- command/
            +-- observer/
            +-- shipping/
            +-- state/
            +-- validation/
            +-- AppTest.java
```

## Requisitos previos

Para compilar y ejecutar el proyecto se necesita:

- JDK 25.
- Apache Maven 3.9 o superior.

## Instalación y ejecución

1. Clonar el repositorio:

```bash
git clone https://github.com/jcmosqueravanegas/UNIAJC-Logistics-Core.git
```

2. Ingresar a la carpeta del proyecto:

```bash
cd UNIAJC-Logistics-Core
```

3. Ejecutar las pruebas:

```bash
mvn clean test
```

4. Ejecutar la aplicación:

```bash
java -cp target/classes co.edu.uniajc.logistics.App
```

## Pruebas unitarias

El proyecto cuenta con pruebas para verificar el comportamiento de los patrones implementados, incluyendo:

- Transiciones de estado validas e invalidas.
- Fallos en las validaciones de pedidos.
- Cambios dinámicos de estrategias de envío.
- Incorporación de nuevas estrategias.
- Ejecución y reversión de comandos.
- Notificaciones a los observadores.

**Resultado de la última ejecución:** 34 pruebas ejecutadas, 0 fallidas, 0 errores y 0 omitidas.

## Diagramas UML

La documentación de los diagramas se encuentra en la carpeta `docs/`:

- `Diagrama_Clases.md`: estructura y relaciones entre las clases.
- `Diagrama_Clases.mmd`: código fuente del diagrama de clases.
- `Diagrama_Secuencia.md`: interacción entre los componentes durante el procesamiento de un pedido.

## Autor

Proyecto académico desarrollado para la asignatura **Ingeniería de Software II**, del programa de Ingeniería de Sistemas de la Institución Universitaria Antonio José Camacho.

