package ProjetoBanco;

import java.util.ArrayList;
import java.util.List;

public class Conta {
    private static int contador = 1000; // Gera números automáticos
    private int numero;
    private String titular;
    private String senha;
    private double saldo;
    private List<String> extrato;
    private int operacoesHoje;

    public Conta(String titular, String senha, double saldoInicial) {
        this.numero = contador++;
        this.titular = titular;
        this.senha = senha;
        this.saldo = saldoInicial;
        this.extrato = new ArrayList<>();
        this.operacoesHoje = 0;
        extrato.add("Conta criada com saldo inicial: R$" + saldoInicial);
    }

    public int getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean validarSenha(String senha) {
        return this.senha.equals(senha);
    }

    public boolean podeOperar() {
        return operacoesHoje < 3;
    }

    public void registrarOperacao() {
        operacoesHoje++;
    }

    public void depositar(double valor) {
        saldo += valor;
        extrato.add("Depósito: +R$" + valor);
    }

    public boolean sacar(double valor) {
        if (valor <= saldo && podeOperar()) {
            saldo -= valor;
            registrarOperacao();
            extrato.add("Saque: -R$" + valor);
            return true;
        }
        return false;
    }

    public boolean transferir(Conta destino, double valor) {
        if (valor <= saldo && podeOperar()) {
            saldo -= valor;
            destino.saldo += valor;
            registrarOperacao();
            extrato.add("Transferência para conta " + destino.numero + ": -R$" + valor);
            destino.extrato.add("Transferência recebida da conta " + numero + ": +R$" + valor);
            return true;
        }
        return false;
    }

    public void exibirExtrato() {
        System.out.println("=== Extrato da Conta " + numero + " ===");
        for (String operacao : extrato) {
            System.out.println(operacao);
        }
        System.out.println("Saldo atual: R$" + saldo);
    }

    public void resetarOperacoesDiarias() {
        operacoesHoje = 0;
    }
}

