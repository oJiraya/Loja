public final class CelularLoja extends ProdutoLoja {
    public CelularLoja() {
        super("Celular", 1800.0);
    }

    @Override
    public void exibirInfo() {
        System.out.println("📱 " + nome + " - Preço: R$" + preco);
    }
}
