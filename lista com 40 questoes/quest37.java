public class Vendedor {
    private String nome;
    private double salarioBase;
    private double totalVendas;
    public Vendedor(String nome, double salarioBase) {
        this.nome = nome;
        this.salarioBase = salarioBase;
        this.totalVendas = 0.0;
    }
    public void setTotalVendas(double totalVendas) {
        this.totalVendas = totalVendas;
    }
    public double calcularComissao() {
        return totalVendas * 0.10;
    }
    public double calcularSalarioTotal() {
        return salarioBase + calcularComissao();
    }
    public void exibirResumo() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário Base: " + salarioBase);
        System.out.println("Total Vendas: " + totalVendas);
        System.out.println("Salário Total: " + calcularSalarioTotal());
    }
}
