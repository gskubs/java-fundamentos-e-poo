public class Produto {
    private int codigo;
    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    public Produto(int codigo, String nome, double preco, int quantidadeEmEstoque) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    public void adicionarEstoque(int qtd) {
        if (qtd > 0) {
            this.quantidadeEmEstoque += qtd;
            System.out.println("Entrada registrada! Estoque atual de " + nome + ": " + quantidadeEmEstoque);
        } else {
            System.out.println("Quantidade inválida: informe um valor maior que zero.");
        }
    }

    public void darBaixaEstoque(int qtd) {
        if (qtd <= 0) {
            System.out.println("Quantidade inválida: informe um valor maior que zero.");
        } else if (qtd > this.quantidadeEmEstoque) {
            System.out.println("Erro: estoque insuficiente! Disponível: " + this.quantidadeEmEstoque);
        } else {
            this.quantidadeEmEstoque -= qtd;
            System.out.println("Saída registrada! Estoque atual de " + nome + ": " + quantidadeEmEstoque);
        }
    }

    public double getValorTotalEmEstoque() {
        return this.preco * this.quantidadeEmEstoque;
    }

    @Override
    public String toString() {
        return String.format("Cód: %d | %s | Preço: R$ %.2f | Qtd: %d | Subtotal: R$ %.2f",
                codigo, nome, preco, quantidadeEmEstoque, getValorTotalEmEstoque());
    }
}