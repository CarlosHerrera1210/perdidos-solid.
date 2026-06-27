package com.evidencia.solid;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class ProcesarPedidoService implements ProcesarPedidoUseCase {
    private final PedidosRepository pedidosRepository;
    private final NotificadorPedido notificadorPedido;

    public ProcesarPedidoService(PedidosRepository pedidosRepository, NotificadorPedido notificadorPedido) {
        this.pedidosRepository = Objects.requireNonNull(pedidosRepository, "El repositorio es obligatorio");
        this.notificadorPedido = Objects.requireNonNull(notificadorPedido, "El notificador es obligatorio");
    }

    @Override
    public PedidoProcesado procesar(Pedido pedido, PoliticaDescuento politicaDescuento) {
        Objects.requireNonNull(pedido, "El pedido es obligatorio");
        Objects.requireNonNull(politicaDescuento, "La politica de descuento es obligatoria");

        BigDecimal descuento = politicaDescuento.calcularDescuento(pedido).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = pedido.subtotal().subtract(descuento).setScale(2, RoundingMode.HALF_UP);
        PedidoProcesado pedidoProcesado = new PedidoProcesado(pedido, descuento, total);

        pedidosRepository.guardar(pedidoProcesado);
        notificadorPedido.notificar(pedidoProcesado);

        return pedidoProcesado;
    }
}
