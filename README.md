#  Banco Digital - Java com Orientação a Objetos - Desafio DIO

Projeto desenvolvido como parte do desafio da Formação Java Developer na plataforma DIO (Digital Innovation One).

## Objetivo

Criar um sistema bancário que simula operações básicas de um banco, como depósito, saque e transferência entre contas, utilizando os conceitos fundamentais de POO.

## Funcionalidades

- ✅ Criação de contas corrente e poupança
- ✅ Depósito em conta
- ✅ Saque de conta
- ✅ Transferência entre contas da mesma instituição
- ✅ Emissão de extrato bancário
- ✅ Numeração automática de contas
- ✅ Validação de saldo para operações
- ✅ Gerenciamento de múltiplas contas por cliente
- ✅ Listagem de todas as contas do banco

## Estrutura do Projeto

```
banco-digital/
├── src/
│   ├── Banco.java
│   ├── Cliente.java
│   ├── Conta.java (classe abstrata)
│   ├── ContaCorrente.java
│   ├── ContaPoupanca.java
│   ├── IConta.java (interface)
│   └── Main.java
└── README.md
```

## Conceitos de POO Aplicados

### 1. **Abstração**
A classe `Conta` é abstrata e define o comportamento comum a todas as contas, permitindo que cada tipo específico implemente suas particularidades.

### 2. **Encapsulamento**
Os atributos das classes são privados/protegidos e acessados através de getters e setters, garantindo a proteção dos dados.

### 3. **Herança**
As classes `ContaCorrente` e `ContaPoupanca` herdam de `Conta`, reutilizando código e especializando comportamentos quando necessário.

### 4. **Polimorfismo**
O método `imprimirExtrato()` é implementado de forma diferente em cada tipo de conta através de sobrescrita (override).

### 5. **Interface**
A interface `IConta` define o contrato que todas as contas devem seguir, garantindo consistência no comportamento.

## Tecnologias Utilizadas

- Java
- IntelliJ IDEA (IDE recomendada)
- Paradigma de Programação Orientada a Objetos

## Como Executar o Projeto

### Pré-requisitos

- JDK 11 ou superior instalado
- IDE Java (IntelliJ IDEA, Eclipse, VS Code, etc.)

### Passos para execução

1. **Clone o repositório**
```bash
git clone https://github.com/seu-usuario/banco-digital.git
cd banco-digital
```

2. **Abra o projeto na sua IDE**
   - No IntelliJ IDEA: File → Open → Selecione a pasta do projeto

3. **Configure o JDK**
   - File → Project Structure → Project → SDK (selecione o JDK instalado)

4. **Marque a pasta src como Source Root**
   - Botão direito na pasta `src` → Mark Directory as → Sources Root

5. **Execute a classe Main**
   - Botão direito em `Main.java` → Run 'Main.main()'
   - Ou use o atalho: `Shift + F10`

## Exemplo de Uso

```java
// Criando o banco
Banco banco = new Banco("Banco Digital DIO");

// Criando clientes
Cliente cliente1 = new Cliente("Fulano de tal", "123.456.789-00");

// Criando contas
ContaCorrente cc = new ContaCorrente(cliente1);
ContaPoupanca cp = new ContaPoupanca(cliente1);

// Realizando operações
cc.depositar(1000);
cc.sacar(200);
cc.transferir(300, cp);

// Imprimindo extrato
cc.imprimirExtrato();
cp.imprimirExtrato();
```

## Saída Esperada

```
Depósito de R$ 1000,00 realizado com sucesso!
Saque de R$ 200,00 realizado com sucesso!
Saque de R$ 300,00 realizado com sucesso!
Depósito de R$ 300,00 realizado com sucesso!
Transferência de R$ 300,00 realizada com sucesso!

=== Extrato Conta Corrente ===
=== Extrato Bancário ===
Cliente: Fulano de tal (CPF: 123.456.789-00)
Agência: 1
Conta: 1
Saldo: R$ 500,00
===========================

=== Extrato Conta Poupança ===
=== Extrato Bancário ===
Cliente: Fulano de tal (CPF: 123.456.789-00)
Agência: 1
Conta: 2
Saldo: R$ 300,00
==============================
```

## Possíveis Melhorias Futuras

- [ ] Implementar taxas de saque e transferência
- [ ] Adicionar limite de saque diário
- [ ] Criar histórico de transações
- [ ] Implementar rendimento para conta poupança
- [ ] Adicionar autenticação com senha
- [ ] Persistência de dados em banco de dados
- [ ] Interface gráfica (GUI)
- [ ] Tratamento de exceções customizado
- [ ] Logs de operações
- [ ] Relatórios financeiros


## Licença
Este projeto foi desenvolvido para fins educacionais como parte do desafio da DIO.

---
## Desenvolvedor
Desenvolvido por Keila Moloni Stefani ⭐ Se este projeto foi útil para você, considere dar uma estrela!

