import br.com.dio.patterns.singleton.ConfigurationManager;
import br.com.dio.patterns.factory.*;
import br.com.dio.patterns.strategy.*;
import br.com.dio.patterns.observer.*;
import br.com.dio.patterns.builder.PedidoCompleto;

/**
 * Classe principal demonstrando todos os Design Patterns implementados
 * 
 * Padrões demonstrados:
 * 1. SINGLETON - ConfigurationManager
 * 2. FACTORY - PedidoFactory
 * 3. STRATEGY - Estratégias de Pagamento
 * 4. OBSERVER - Notificações de Status
 * 5. BUILDER - Construção de Pedido Completo
 */
public class Main {
    
    public static void main(String[] args) {
        
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║          SISTEMA DE GERENCIAMENTO DE PEDIDOS                 ║");
        System.out.println("║           Demonstração de Design Patterns                    ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝\n");
        
        // ============================================================
        // 1. SINGLETON - Configuração única do sistema
        // ============================================================
        System.out.println("\n█ 1. PADRÃO SINGLETON - Configuração do Sistema\n");
        
        ConfigurationManager config = ConfigurationManager.getInstance();
        config.exibirConfiguracoes();
        
        // Modificando configurações
        config.setEnvironment("PRODUCTION");
        config.setMaxConnections(500);
        
        // Obtendo a mesma instância em outro ponto do código
        ConfigurationManager config2 = ConfigurationManager.getInstance();
        System.out.println("\n✅ Confirmando Singleton: " + (config == config2 ? "Mesma instância!" : "Instâncias diferentes"));
        
        // ============================================================
        // 2. FACTORY - Criação de diferentes tipos de pedidos
        // ============================================================
        System.out.println("\n\n█ 2. PADRÃO FACTORY - Criação de Pedidos\n");
        
        Pedido pedidoExpress = PedidoFactory.criarPedido(
            PedidoFactory.TipoPedido.EXPRESS, 
            "001", 
            "João Silva", 
            250.00
        );
        
        Pedido pedidoNormal = PedidoFactory.criarPedido(
            PedidoFactory.TipoPedido.NORMAL, 
            "002", 
            "Maria Santos", 
            150.00
        );
        
        Pedido pedidoEconomico = PedidoFactory.criarPedido(
            PedidoFactory.TipoPedido.ECONOMICO, 
            "003", 
            "Carlos Oliveira", 
            100.00
        );
        
        // Processando os pedidos
        pedidoExpress.processar();
        System.out.println(pedidoExpress + "\n");
        
        pedidoNormal.processar();
        System.out.println(pedidoNormal + "\n");
        
        pedidoEconomico.processar();
        System.out.println(pedidoEconomico + "\n");
        
        // ============================================================
        // 3. STRATEGY - Diferentes formas de pagamento
        // ============================================================
        System.out.println("\n█ 3. PADRÃO STRATEGY - Formas de Pagamento\n");
        
        double valorPagamento = 350.00;
        
        // Pagamento com Cartão de Crédito
        ProcessadorPagamento processador = new ProcessadorPagamento(
            new PagamentoCartaoCredito("1234567890123456", "João Silva", "123")
        );
        processador.executarPagamento(valorPagamento);
        
        // Trocando estratégia para PIX
        processador.setEstrategia(new PagamentoPix("joao.silva@email.com"));
        processador.executarPagamento(valorPagamento);
        
        // Trocando estratégia para Boleto
        processador.setEstrategia(new PagamentoBoleto("123.456.789-00"));
        processador.executarPagamento(valorPagamento);
        
        // ============================================================
        // 4. OBSERVER - Notificações de mudança de status
        // ============================================================
        System.out.println("\n█ 4. PADRÃO OBSERVER - Sistema de Notificações\n");
        
        // Criando o gerenciador de pedido
        GerenciadorPedido gerenciador = new GerenciadorPedido("PED-12345");
        
        // Registrando observadores
        ObservadorPedido notifCliente = new NotificadorCliente("Ana Costa", "ana@email.com");
        ObservadorPedido notifSMS = new NotificadorSMS("(11) 98765-4321");
        ObservadorPedido notifLog = new NotificadorLog();
        
        gerenciador.adicionarObservador(notifCliente);
        gerenciador.adicionarObservador(notifSMS);
        gerenciador.adicionarObservador(notifLog);
        
        // Simulando mudanças de status
        gerenciador.atualizarStatus("EM PROCESSAMENTO");
        gerenciador.atualizarStatus("ENVIADO");
        gerenciador.atualizarStatus("EM TRÂNSITO");
        gerenciador.atualizarStatus("ENTREGUE");
        
        // ============================================================
        // 5. BUILDER - Construção de pedido complexo
        // ============================================================
        System.out.println("\n█ 5. PADRÃO BUILDER - Construção de Pedido Complexo\n");
        
        // Criando um pedido simples
        PedidoCompleto pedidoSimples = new PedidoCompleto.Builder("PED-001", "Pedro Alves")
            .adicionarItem("Notebook Dell", 3500.00)
            .adicionarItem("Mouse Logitech", 150.00)
            .build();
        
        System.out.println(pedidoSimples);
        
        // Criando um pedido completo com todas as opções
        PedidoCompleto pedidoCompleto = new PedidoCompleto.Builder("PED-002", "Fernanda Lima")
            .comEndereco("Rua das Flores, 123 - São Paulo/SP")
            .comTelefone("(11) 91234-5678")
            .comEmail("fernanda@email.com")
            .adicionarItem("Livro 'Design Patterns'", 89.90)
            .adicionarItem("Livro 'Clean Code'", 79.90)
            .adicionarItem("Livro 'Refactoring'", 95.00)
            .comObservacoes("Entregar após às 18h")
            .comMensagemPresente("Parabéns pelo aniversário! 🎉")
            .build();
        
        System.out.println(pedidoCompleto);
        
        // ============================================================
        // RESUMO FINAL
        // ============================================================
        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                    RESUMO DOS PADRÕES                        ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║ ✅ SINGLETON    - Instância única (ConfigurationManager)    ║");
        System.out.println("║ ✅ FACTORY      - Criação de pedidos (Express/Normal/Eco)   ║");
        System.out.println("║ ✅ STRATEGY     - Formas de pagamento intercambiáveis       ║");
        System.out.println("║ ✅ OBSERVER     - Notificações automáticas de status        ║");
        System.out.println("║ ✅ BUILDER      - Construção fluente de objetos complexos   ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝\n");
        
        System.out.println("🎯 Projeto completo! Todos os padrões foram demonstrados com sucesso!");
        System.out.println("📚 Estude o código-fonte para entender cada implementação.\n");
    }
}
