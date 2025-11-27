public class ProdutoEncapsulado {
    private String nome;
    private double preco;
    private int quantidade;
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) this.nome = nome;
    }
    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        if (preco >= 0) this.preco = preco;
    }
    public int getQuantidade() {
        return quantidade;
    }
    public void setQuantidade(int quantidade) {
        if (quantidade >= 0) this.quantidade = quantidade;
    }
}
