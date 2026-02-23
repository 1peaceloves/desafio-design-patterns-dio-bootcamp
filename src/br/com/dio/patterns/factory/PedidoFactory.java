package br.com.dio.patterns.factory;

/**
 * Padrão FACTORY
 * 
 * Define uma interface para criar objetos, mas deixa as subclasses decidirem qual classe instanciar.
 * 
 * Uso: Criação de diferentes tipos de pedidos sem expor a lógica de criação
 * Vantagem: Desacoplamento e facilidade para adicionar novos tipos
 */
public class PedidoFactory {
    
    public enum TipoPedido {
        EXPRESS,
        NORMAL,
        ECONOMICO
    }
    
    /**
     * Método Factory para criar pedidos
     * @param tipo Tipo do pedido (EXPRESS, NORMAL, ECONOMICO)
     * @param id Identificador único
     * @param cliente Nome do cliente
     * @param valor Valor do pedido
     * @return Instância do pedido criado
     */
    public static Pedido criarPedido(TipoPedido tipo, String id, String cliente, double valor) {
        switch (tipo) {
            case EXPRESS:
                return new PedidoExpress(id, cliente, valor);
            case NORMAL:
                return new PedidoNormal(id, cliente, valor);
            case ECONOMICO:
                return new PedidoEconomico(id, cliente, valor);
            default:
                throw new IllegalArgumentException("Tipo de pedido inválido: " + tipo);
        }
    }
}
