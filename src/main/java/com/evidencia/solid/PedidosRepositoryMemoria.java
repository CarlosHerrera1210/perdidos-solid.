package com.evidencia.solid;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class PedidosRepositoryMemoria implements PedidosRepository {
    private final List<PedidoProcesado> pedidos = new ArrayList<>();

    @Override
    public void guardar(PedidoProcesado pedidoProcesado) {
        pedidos.add(pedidoProcesado);
    }

    public List<PedidoProcesado> listar() {
        return Collections.unmodifiableList(pedidos);
    }
}
