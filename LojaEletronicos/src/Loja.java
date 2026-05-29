import java.util.Scanner;

public class Loja {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Produto[] produtosDisponiveis = {
            new Televisao(),
            new Radio(),
            new Videogame(),
            new Tablet(),
            new Celular()
        };

        Produto[] carrinho = new Produto[100];
        int[] quantidades = new int[100];
        int totalItensCarrinho = 0;

        System.out.println("=================================");
        System.out.println("Bem-vindo à Loja de Eletrônicos Do SAMUKA!");
        System.out.println("=================================");

        int opcao;

        do {
            System.out.println("\nNossos Produtos. Para te Fazer Feliz!!:");
            System.out.println("Escolha o qual te faz você ficar Feliz!!");

            for (int i = 0; i < produtosDisponiveis.length; i++) {
                System.out.print((i + 1) + " - ");
                produtosDisponiveis[i].exibirProduto();
            }

            System.out.println("0 - Finalizar compra");
            System.out.print("\nEscolha o número do produto: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida! Digite apenas números.");
                scanner.next();
                System.out.print("Escolha o número do produto: ");
            }

            opcao = scanner.nextInt();

            if (opcao == 0) {
                break;
            }

            if (opcao < 1 || opcao > produtosDisponiveis.length) {
                System.out.println("Produto inválido! Escolha uma opção existente.");
                continue;
            }

            System.out.print("Digite a quantidade desejada: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida! Digite apenas números.");
                scanner.next();
                System.out.print("Digite a quantidade desejada: ");
            }

            int quantidade = scanner.nextInt();

            if (quantidade <= 0) {
                System.out.println("Quantidade inválida! Digite uma quantidade maior que zero.");
                continue;
            }

            Produto produtoEscolhido = produtosDisponiveis[opcao - 1];
            boolean produtoJaExisteNoCarrinho = false;

            for (int i = 0; i < totalItensCarrinho; i++) {
                if (carrinho[i].getNome().equals(produtoEscolhido.getNome())) {
                    quantidades[i] += quantidade;
                    produtoJaExisteNoCarrinho = true;
                    break;
                }
            }

            if (!produtoJaExisteNoCarrinho) {
                carrinho[totalItensCarrinho] = produtoEscolhido;
                quantidades[totalItensCarrinho] = quantidade;
                totalItensCarrinho++;
            }

            System.out.println("Produto adicionado ao carrinho com sucesso!");

        } while (true);

        System.out.println("\n=================================");
        System.out.println("Resumo da compra");
        System.out.println("=================================");

        if (totalItensCarrinho == 0) {
            System.out.println("Nenhum produto foi comprado.");
        } else {
            double valorFinal = 0;

            for (int i = 0; i < totalItensCarrinho; i++) {
                double subtotal = carrinho[i].getPreco() * quantidades[i];
                valorFinal += subtotal;

                System.out.printf(
                    "%s | Quantidade: %d | Preço unitário: R$ %.2f | Subtotal: R$ %.2f%n",
                    carrinho[i].getNome(),
                    quantidades[i],
                    carrinho[i].getPreco(),
                    subtotal
                );
            }

            System.out.println("---------------------------------");
            System.out.printf("Preço final da compra: R$ %.2f%n", valorFinal);
        }

        System.out.println("\nObrigado por comprar conosco!");
        scanner.close();
    }
}
