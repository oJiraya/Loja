import java.util.InputMismatchException;
import java.util.Scanner;

public class SistemaLoja {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("🛍️ Bem-vindo à Loja EBAC!");
        System.out.println("Temos 5 produtos disponíveis para compra:\n");

        ProdutoLoja[] produtosDisponiveis = {
                new TelevisaoLoja(),
                new RadioLoja(),
                new VideogameLoja(),
                new TabletLoja(),
                new CelularLoja()
        };

        ProdutoLoja[] carrinho = new ProdutoLoja[100];
        int[] quantidades = new int[100];
        int totalItens = 0;
        boolean continuar = true;

        while (continuar) {
            System.out.println("\nEscolha uma opção:");
            for (int i = 0; i < produtosDisponiveis.length; i++) {
                System.out.print((i + 1) + " - ");
                produtosDisponiveis[i].exibirInfo();
            }
            System.out.println("6 - Finalizar compra");

            try {
                System.out.print("Digite o número do produto desejado: ");
                int opcao = sc.nextInt();

                if (opcao == 6) {
                    continuar = false;
                    break;
                }

                if (opcao < 1 || opcao > 5) {
                    System.out.println("❌ Opção inválida! Escolha um número entre 1 e 6.");
                    continue;
                }

                System.out.print("Quantas unidades deseja comprar? ");
                int quantidade = sc.nextInt();

                if (quantidade <= 0) {
                    System.out.println("⚠️ Quantidade inválida!");
                    continue;
                }

                carrinho[totalItens] = produtosDisponiveis[opcao - 1];
                quantidades[totalItens] = quantidade;
                totalItens++;
                System.out.println("✅ Produto adicionado ao carrinho!");

            } catch (InputMismatchException e) {
                System.out.println("❌ Entrada inválida! Digite apenas números.");
                sc.nextLine();
            }
        }

        double total = 0;
        System.out.println("\n🧾 RESUMO DA COMPRA:");
        for (int i = 0; i < totalItens; i++) {
            ProdutoLoja p = carrinho[i];
            double subtotal = p.getPreco() * quantidades[i];
            System.out.println("- " + p.getNome() + " | Quantidade: " + quantidades[i] + " | Subtotal: R$" + subtotal);
            total += subtotal;
        }

        System.out.println("\n💰 Total a pagar: R$" + total);
        System.out.println("Obrigado por comprar conosco! Volte sempre 🛒");

        sc.close();
    }
}
