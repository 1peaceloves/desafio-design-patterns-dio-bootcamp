package br.com.dio.patterns.strategy;

/**
 * Estratégia de pagamento com Boleto
 */
public class PagamentoBoleto implements EstrategiaPagamento {
    
    private String cpf;
    
    public PagamentoBoleto(String cpf) {
        this.cpf = cpf;
    }
    
    @Override
    public boolean processar(double valor) {
        System.out.println("🧾 Processando pagamento com Boleto...");
        System.out.println("   CPF: " + cpf);
        System.out.println("   Valor: R$ " + String.format("%.2f", valor));
        System.out.println("   Vencimento: 3 dias úteis");
        System.out.println("   Código de barras: 23793.38128 60000.012345 67891.234567 8 12340000012345");
        System.out.println("✅ Boleto gerado com sucesso!");
        return true;
    }
    
    @Override
    public String getNome() {
        return "Boleto Bancário";
    }
}
