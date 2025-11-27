public class Produto {
    public String nome;
    public double preco;
    public int quantidade;
    public void exibirDados() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade: " + quantidade);
    }
    public static void main(String[] args) {
        Produto p = new Produto();
        p.nome = "Notebook";
        p.preco = 2500.00;
        p.quantidade = 10;
        p.exibirDados();
    }
}
