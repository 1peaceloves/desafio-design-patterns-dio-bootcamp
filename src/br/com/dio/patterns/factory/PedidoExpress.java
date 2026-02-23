package br.com.dio.patterns.factory;

/**
 * Pedido do tipo Express (entrega rápida)
 */
public class PedidoExpress extends Pedido {
    
    public PedidoExpress(String id, String cliente, double valor) {
        super(id, cliente, valor);
        this.tipo = "EXPRESS";
    }
    
    @Override
    public void processar() {
        System.out.println("✈️  Processando pedido EXPRESS #" + id);
        System.out.println("   Prioridade: ALTA | Entrega: 24h");
    }
    
    @Override
    public double calcularTaxa() {
        return valor * 0.15;
    }
}
