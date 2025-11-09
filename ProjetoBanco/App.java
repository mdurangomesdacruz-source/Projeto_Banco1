package ProjetoBanco;

import java.util.Scanner;

public class App {
    private static Banco banco = new Banco();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Criar conta");
            System.out.println("2. Login");
            System.out.println("3. Relatório geral");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> criarConta();
                case 2 -> login();
                case 3 -> banco.exibirRelatorioGeral();
                case 0 -> System.out.println("Encerrando o sistema...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private static void criarConta() {
        System.out.print("Nome do titular: ");
        String nome = sc.nextLine();
        System.out.print("Senha: ");
        String senha = sc.nextLine();
        System.out.print("Saldo inicial: ");
        double saldo = sc.nextDouble();

        Conta novaConta = new Conta(nome, senha, saldo);
        banco.adicionarConta(novaConta);
        System.out.println("Conta criada com sucesso! Número: " + novaConta.getNumero());
    }

    private static void login() {
        System.out.print("Número da conta: ");
        int numero = sc.nextInt();
        sc.nextLine();
        System.out.print("Senha: ");
        String senha = sc.nextLine();

        Conta conta = banco.buscarConta(numero);
        if (conta != null && conta.validarSenha(senha)) {
            menuConta(conta);
        } else {
            System.out.println("Conta ou senha inválida.");
        }
    }

    private static void menuConta(Conta conta) {
        int opcao;
        do {
            System.out.println("\n=== MENU CONTA (" + conta.getTitular() + ") ===");
            System.out.println("1. Depósito");
            System.out.println("2. Saque");
            System.out.println("3. Transferência");
            System.out.println("4. Consultar saldo");
            System.out.println("5. Ver extrato");
            System.out.println("0. Logout");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Valor do depósito: ");
                    double valor = sc.nextDouble();
                    conta.depositar(valor);
                    System.out.println("Depósito realizado!");
                }
                case 2 -> {
                    System.out.print("Valor do saque: ");
                    double valor = sc.nextDouble();
                    if (conta.sacar(valor))
                        System.out.println("Saque realizado!");
                    else
                        System.out.println("Saque negado (saldo insuficiente ou limite diário atingido).");
                }
                case 3 -> {
                    System.out.print("Número da conta destino: ");
                    int numDestino = sc.nextInt();
                    System.out.print("Valor: ");
                    double valor = sc.nextDouble();

                    Conta destino = banco.buscarConta(numDestino);
                    if (destino != null && conta.transferir(destino, valor))
                        System.out.println("Transferência realizada!");
                    else
                        System.out.println("Falha na transferência.");
                }
                case 4 -> System.out.println("Saldo atual: R$" + conta.getSaldo());
                case 5 -> conta.exibirExtrato();
                case 0 -> System.out.println("Logout efetuado.");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}
