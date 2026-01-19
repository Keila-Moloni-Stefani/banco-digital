import java.util.ArrayList;
import java.util.List;

public class Banco {
    private String nome;
    private List<Conta> contas;

    public Banco(String nome) {
        this.nome = nome;
        this.contas = new ArrayList<>();
    }

    public void adicionarConta(Conta conta) {
        contas.add(conta);
        System.out.println("Conta adicionada com sucesso ao banco " + nome);
    }

    public void listarContas() {
        System.out.println("\n=== Contas do Banco " + nome + " ===");
        for (Conta conta : contas) {
            String tipoConta = conta instanceof ContaCorrente ? "Corrente" : "Poupança";
            System.out.println("Tipo: " + tipoConta + " | Agência: " + conta.getAgencia() +
                    " | Conta: " + conta.getNumero() + " | Cliente: " + conta.getCliente().getNome());
        }
        System.out.println("===============================\n");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Conta> getContas() {
        return contas;
    }
}