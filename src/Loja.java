import java.util.Scanner;

public class Loja {
    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);
        Produto[] produtos = new Produto[] { new Televisao(), new Videogame(), new Tablet(), new Radio(), new Celular()};
        int itensCarrinho = 0;
        Produto[] carrinho = new Produto[100];
        int[] quantidades = new int[100];
        boolean comprando = true;

        System.out.println("*** Olá, seja bem-vindo(a) ***");
        while (comprando) {
            System.out.println("Veja o nosso catálogo");
            int i = 1;
            for (Produto p : produtos) {
                System.out.printf("\n%d %s", i, p);
                i++;
            }
            System.out.println("0- Finalizar compra");

            System.out.println("Escolha um produto para comprar ou 0 para finalizar: ");
            int opcao = leia.nextInt();

            if (opcao == 0) {
                comprando = false;
                break;
            }

            if (opcao < 1 || opcao > produtos.length) {
                System.out.println("Opçãp inválida. Tente novamente");
                continue;
            }

            System.out.println("Digite a quantidade desejada: ");
            int quantidade = leia.nextInt();

            if (quantidade <= 0) {
                System.out.println("A quantidade deve ser maior que zero");
                continue;
            }

            if (itensCarrinho >= carrinho.length){
                System.out.println("Carrinho cheio, não é possível adicionar mais itens");
                continue;
            }

            Produto escolhido = produtos[opcao - 1];
            carrinho[itensCarrinho] = escolhido;
            quantidades[itensCarrinho] = quantidade;
            itensCarrinho++;

            System.out.println("Adicionando ao carrinho: " + escolhido.getNome() +  " (x" + quantidade + ")");
        }

        System.out.println("*** Resumo da compra ***");

        if(itensCarrinho == 0){
            System.out.println("Você não comprou nada.");
        } else {
            double total = 0.0;

            for (int j = 0; j < itensCarrinho; j++){
                Produto p = carrinho[j];
                int qtd = quantidades[j];
                double subtotal = p.getPreco() * qtd;
                total =+ subtotal;

                System.out.printf("%d) %s - Quantidade: %d - Unitário: R$ %.2f - Subtotal: R$ %.2f%n",
                        (j + 1),
                        p.getNome(),
                        qtd,
                        p.getPreco(),
                        subtotal
                );
            }

            System.out.println("\nTotal: R$ " + total);
        }

        System.out.println("Obrigada por comprar em nossa loja!");
        leia.close();

    }
}
