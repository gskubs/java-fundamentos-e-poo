import java.util.ArrayList;
import java.util.Scanner;

public class ControleEstoque {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Produto> produtos = new ArrayList<>();
        int opcao = 0;

        while (opcao != 6) {
            System.out.println("\n==== Controle de Estoque ====");
            System.out.println("1. Cadastrar Produto");
            System.out.println("2. Listar Produtos");
            System.out.println("3. Registrar Entrada (Adicionar Estoque)");
            System.out.println("4. Registrar Saída (Baixa no Estoque)");
            System.out.println("5. Calcular Valor Total do Estoque");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida! Digite um número de 1 a 6.");
                continue;
            }

            switch (opcao) {
                case 1:
                    try {
                        System.out.print("Código do produto: ");
                        int codigo = Integer.parseInt(scanner.nextLine());

                        if (buscarPorCodigo(produtos, codigo) != null) {
                            System.out.println("Erro: já existe um produto cadastrado com esse código.");
                            break;
                        }

                        System.out.print("Nome do produto: ");
                        String nome = scanner.nextLine();

                        System.out.print("Preço unitário: R$ ");
                        double preco = Double.parseDouble(scanner.nextLine().replace(",", "."));

                        System.out.print("Quantidade inicial: ");
                        int qtdInicial = Integer.parseInt(scanner.nextLine());

                        if (preco < 0 || qtdInicial < 0) {
                            System.out.println("Preço e quantidade não podem ser negativos.");
                            break;
                        }

                        produtos.add(new Produto(codigo, nome, preco, qtdInicial));
                        System.out.println("Produto cadastrado com sucesso!");
                    } catch (NumberFormatException e) {
                        System.out.println("Erro nos dados numéricos. Cadastro cancelado.");
                    }
                    break;

                case 2:
                    if (produtos.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado.");
                    } else {
                        System.out.println("\n==== Produtos Cadastrados ====");
                        for (Produto p : produtos) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 3:
                    movimentarEstoque(scanner, produtos, true);
                    break;

                case 4:
                    movimentarEstoque(scanner, produtos, false);
                    break;

                case 5:
                    double valorTotalGeral = 0;
                    for (Produto p : produtos) {
                        valorTotalGeral += p.getValorTotalEmEstoque();
                    }
                    System.out.printf("Valor total de todos os itens em estoque: R$ %.2f%n", valorTotalGeral);
                    break;

                case 6:
                    System.out.println("Encerrando sistema de estoque...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }

        scanner.close();
    }

    public static Produto buscarPorCodigo(ArrayList<Produto> produtos, int codigo) {
        for (Produto p : produtos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        return null;
    }

    public static void movimentarEstoque(Scanner scanner, ArrayList<Produto> produtos, boolean ehEntrada) {
        try {
            System.out.print("Digite o código do produto: ");
            int codigo = Integer.parseInt(scanner.nextLine());
            Produto produto = buscarPorCodigo(produtos, codigo);

            if (produto == null) {
                System.out.println("Produto não encontrado.");
                return;
            }

            System.out.print("Digite a quantidade: ");
            int qtd = Integer.parseInt(scanner.nextLine());

            if (ehEntrada) {
                produto.adicionarEstoque(qtd);
            } else {
                produto.darBaixaEstoque(qtd);
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: digite apenas números inteiros.");
        }
    }
}