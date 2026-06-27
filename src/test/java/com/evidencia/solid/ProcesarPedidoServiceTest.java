package com.evidencia.solid;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public final class ProcesarPedidoServiceTest {
    public static void main(String[] args) {
        procesaPedidoRegularConPoliticaIntercambiable();
        procesaPedidoVipConOtraPoliticaSinCambiarElServicio();
        guardaYNotificaUsandoDependenciasInyectadas();
        System.out.println("Pruebas SOLID superadas");
    }

    private static void procesaPedidoRegularConPoliticaIntercambiable() {
        RepositorioFake repositorio = new RepositorioFake();
        NotificadorFake notificador = new NotificadorFake();
        ProcesarPedidoUseCase servicio = new ProcesarPedidoService(repositorio, notificador);

        PedidoProcesado resultado = servicio.procesar(
                new Pedido("PED-001", "Cliente regular", new BigDecimal("100.00")),
                new DescuentoClienteRegular());

        assertBigDecimal("5.00", resultado.descuento(), "descuento regular");
        assertBigDecimal("95.00", resultado.total(), "total regular");
    }

    private static void procesaPedidoVipConOtraPoliticaSinCambiarElServicio() {
        RepositorioFake repositorio = new RepositorioFake();
        NotificadorFake notificador = new NotificadorFake();
        ProcesarPedidoUseCase servicio = new ProcesarPedidoService(repositorio, notificador);

        PedidoProcesado resultado = servicio.procesar(
                new Pedido("PED-002", "Cliente VIP", new BigDecimal("200.00")),
                new DescuentoClienteVip());

        assertBigDecimal("30.00", resultado.descuento(), "descuento VIP");
        assertBigDecimal("170.00", resultado.total(), "total VIP");
    }

    private static void guardaYNotificaUsandoDependenciasInyectadas() {
        RepositorioFake repositorio = new RepositorioFake();
        NotificadorFake notificador = new NotificadorFake();
        ProcesarPedidoUseCase servicio = new ProcesarPedidoService(repositorio, notificador);

        PedidoProcesado resultado = servicio.procesar(
                new Pedido("PED-003", "Cliente prueba", new BigDecimal("50.00")),
                pedido -> new BigDecimal("10.00"));

        assertTrue(repositorio.guardados.contains(resultado), "el repositorio debe guardar el pedido procesado");
        assertTrue(notificador.notificados.contains(resultado), "el notificador debe recibir el pedido procesado");
    }

    private static void assertBigDecimal(String esperado, BigDecimal actual, String mensaje) {
        BigDecimal valorEsperado = new BigDecimal(esperado);
        if (valorEsperado.compareTo(actual) != 0) {
            throw new AssertionError(mensaje + ": esperado " + valorEsperado + " pero fue " + actual);
        }
    }

    private static void assertTrue(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new AssertionError(mensaje);
        }
    }

    private static final class RepositorioFake implements PedidosRepository {
        private final List<PedidoProcesado> guardados = new ArrayList<>();

        @Override
        public void guardar(PedidoProcesado pedidoProcesado) {
            guardados.add(pedidoProcesado);
        }
    }

    private static final class NotificadorFake implements NotificadorPedido {
        private final List<PedidoProcesado> notificados = new ArrayList<>();

        @Override
        public void notificar(PedidoProcesado pedidoProcesado) {
            notificados.add(pedidoProcesado);
        }
    }
}
