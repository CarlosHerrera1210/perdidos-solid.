# perdidos-solid

Proyecto Java para la evidencia **GA1-AA1-EV03**, basado en un caso de uso de procesamiento de pedidos y refactorizacion con principios SOLID.

El objetivo es mostrar como separar responsabilidades, depender de abstracciones, inyectar dependencias por constructor y permitir politicas de descuento intercambiables sin modificar el servicio principal.

## Principios SOLID aplicados

- **S - Single Responsibility Principle:** cada clase tiene una responsabilidad clara. `ProcesarPedidoService` coordina el caso de uso, las politicas calculan descuentos, el repositorio guarda y el notificador informa.
- **O - Open/Closed Principle:** se pueden agregar nuevas politicas de descuento implementando `PoliticaDescuento`, sin cambiar `ProcesarPedidoService`.
- **L - Liskov Substitution Principle:** cualquier implementacion de `PoliticaDescuento`, `PedidosRepository` o `NotificadorPedido` puede reemplazar a otra sin romper el servicio.
- **I - Interface Segregation Principle:** las interfaces son pequenas y especificas: guardar pedidos, notificar pedidos o calcular descuentos.
- **D - Dependency Inversion Principle:** el servicio depende de abstracciones e inyecta sus dependencias por constructor.

## Clases e interfaces principales

- `ProcesarPedidoUseCase`: contrato del caso de uso para procesar pedidos.
- `PedidosRepository`: abstraccion para guardar pedidos procesados.
- `NotificadorPedido`: abstraccion para notificar el resultado de un pedido.
- `PoliticaDescuento`: contrato para calcular descuentos.
- `DescuentoClienteRegular`: politica de descuento del 5%.
- `DescuentoClienteVip`: politica de descuento del 15%.
- `ProcesarPedidoService`: servicio de aplicacion que calcula el pedido, guarda el resultado y notifica.
- `Pedido`: datos de entrada del pedido.
- `PedidoProcesado`: resultado del procesamiento.
- `PedidosRepositoryMemoria`: implementacion simple en memoria para la demostracion.
- `NotificadorPedidoConsola`: implementacion simple por consola para la demostracion.
- `Application`: clase ejecutable con ejemplos de uso.

## Como ejecutar

Desde la carpeta `perdidos-solid`:

```powershell
Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName } > sources.txt
javac -encoding UTF-8 -d out @sources.txt
java -cp out com.evidencia.solid.ProcesarPedidoServiceTest
java -cp out com.evidencia.solid.Application
```

Salida esperada de las pruebas:

```text
Pruebas SOLID superadas
```

## Evidencia de funcionamiento

La clase `ProcesarPedidoServiceTest` verifica que:

- Un cliente regular recibe el descuento esperado.
- Un cliente VIP recibe otra politica de descuento sin cambiar el servicio.
- El servicio guarda y notifica usando dependencias inyectadas.

La clase `Application` muestra dos pedidos procesados por consola.
