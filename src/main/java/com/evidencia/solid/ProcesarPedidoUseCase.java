package com.evidencia.solid;

public interface ProcesarPedidoUseCase {
    PedidoProcesado procesar(Pedido pedido, PoliticaDescuento politicaDescuento);
}
