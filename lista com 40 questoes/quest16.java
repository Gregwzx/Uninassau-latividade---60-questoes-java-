public class ProdutoSobrecarga {
    private String nome;
    private double preco;
    private int quantidade;
    public ProdutoSobrecarga() {
        this("Sem nome", 0.0, 0);
    }
    public ProdutoSobrecarga(String nome, double preco) {
        this(nome, preco, 0);
    }
    public ProdutoSobrecarga(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }
    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    public int getQuantidade() {
        return quantidade;
    }
}
