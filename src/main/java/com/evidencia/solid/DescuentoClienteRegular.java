package com.evidencia.solid;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class DescuentoClienteRegular implements PoliticaDescuento {
    private static final BigDecimal PORCENTAJE = new BigDecimal("0.05");

    @Override
    public BigDecimal calcularDescuento(Pedido pedido) {
        return pedido.subtotal().multiply(PORCENTAJE).setScale(2, RoundingMode.HALF_UP);
    }
}
