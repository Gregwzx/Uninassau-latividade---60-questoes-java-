public class ProdutoValorTotal {
    public String nome;
    public double preco;
    public int quantidade;
    public double calcularValorTotal() {
        return preco * quantidade;
    }
    public static void main(String[] args) {
        ProdutoValorTotal p = new ProdutoValorTotal();
        p.nome = "Mouse";
        p.preco = 50.0;
        p.quantidade = 20;
        double total = p.calcularValorTotal();
        System.out.println("Valor total: R$ " + total);
    }
}
