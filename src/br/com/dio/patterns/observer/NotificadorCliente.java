package br.com.dio.patterns.observer;

/**
 * Observer concreto - Cliente que recebe notificações
 */
public class NotificadorCliente implements ObservadorPedido {
    
    private String nomeCliente;
    private String email;
    
    public NotificadorCliente(String nomeCliente, String email) {
        this.nomeCliente = nomeCliente;
        this.email = email;
    }
    
    @Override
    public void atualizar(String pedidoId, String novoStatus) {
        System.out.println("📧 EMAIL enviado para " + nomeCliente + " (" + email + ")");
        System.out.println("   Assunto: Atualização do Pedido #" + pedidoId);
        System.out.println("   Mensagem: Seu pedido está " + novoStatus);
    }
}
