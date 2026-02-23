package br.com.dio.patterns.observer;

/**
 * Interface Observer - observadores que serão notificados
 */
public interface ObservadorPedido {
    
    /**
     * Método chamado quando o status do pedido muda
     * @param pedidoId ID do pedido
     * @param novoStatus Novo status do pedido
     */
    void atualizar(String pedidoId, String novoStatus);
}
