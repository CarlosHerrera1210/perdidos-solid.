package com.evidencia.solid;

import java.math.BigDecimal;
import java.util.Objects;

public record Pedido(String id, String cliente, BigDecimal subtotal) {
    public Pedido {
        Objects.requireNonNull(id, "El id del pedido es obligatorio");
        Objects.requireNonNull(cliente, "El cliente es obligatorio");
        Objects.requireNonNull(subtotal, "El subtotal es obligatorio");
        if (id.isBlank()) {
            throw new IllegalArgumentException("El id del pedido no puede estar vacio");
        }
        if (cliente.isBlank()) {
            throw new IllegalArgumentException("El cliente no puede estar vacio");
        }
        if (subtotal.signum() < 0) {
            throw new IllegalArgumentException("El subtotal no puede ser negativo");
        }
    }
}
