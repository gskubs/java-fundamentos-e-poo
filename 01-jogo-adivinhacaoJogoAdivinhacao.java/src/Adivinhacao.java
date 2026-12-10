import java.sql.SQLOutput;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Adivinhacao {
    public static void main(String[] args) {

        /*Requisitos:

O programa deve sortear um número inteiro secreto entre 1 e 100.
Peça palpites ao usuário em loop até ele acertar.
A cada erro, informe se o número secreto é maior ou menor que o palpite digitado.
Ao acertar, exiba a mensagem de parabéns junto com o total de tentativas realizadas.*/

       Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(100);
        int palpite = 0;
        int tentativas = 0;

        System.out.println("====JOGO DA ADIVINHAÇÃO====");
        System.out.println("Tente adivinhar o número secreto entre 1 e 100");

        while (palpite != numeroSecreto) {
            System.out.println("\nDigite seu palpite: ");

            try {
                palpite = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida digite um número entre 1 e 100");
                scanner.nextLine();
                continue;
            }
            if (palpite < 1 || palpite > 100) {
                System.out.println("Atenção: digite um número entre 1 e 100.");
                continue;
            }
            tentativas++;

            if (palpite < numeroSecreto) {
                System.out.println("O numero secreto é MAIOR que: " + palpite + ".");
            } else if (palpite > numeroSecreto) {
                System.out.println("O numero secreto é MENOR que: " + palpite + ".");
            } else {
                System.out.println("\nPARABÉNS! você acertou o numéro " + numeroSecreto + ".");
                System.out.println("Total de tentativas: " + tentativas);
            }
        }
        scanner.close();
    }
}
