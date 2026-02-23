package br.com.dio.patterns.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Padrão OBSERVER
 * 
 * Define uma dependência um-para-muitos entre objetos, de modo que quando um objeto muda de estado,
 * todos os seus dependentes são notificados e atualizados automaticamente.
 * 
 * Uso: Gerenciar o status do pedido e notificar múltiplos observadores (cliente, log, SMS)
 * Vantagem: Desacoplamento entre o subject e os observers
 */
public class GerenciadorPedido {
    
    private String pedidoId;
    private String status;
    private List<ObservadorPedido> observadores;
    
    public GerenciadorPedido(String pedidoId) {
        this.pedidoId = pedidoId;
        this.status = "CRIADO";
        this.observadores = new ArrayList<>();
    }
    
    public void adicionarObservador(ObservadorPedido observador) {
        observadores.add(observador);
        System.out.println("✅ Observador adicionado para o pedido #" + pedidoId);
    }
    
    public void removerObservador(ObservadorPedido observador) {
        observadores.remove(observador);
        System.out.println("❌ Observador removido do pedido #" + pedidoId);
    }
    
    public void atualizarStatus(String novoStatus) {
        System.out.println("\n🔄 Atualizando status do pedido #" + pedidoId + ": " + status + " → " + novoStatus);
        this.status = novoStatus;
        notificarObservadores();
    }
    
    private void notificarObservadores() {
        System.out.println("\n📢 Notificando " + observadores.size() + " observador(es)...\n");
        for (ObservadorPedido observador : observadores) {
            observador.atualizar(pedidoId, status);
        }
        System.out.println();
    }
    
    public String getStatus() {
        return status;
    }
    
    public String getPedidoId() {
        return pedidoId;
    }
}
