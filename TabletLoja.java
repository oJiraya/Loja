public final class TabletLoja extends ProdutoLoja {
    public TabletLoja() {
        super("Tablet", 1500.0);
    }

    @Override
    public void exibirInfo() {
        System.out.println("💻 " + nome + " - Preço: R$" + preco);
    }
}
