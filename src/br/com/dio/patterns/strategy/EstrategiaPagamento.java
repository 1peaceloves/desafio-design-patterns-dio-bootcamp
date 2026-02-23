package br.com.dio.patterns.strategy;

/**
 * Interface Strategy para diferentes formas de pagamento
 */
public interface EstrategiaPagamento {
    
    /**
     * Processa o pagamento
     * @param valor Valor a ser pago
     * @return true se o pagamento foi aprovado, false caso contrário
     */
    boolean processar(double valor);
    
    /**
     * Retorna o nome da forma de pagamento
     */
    String getNome();
}
