import java.util.Scanner;

public class BoletimTemperaturas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. ENTRADA: Array para 7 temperaturas e nomes dos dias para guiar o usuário
        double[] temperaturas = new double[7];
        String[] diasSemana = {
                "Domingo", "Segunda-feira", "Terça-feira",
                "Quarta-feira", "Quinta-feira", "Sexta-feira", "Sábado"
        };

        System.out.println("==== Boletim de Temperaturas da Semana ====");

        for (int i = 0; i < temperaturas.length; i++) {
            boolean entradaValida = false;

            while (!entradaValida) {
                System.out.print("Digite a temperatura de " + diasSemana[i] + " (°C): ");
                // Aceita tanto ponto (25.5) quanto vírgula (25,5)
                String entrada = scanner.nextLine().replace(",", ".");

                try {
                    temperaturas[i] = Double.parseDouble(entrada);
                    entradaValida = true;
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida! Digite um valor numérico (ex: 24.5).");
                }
            }
        }

        // 2. PROCESSAMENTO: Soma, maior e menor temperatura
        double soma = 0;
        double maior = temperaturas[0];
        double menor = temperaturas[0];

        for (int i = 0; i < temperaturas.length; i++) {
            soma += temperaturas[i];

            if (temperaturas[i] > maior) {
                maior = temperaturas[i];
            }

            if (temperaturas[i] < menor) {
                menor = temperaturas[i];
            }
        }

        double media = soma / temperaturas.length;

        // Segundo laço: só conseguimos comparar com a média depois que ela foi calculada
        int diasAcimaDaMedia = 0;
        for (int i = 0; i < temperaturas.length; i++) {
            if (temperaturas[i] > media) {
                diasAcimaDaMedia++;
            }
        }

        // 3. SAÍDA: Exibição dos resultados
        System.out.println("\n==== Resumo da Semana ====");
        System.out.printf("• Média da semana: %.1f °C%n", media);
        System.out.printf("• Maior temperatura: %.1f °C%n", maior);
        System.out.printf("• Menor temperatura: %.1f °C%n", menor);
        System.out.println("• Dias acima da média: " + diasAcimaDaMedia + " dia(s)");

        scanner.close();
    }
}