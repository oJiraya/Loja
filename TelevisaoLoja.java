public final class TelevisaoLoja extends ProdutoLoja {
    public TelevisaoLoja() {
        super("Televisão", 2500.0);
    }

    @Override
    public void exibirInfo() {
        System.out.println("📺 " + nome + " - Preço: R$" + preco);
    }
}
