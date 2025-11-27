public class ItemCompra {
    private String produto;
    private int quantidade;
    private double precoUnitario;
    public ItemCompra(String produto, int quantidade, double precoUnitario) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }
    public String getProduto() {
        return produto;
    }
    public int getQuantidade() {
        return quantidade;
    }
    public double getPrecoUnitario() {
        return precoUnitario;
    }
    public double calcularSubtotal() {
        return quantidade * precoUnitario;
    }
    public void exibirResumo() {
        System.out.println("Produto: " + produto);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Preço unitário: " + precoUnitario);
        System.out.println("Subtotal: " + calcularSubtotal());
    }
}
