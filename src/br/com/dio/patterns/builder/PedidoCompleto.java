package br.com.dio.patterns.builder;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe Pedido Completo (construído pelo Builder)
 */
public class PedidoCompleto {
    
    private final String id;
    private final String cliente;
    private final String endereco;
    private final String telefone;
    private final String email;
    private final List<String> itens;
    private final double valorTotal;
    private final String observacoes;
    private final boolean presente;
    private final String mensagemPresente;
    
    private PedidoCompleto(Builder builder) {
        this.id = builder.id;
        this.cliente = builder.cliente;
        this.endereco = builder.endereco;
        this.telefone = builder.telefone;
        this.email = builder.email;
        this.itens = builder.itens;
        this.valorTotal = builder.valorTotal;
        this.observacoes = builder.observacoes;
        this.presente = builder.presente;
        this.mensagemPresente = builder.mensagemPresente;
    }
    
    public String getId() { return id; }
    public String getCliente() { return cliente; }
    public String getEndereco() { return endereco; }
    public String getTelefone() { return telefone; }
    public String getEmail() { return email; }
    public List<String> getItens() { return itens; }
    public double getValorTotal() { return valorTotal; }
    public String getObservacoes() { return observacoes; }
    public boolean isPresente() { return presente; }
    public String getMensagemPresente() { return mensagemPresente; }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔════════════════════════════════════════╗\n");
        sb.append("║        DETALHES DO PEDIDO              ║\n");
        sb.append("╠════════════════════════════════════════╣\n");
        sb.append(String.format("║ ID: %-34s ║\n", id));
        sb.append(String.format("║ Cliente: %-28s ║\n", cliente));
        
        if (endereco != null) {
            sb.append(String.format("║ Endereço: %-26s ║\n", endereco));
        }
        if (telefone != null) {
            sb.append(String.format("║ Telefone: %-26s ║\n", telefone));
        }
        if (email != null) {
            sb.append(String.format("║ Email: %-29s ║\n", email));
        }
        
        sb.append("║                                        ║\n");
        sb.append("║ Itens:                                 ║\n");
        for (String item : itens) {
            sb.append(String.format("║   • %-34s ║\n", item));
        }
        
        sb.append("║                                        ║\n");
        sb.append(String.format("║ Valor Total: R$ %-21.2f ║\n", valorTotal));
        
        if (observacoes != null && !observacoes.isEmpty()) {
            sb.append(String.format("║ Obs: %-32s ║\n", observacoes));
        }
        
        if (presente) {
            sb.append("║ 🎁 É um presente!                      ║\n");
            if (mensagemPresente != null) {
                sb.append(String.format("║ Mensagem: %-26s ║\n", mensagemPresente));
            }
        }
        
        sb.append("╚════════════════════════════════════════╝\n");
        return sb.toString();
    }
    
    /**
     * Padrão BUILDER
     * 
     * Separa a construção de um objeto complexo de sua representação,
     * permitindo que o mesmo processo de construção crie diferentes representações.
     * 
     * Vantagem: Criação de objetos complexos passo a passo, com código mais legível
     */
    public static class Builder {
        private final String id;
        private final String cliente;
        private String endereco;
        private String telefone;
        private String email;
        private List<String> itens = new ArrayList<>();
        private double valorTotal = 0.0;
        private String observacoes;
        private boolean presente = false;
        private String mensagemPresente;
        
        public Builder(String id, String cliente) {
            this.id = id;
            this.cliente = cliente;
        }
        
        public Builder comEndereco(String endereco) {
            this.endereco = endereco;
            return this;
        }
        
        public Builder comTelefone(String telefone) {
            this.telefone = telefone;
            return this;
        }
        
        public Builder comEmail(String email) {
            this.email = email;
            return this;
        }
        
        public Builder adicionarItem(String item, double valor) {
            this.itens.add(item);
            this.valorTotal += valor;
            return this;
        }
        
        public Builder comObservacoes(String observacoes) {
            this.observacoes = observacoes;
            return this;
        }
        
        public Builder ePresente(boolean presente) {
            this.presente = presente;
            return this;
        }
        
        public Builder comMensagemPresente(String mensagem) {
            this.mensagemPresente = mensagem;
            this.presente = true;
            return this;
        }
        
        public PedidoCompleto build() {
            return new PedidoCompleto(this);
        }
    }
}
