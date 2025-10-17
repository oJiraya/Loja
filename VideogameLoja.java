public final class VideogameLoja extends ProdutoLoja {
    public VideogameLoja() {
        super("Videogame", 3500.0);
    }

    @Override
    public void exibirInfo() {
        System.out.println("🎮 " + nome + " - Preço: R$" + preco);
    }
}
