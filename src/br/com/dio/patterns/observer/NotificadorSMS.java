package br.com.dio.patterns.observer;

/**
 * Observer concreto - Notificação SMS
 */
public class NotificadorSMS implements ObservadorPedido {
    
    private String telefone;
    
    public NotificadorSMS(String telefone) {
        this.telefone = telefone;
    }
    
    @Override
    public void atualizar(String pedidoId, String novoStatus) {
        System.out.println("📱 SMS enviado para " + telefone);
        System.out.println("   Mensagem: Pedido #" + pedidoId + " - " + novoStatus);
    }
}
