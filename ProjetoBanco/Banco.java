package ProjetoBanco;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private List<Conta> contas;

    public Banco() {
        contas = new ArrayList<>();
    }

    public void adicionarConta(Conta conta) {
        contas.add(conta);
    }

    public Conta buscarConta(int numero) {
        for (Conta c : contas) {
            if (c.getNumero() == numero) return c;
        }
        return null;
    }

    public void exibirRelatorioGeral() {
        System.out.println("\n=== RELATÓRIO DE CONTAS CADASTRADAS ===");
        for (Conta c : contas) {
            System.out.println("Conta " + c.getNumero() + " | Titular: " + c.getTitular() + " | Saldo: R$" + c.getSaldo());
        }
    }

    public List<Conta> getContas() {
        return contas;
    }
}

