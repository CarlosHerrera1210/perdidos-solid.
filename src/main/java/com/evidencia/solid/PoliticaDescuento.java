package com.evidencia.solid;

import java.math.BigDecimal;

@FunctionalInterface
public interface PoliticaDescuento {
    BigDecimal calcularDescuento(Pedido pedido);
}
