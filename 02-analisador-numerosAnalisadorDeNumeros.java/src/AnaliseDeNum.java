import java.util.InputMismatchException;
import java.util.Scanner;

public class AnaliseDeNum {
    public static void main(String[] args) {

        /*O que treina: Laço for, operador de resto da divisão (%) e controle de fluxo.
Requisitos:
Solicite ao usuário um número inteiro positivo.
Informe se o número é par ou ímpar.
Verifique e informe se ele é um número primo (divisível apenas por 1 e por ele mesmo).
Exiba a tabuada de 1 a 10 desse número.
*/

        Scanner scanner = new Scanner(System.in);
        int numeroRecebido = 0;

        System.out.println("==== Analisador de Números ====");

        while (numeroRecebido <= 0) {
            System.out.println("Digite um número inteiro maior que Zero");
            try{
                numeroRecebido = scanner.nextInt();
                if (numeroRecebido <= 0) {
                    System.out.println("Atenção: o número precisa ser maior que zero.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada Invalida! Digite apenas numeros inteiros");
                     scanner.nextLine();
            }
        }
        System.out.println("\n==== Resultado da Análise ====");
        if (numeroRecebido % 2 == 0) {
            System.out.println("• Paridade: " + numeroRecebido + " é PAR.");
        } else {
            System.out.println("• Paridade: " + numeroRecebido + " é ÍMPAR.");
        }

        boolean ehPrimo = true;
        if (numeroRecebido == 1) {
            ehPrimo = false;
        } else {
            for (int i = 2; i <= numeroRecebido / 2; i++) {
                if (numeroRecebido % i == 0) {
                    ehPrimo = false;
                    break;
                }
            }
        }
        if (ehPrimo) {
            System.out.println("• Primo: " + numeroRecebido + " É um número primo.");
            } else {
                System.out.println("• Primo: " + numeroRecebido + " NÃO é um número primo.");
            }


        System.out.println("\n==== Tabuada do " + numeroRecebido + " ====");
        for (int i = 1; i <= 10 ; i++) {
            System.out.println(numeroRecebido + " x " + i + " = " + (numeroRecebido * i));
        }

        scanner.close();
    }
}
