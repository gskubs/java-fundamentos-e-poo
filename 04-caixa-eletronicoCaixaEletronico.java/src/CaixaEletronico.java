import java.util.Scanner;

public class CaixaEletronico {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double saldo = 1000.00;
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n==== Caixa Eletrônico ====");
            System.out.println("1. Consultar Saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Sacar");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Erro: digite apenas números inteiros (1 a 4).");
                continue;
            }

            switch (opcao) {
                case 1:
                    consultarSaldo(saldo);
                    break;
                case 2:
                    double valorDeposito = lerValor(scanner, "Digite o valor para depósito: R$ ");
                    saldo = depositar(saldo, valorDeposito);
                    break;
                case 3:
                    double valorSaque = lerValor(scanner, "Digite o valor para saque: R$ ");
                    saldo = sacar(saldo, valorSaque);
                    break;
                case 4:
                    System.out.println("Encerrando atendimento. Obrigado!");
                    break;
                default:
                    System.out.println("Opção inválida! Escolha entre 1 e 4.");
                    break;
            }
        }

        scanner.close();
    }

    public static void consultarSaldo(double saldo) {
        System.out.printf("Saldo atual: R$ %.2f%n", saldo);
    }

    public static double depositar(double saldoAtual, double valor) {
        if (valor <= 0) {
            System.out.println("Operação cancelada: o valor do depósito deve ser maior que zero.");
            return saldoAtual;
        }
        double novoSaldo = saldoAtual + valor;
        System.out.printf("Depósito realizado! Novo saldo: R$ %.2f%n", novoSaldo);
        return novoSaldo;
    }

    public static double sacar(double saldoAtual, double valor) {
        if (valor <= 0) {
            System.out.println("Operação cancelada: o valor do saque deve ser maior que zero.");
            return saldoAtual;
        }
        if (valor > saldoAtual) {
            System.out.println("Operação cancelada: saldo insuficiente.");
            return saldoAtual;
        }
        double novoSaldo = saldoAtual - valor;
        System.out.printf("Saque realizado! Novo saldo: R$ %.2f%n", novoSaldo);
        return novoSaldo;
    }

    // Método auxiliar para evitar repetição do try-catch na leitura de valores decimais
    public static double lerValor(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Double.parseDouble(scanner.nextLine().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido! Digite um número (ex: 150.50).");
            }
        }
    }
}