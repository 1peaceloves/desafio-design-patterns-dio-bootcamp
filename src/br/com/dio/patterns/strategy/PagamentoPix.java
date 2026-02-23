package br.com.dio.patterns.strategy;

/**
 * Estratégia de pagamento com PIX
 */
public class PagamentoPix implements EstrategiaPagamento {
    
    private String chavePix;
    
    public PagamentoPix(String chavePix) {
        this.chavePix = chavePix;
    }
    
    @Override
    public boolean processar(double valor) {
        System.out.println("⚡ Processando pagamento com PIX...");
        System.out.println("   Chave PIX: " + chavePix);
        System.out.println("   Valor: R$ " + String.format("%.2f", valor));
        System.out.println("   Desconto: 5% (pagamento à vista)");
        double valorComDesconto = valor * 0.95;
        System.out.println("   Valor final: R$ " + String.format("%.2f", valorComDesconto));
        System.out.println("✅ Pagamento confirmado instantaneamente!");
        return true;
    }
    
    @Override
    public String getNome() {
        return "PIX";
    }
}
