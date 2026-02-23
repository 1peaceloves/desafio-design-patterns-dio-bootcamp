# 🎯 Sistema de Gerenciamento de Pedidos - Design Patterns

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)
[![Design Patterns](https://img.shields.io/badge/Design%20Patterns-5-blue.svg)](https://refactoring.guru/design-patterns)
[![Status](https://img.shields.io/badge/Status-Completo-success.svg)]()

Projeto desenvolvido para o **Desafio de Design Patterns da DIO**, demonstrando a aplicação prática de **5 padrões de projeto** em um sistema real de gerenciamento de pedidos.

---

## 📚 Padrões de Projeto Implementados

### 1️⃣ **Singleton** - Configuração Única do Sistema
- **Classe:** `ConfigurationManager`
- **Problema resolvido:** Garantir uma única instância de configuração em toda a aplicação
- **Uso prático:** Gerenciamento de configurações globais (ambiente, conexões, versão)
- **Vantagem:** Economia de recursos e consistência de estado

```java
ConfigurationManager config = ConfigurationManager.getInstance();
config.setEnvironment("PRODUCTION");
```

---

### 2️⃣ **Factory** - Criação de Pedidos
- **Classe:** `PedidoFactory`
- **Problema resolvido:** Centralizar e simplificar a criação de diferentes tipos de pedidos
- **Tipos criados:** Express, Normal, Econômico
- **Vantagem:** Desacoplamento e facilidade para adicionar novos tipos

```java
Pedido pedido = PedidoFactory.criarPedido(
    TipoPedido.EXPRESS, 
    "001", 
    "João Silva", 
    250.00
);
```

---

### 3️⃣ **Strategy** - Formas de Pagamento
- **Interface:** `EstrategiaPagamento`
- **Problema resolvido:** Permitir diferentes algoritmos de pagamento intercambiáveis
- **Estratégias:** Cartão de Crédito, PIX, Boleto
- **Vantagem:** Flexibilidade para trocar a forma de pagamento em tempo de execução

```java
ProcessadorPagamento processador = new ProcessadorPagamento(
    new PagamentoPix("email@example.com")
);
processador.executarPagamento(350.00);

// Trocar estratégia facilmente
processador.setEstrategia(new PagamentoCartaoCredito(...));
```

---

### 4️⃣ **Observer** - Sistema de Notificações
- **Classe:** `GerenciadorPedido`
- **Problema resolvido:** Notificar múltiplos sistemas quando o status do pedido muda
- **Observadores:** Email, SMS, Log
- **Vantagem:** Desacoplamento entre o gerenciador e os notificadores

```java
GerenciadorPedido gerenciador = new GerenciadorPedido("PED-001");
gerenciador.adicionarObservador(new NotificadorCliente(...));
gerenciador.adicionarObservador(new NotificadorSMS(...));
gerenciador.atualizarStatus("ENVIADO"); // Notifica todos
```

---

### 5️⃣ **Builder** - Construção de Objetos Complexos
- **Classe:** `PedidoCompleto.Builder`
- **Problema resolvido:** Criar objetos complexos com múltiplos parâmetros opcionais
- **Vantagem:** Código mais legível e flexível (fluent interface)

```java
PedidoCompleto pedido = new PedidoCompleto.Builder("PED-001", "Cliente")
    .comEndereco("Rua ABC, 123")
    .comTelefone("(11) 98765-4321")
    .adicionarItem("Produto 1", 99.90)
    .adicionarItem("Produto 2", 149.90)
    .comMensagemPresente("Parabéns! 🎉")
    .build();
```

---

## 🏗️ Estrutura do Projeto

```
desafio-design-patterns/
├── README.md
└── src/
    ├── Main.java
    └── br/com/dio/patterns/
        ├── singleton/
        │   └── ConfigurationManager.java
        ├── factory/
        │   ├── Pedido.java
        │   ├── PedidoExpress.java
        │   ├── PedidoNormal.java
        │   ├── PedidoEconomico.java
        │   └── PedidoFactory.java
        ├── strategy/
        │   ├── EstrategiaPagamento.java
        │   ├── PagamentoCartaoCredito.java
        │   ├── PagamentoPix.java
        │   ├── PagamentoBoleto.java
        │   └── ProcessadorPagamento.java
        ├── observer/
        │   ├── ObservadorPedido.java
        │   ├── NotificadorCliente.java
        │   ├── NotificadorSMS.java
        │   ├── NotificadorLog.java
        │   └── GerenciadorPedido.java
        └── builder/
            └── PedidoCompleto.java
```

---

## 🚀 Como Executar

### Pré-requisitos
- Java JDK 11 ou superior
- Terminal/CMD

### Compilar
```bash
cd src
javac Main.java br/com/dio/patterns/*/*.java
```

### Executar
```bash
java Main
```

---

## 💡 O Que Você Vai Ver ao Executar

O programa demonstra **todos os 5 padrões em ação**:

1. ✅ **Singleton** - Configuração única compartilhada
2. ✅ **Factory** - Criação de 3 tipos diferentes de pedidos
3. ✅ **Strategy** - Pagamento com 3 formas diferentes (Cartão, PIX, Boleto)
4. ✅ **Observer** - Notificações automáticas por Email, SMS e Log
5. ✅ **Builder** - Construção de pedidos simples e complexos

---

## 📖 Conceitos Aplicados

### Princípios SOLID
- **Single Responsibility:** Cada classe tem uma única responsabilidade
- **Open/Closed:** Fácil adicionar novos tipos sem modificar código existente
- **Liskov Substitution:** Subtipos podem substituir tipos base
- **Interface Segregation:** Interfaces específicas e coesas
- **Dependency Inversion:** Dependência de abstrações, não de implementações

### Boas Práticas
- ✅ Código bem documentado (JavaDoc)
- ✅ Nomenclatura clara e descritiva
- ✅ Separação de responsabilidades
- ✅ Encapsulamento adequado
- ✅ Uso de constantes e enums

---

## 🎓 Aprendizados

Este projeto demonstra:

1. **Como aplicar múltiplos padrões** em um sistema real
2. **Quando usar cada padrão** e seus benefícios
3. **Integração entre padrões** (podem ser combinados)
4. **Código limpo e manutenível** com design patterns

---

## 🔗 Referências

- [Refactoring Guru - Design Patterns](https://refactoring.guru/design-patterns)
- [GoF Design Patterns](https://en.wikipedia.org/wiki/Design_Patterns)
- [Java Design Patterns](https://java-design-patterns.com/)
- [DIO - Digital Innovation One](https://www.dio.me/)

---

## 👨‍💻 Autor

Desenvolvido como parte do **Desafio de Design Patterns da DIO**

### 📌 Padrões Demonstrados:
| Padrão | Categoria | Complexidade |
|--------|-----------|--------------|
| Singleton | Criacional | ⭐ Fácil |
| Factory | Criacional | ⭐⭐ Média |
| Builder | Criacional | ⭐⭐ Média |
| Strategy | Comportamental | ⭐⭐ Média |
| Observer | Comportamental | ⭐⭐⭐ Avançada |

---

## 📝 Licença

Este projeto é de código aberto e está disponível para fins educacionais.

---

## 🎯 Próximos Passos (Evolução Possível)

- [ ] Adicionar persistência com banco de dados
- [ ] Implementar padrão **Decorator** para adicionar recursos aos pedidos
- [ ] Adicionar padrão **Chain of Responsibility** para validações
- [ ] Criar API REST com Spring Boot
- [ ] Adicionar testes unitários (JUnit)
- [ ] Implementar padrão **Facade** para simplificar a interface

---

**⭐ Se este projeto foi útil, considere dar uma estrela no repositório!**
