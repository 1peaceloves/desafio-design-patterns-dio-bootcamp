package br.com.dio.patterns.factory;

/**
 * Pedido do tipo Normal (entrega padrão)
 */
public class PedidoNormal extends Pedido {
    
    public PedidoNormal(String id, String cliente, double valor) {
        super(id, cliente, valor);
        this.tipo = "NORMAL";
    }
    
    @Override
    public void processar() {
        System.out.println("📦 Processando pedido NORMAL #" + id);
        System.out.println("   Prioridade: MÉDIA | Entrega: 5-7 dias");
    }
    
    @Override
    public double calcularTaxa() {
        return valor * 0.05;
    }
}
