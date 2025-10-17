public class ProdutoLoja {
    protected String nome;
    protected double preco;

    public ProdutoLoja(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public void exibirInfo() {
        System.out.println("Produto: " + nome + " - Preço: R$" + preco);
    }
}
