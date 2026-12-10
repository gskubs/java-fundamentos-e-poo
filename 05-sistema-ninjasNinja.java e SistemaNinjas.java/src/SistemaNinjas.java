import java.util.ArrayList;
import java.util.Scanner;

public class SistemaNinjas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Ninja> ninjas = new ArrayList<>();
        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n==== Sistema de Ninjas ====");
            System.out.println("1. Cadastrar Ninja");
            System.out.println("2. Listar Todos");
            System.out.println("3. Buscar Ninja por Nome");
            System.out.println("4. Remover Ninja");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Erro: digite um número válido.");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.print("Nome do ninja: ");
                    String nome = scanner.nextLine();

                    System.out.print("Aldeia: ");
                    String aldeia = scanner.nextLine();

                    int nivel = 0;
                    while (nivel <= 0) {
                        System.out.print("Nível (número inteiro positivo): ");
                        try {
                            nivel = Integer.parseInt(scanner.nextLine());
                            if (nivel <= 0) {
                                System.out.println("O nível deve ser maior que zero.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Digite apenas números inteiros para o nível.");
                        }
                    }

                    Ninja novoNinja = new Ninja(nome, aldeia, nivel);
                    ninjas.add(novoNinja);
                    System.out.println("Ninja cadastrado com sucesso!");
                    break;

                case 2:
                    if (ninjas.isEmpty()) {
                        System.out.println("Nenhum ninja cadastrado.");
                    } else {
                        System.out.println("\n==== Lista de Ninjas ====");
                        for (Ninja n : ninjas) {
                            // Chama automaticamente o método toString() da classe Ninja
                            System.out.println(n);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Digite o nome do ninja para buscar: ");
                    String nomeBusca = scanner.nextLine();
                    boolean encontrado = false;

                    for (Ninja n : ninjas) {
                        if (n.getNome().equalsIgnoreCase(nomeBusca)) {
                            System.out.println("Encontrado -> " + n);
                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Ninja não encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Digite o nome do ninja para remover: ");
                    String nomeRemover = scanner.nextLine();
                    boolean removido = false;

                    for (int i = 0; i < ninjas.size(); i++) {
                        if (ninjas.get(i).getNome().equalsIgnoreCase(nomeRemover)) {
                            ninjas.remove(i);
                            removido = true;
                            System.out.println("Ninja removido com sucesso!");
                            break;
                        }
                    }

                    if (!removido) {
                        System.out.println("Ninja não encontrado para remoção.");
                    }
                    break;

                case 5:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }

        scanner.close();
    }
}