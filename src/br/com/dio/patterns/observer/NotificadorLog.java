package br.com.dio.patterns.observer;

/**
 * Observer concreto - Sistema de LOG
 */
public class NotificadorLog implements ObservadorPedido {
    
    @Override
    public void atualizar(String pedidoId, String novoStatus) {
        System.out.println("📝 LOG registrado no sistema:");
        System.out.println("   [" + java.time.LocalDateTime.now() + "] Pedido #" + pedidoId + " - Status: " + novoStatus);
    }
}
