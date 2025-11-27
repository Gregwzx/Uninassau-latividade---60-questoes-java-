public class Estoque {
    private String nomeProduto;
    private int quantidade;
    private int estoqueMinimo;
    public Estoque(String nomeProduto, int quantidade, int estoqueMinimo) {
        this.nomeProduto = nomeProduto;
        this.quantidade = quantidade;
        this.estoqueMinimo = estoqueMinimo;
    }
    public void adicionar(int qtd) {
        if (qtd > 0) quantidade += qtd;
    }
    public void remover(int qtd) {
        if (qtd > 0 && quantidade >= qtd) quantidade -= qtd;
    }
    public boolean estaAbaixoDoMinimo() {
        return quantidade < estoqueMinimo;
    }
    public void verificarEstoque() {
        if (estaAbaixoDoMinimo()) System.out.println("Alerta: abaixo do mínimo");
        else System.out.println("Estoque ok");
    }
}
