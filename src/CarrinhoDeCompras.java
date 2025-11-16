import java.util.ArrayList;

public class CarrinhoDeCompras {
    private ArrayList<Produto> produtos;
    private double valorTotal;

    public CarrinhoDeCompras() {
        produtos = new ArrayList<>();
        valorTotal = 0.0;
    }

    public void adicionarAoCarrinho(Produto produto) {
        produtos.add(produto);
    }

    public double getTotal() {
        valorTotal = 0.0;
        for (Produto p : produtos) {
            valorTotal += p.getValor();
        }
        return valorTotal;
    }

    public void mostrarProdutos() {
        System.out.println("\nProdutos no carrinho:");
        for (Produto p : produtos) {
            System.out.println(p);
        }
    }
}
