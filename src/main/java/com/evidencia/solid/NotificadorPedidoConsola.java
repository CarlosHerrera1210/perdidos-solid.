package com.evidencia.solid;

public final class NotificadorPedidoConsola implements NotificadorPedido {
    @Override
    public void notificar(PedidoProcesado pedidoProcesado) {
        System.out.printf(
                "Pedido %s procesado para %s. Total: $%s%n",
                pedidoProcesado.pedido().id(),
                pedidoProcesado.pedido().cliente(),
                pedidoProcesado.total());
    }
}
