public final class RadioLoja extends ProdutoLoja {
    public RadioLoja() {
        super("Rádio", 200.0);
    }

    @Override
    public void exibirInfo() {
        System.out.println("📻 " + nome + " - Preço: R$" + preco);
    }
}
