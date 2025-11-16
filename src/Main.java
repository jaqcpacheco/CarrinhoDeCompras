import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();

        System.out.print("Quantos produtos deseja adicionar? ");
        int quantidade = sc.nextInt();
        sc.nextLine(); // limpar o buffer

        for (int i = 1; i <= quantidade; i++) {
            System.out.println("\nProduto " + i + ":");

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Valor: ");
            double valor = sc.nextDouble();
            sc.nextLine(); // limpar o buffer

            System.out.print("Descrição: ");
            String descricao = sc.nextLine();

            Produto p = new Produto(nome, valor, descricao);
            carrinho.adicionarAoCarrinho(p);
        }

        carrinho.mostrarProdutos();
        System.out.println("\nValor total do carrinho: R$ " + carrinho.getTotal());

        sc.close();
    }
}
