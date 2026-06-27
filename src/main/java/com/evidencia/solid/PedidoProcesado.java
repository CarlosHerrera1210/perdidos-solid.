package com.evidencia.solid;

import java.math.BigDecimal;
import java.util.Objects;

public record PedidoProcesado(Pedido pedido, BigDecimal descuento, BigDecimal total) {
    public PedidoProcesado {
        Objects.requireNonNull(pedido, "El pedido es obligatorio");
        Objects.requireNonNull(descuento, "El descuento es obligatorio");
        Objects.requireNonNull(total, "El total es obligatorio");
    }
}
