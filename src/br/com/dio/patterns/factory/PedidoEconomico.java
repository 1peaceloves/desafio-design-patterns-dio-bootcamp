package br.com.dio.patterns.factory;

/**
 * Pedido do tipo Econômico (entrega mais lenta, menor custo)
 */
public class PedidoEconomico extends Pedido {
    
    public PedidoEconomico(String id, String cliente, double valor) {
        super(id, cliente, valor);
        this.tipo = "ECONÔMICO";
    }
    
    @Override
    public void processar() {
        System.out.println("🚚 Processando pedido ECONÔMICO #" + id);
        System.out.println("   Prioridade: BAIXA | Entrega: 10-15 dias");
    }
    
    @Override
    public double calcularTaxa() {
        return valor * 0.02;
    }
}
