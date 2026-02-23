package br.com.dio.patterns.strategy;

/**
 * Padrão STRATEGY
 * 
 * Define uma família de algoritmos, encapsula cada um deles e os torna intercambiáveis.
 * 
 * Uso: Contexto de pagamento que pode usar diferentes estratégias
 * Vantagem: Permite trocar o algoritmo de pagamento em tempo de execução
 */
public class ProcessadorPagamento {
    
    private EstrategiaPagamento estrategia;
    
    public ProcessadorPagamento(EstrategiaPagamento estrategia) {
        this.estrategia = estrategia;
    }
    
    public void setEstrategia(EstrategiaPagamento estrategia) {
        this.estrategia = estrategia;
    }
    
    public boolean executarPagamento(double valor) {
        System.out.println("\n--- INICIANDO PAGAMENTO ---");
        System.out.println("Método selecionado: " + estrategia.getNome());
        boolean sucesso = estrategia.processar(valor);
        System.out.println("---------------------------\n");
        return sucesso;
    }
}
