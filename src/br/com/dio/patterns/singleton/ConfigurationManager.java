package br.com.dio.patterns.singleton;

/**
 * Padrão SINGLETON
 * 
 * Garante que uma classe tenha apenas uma instância e fornece um ponto global de acesso a ela.
 * 
 * Uso: Gerenciador de configurações da aplicação (como conexão com BD, API keys, etc.)
 * Vantagem: Economia de recursos e garantia de estado único
 */
public class ConfigurationManager {
    
    // Instância única (Eager Initialization)
    private static ConfigurationManager instance = new ConfigurationManager();
    
    // Propriedades de configuração
    private String appName;
    private String version;
    private String environment;
    private int maxConnections;
    
    // Construtor privado para impedir instanciação externa
    private ConfigurationManager() {
        // Configurações padrão
        this.appName = "Sistema de Pedidos";
        this.version = "1.0.0";
        this.environment = "DEVELOPMENT";
        this.maxConnections = 100;
    }
    
    // Método público para obter a instância única
    public static ConfigurationManager getInstance() {
        return instance;
    }
    
    public String getAppName() {
        return appName;
    }
    
    public void setAppName(String appName) {
        this.appName = appName;
    }
    
    public String getVersion() {
        return version;
    }
    
    public void setVersion(String version) {
        this.version = version;
    }
    
    public String getEnvironment() {
        return environment;
    }
    
    public void setEnvironment(String environment) {
        this.environment = environment;
    }
    
    public int getMaxConnections() {
        return maxConnections;
    }
    
    public void setMaxConnections(int maxConnections) {
        this.maxConnections = maxConnections;
    }
    
    public void exibirConfiguracoes() {
        System.out.println("=== CONFIGURAÇÕES DO SISTEMA ===");
        System.out.println("Aplicação: " + appName);
        System.out.println("Versão: " + version);
        System.out.println("Ambiente: " + environment);
        System.out.println("Max Conexões: " + maxConnections);
        System.out.println("================================");
    }
}
