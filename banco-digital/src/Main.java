public class Main {
    public static void main(String[] args) {
        // Criando o banco
        Banco banco = new Banco("Banco Digital");

        // Criando clientes
        Cliente cliente1 = new Cliente("Fulano de tal", "123.456.789-00");
        Cliente cliente2 = new Cliente("Fulana de tal", "987.654.321-00");

        // Criando contas
        ContaCorrente cc1 = new ContaCorrente(cliente1);
        ContaPoupanca cp1 = new ContaPoupanca(cliente1);
        ContaCorrente cc2 = new ContaCorrente(cliente2);

        // Adicionando contas ao banco
        banco.adicionarConta(cc1);
        banco.adicionarConta(cp1);
        banco.adicionarConta(cc2);

        // Testando operações
        System.out.println("\n===== TESTANDO OPERAÇÕES =====\n");

        // Depósitos
        cc1.depositar(1000);
        cp1.depositar(500);
        cc2.depositar(2000);

        // Imprimindo extratos
        cc1.imprimirExtrato();
        cp1.imprimirExtrato();
        cc2.imprimirExtrato();

        // Realizando saque
        cc1.sacar(200);
        cc1.imprimirExtrato();

        // Realizando transferência
        cc1.transferir(300, cp1);
        cc1.imprimirExtrato();
        cp1.imprimirExtrato();

        // Testando transferência entre clientes diferentes
        cc2.transferir(500, cc1);
        cc2.imprimirExtrato();
        cc1.imprimirExtrato();

        // Listando todas as contas do banco
        banco.listarContas();

        // Testando operação inválida
        System.out.println("=== Testando Operação Inválida ===");
        cc1.sacar(10000); // Tentando sacar mais do que tem
    }
}