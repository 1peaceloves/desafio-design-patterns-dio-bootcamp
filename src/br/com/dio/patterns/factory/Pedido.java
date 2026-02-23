package br.com.dio.patterns.factory;

/**
 * Classe base para todos os pedidos
 */
public abstract class Pedido {
    
    protected String id;
    protected String cliente;
    protected double valor;
    protected String tipo;
    
    public Pedido(String id, String cliente, double valor) {
        this.id = id;
        this.cliente = cliente;
        this.valor = valor;
    }
    
    public abstract void processar();
    
    public abstract double calcularTaxa();
    
    public String getId() {
        return id;
    }
    
    public String getCliente() {
        return cliente;
    }
    
    public double getValor() {
        return valor;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    @Override
    public String toString() {
        return String.format("Pedido %s [ID: %s, Cliente: %s, Valor: R$ %.2f, Taxa: R$ %.2f]", 
                tipo, id, cliente, valor, calcularTaxa());
    }
}
