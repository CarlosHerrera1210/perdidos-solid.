package com.evidencia.solid;

import java.math.BigDecimal;

public final class Application {
    private Application() {
    }

    public static void main(String[] args) {
        PedidosRepositoryMemoria repositorio = new PedidosRepositoryMemoria();
        NotificadorPedido notificador = new NotificadorPedidoConsola();
        ProcesarPedidoUseCase procesador = new ProcesarPedidoService(repositorio, notificador);

        procesador.procesar(
                new Pedido("PED-100", "Cliente regular", new BigDecimal("120.00")),
                new DescuentoClienteRegular());

        procesador.procesar(
                new Pedido("PED-200", "Cliente VIP", new BigDecimal("320.00")),
                new DescuentoClienteVip());

        System.out.println("Pedidos guardados: " + repositorio.listar().size());
    }
}
