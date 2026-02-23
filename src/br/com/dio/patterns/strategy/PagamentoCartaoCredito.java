package br.com.dio.patterns.strategy;

/**
 * Estratégia de pagamento com Cartão de Crédito
 */
public class PagamentoCartaoCredito implements EstrategiaPagamento {
    
    private String numeroCartao;
    private String nomeTitular;
    private String cvv;
    
    public PagamentoCartaoCredito(String numeroCartao, String nomeTitular, String cvv) {
        this.numeroCartao = numeroCartao;
        this.nomeTitular = nomeTitular;
        this.cvv = cvv;
    }
    
    @Override
    public boolean processar(double valor) {
        System.out.println("💳 Processando pagamento com Cartão de Crédito...");
        System.out.println("   Titular: " + nomeTitular);
        System.out.println("   Cartão: **** **** **** " + numeroCartao.substring(numeroCartao.length() - 4));
        System.out.println("   Valor: R$ " + String.format("%.2f", valor));
        System.out.println("   Parcelamento: Até 12x sem juros");
        System.out.println("✅ Pagamento aprovado!");
        return true;
    }
    
    @Override
    public String getNome() {
        return "Cartão de Crédito";
    }
}
