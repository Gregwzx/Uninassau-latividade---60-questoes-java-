public class Funcionario {
    private String nome;
    private double salarioBase;
    private boolean temValeTransporte;
    private boolean temValeAlimentacao;
    public Funcionario(String nome, double salarioBase, boolean temValeTransporte, boolean temValeAlimentacao) {
        this.nome = nome;
        this.salarioBase = salarioBase;
        this.temValeTransporte = temValeTransporte;
        this.temValeAlimentacao = temValeAlimentacao;
    }
    public double calcularSalarioLiquido() {
        double salario = salarioBase;
        if (temValeTransporte) salario -= salarioBase * 0.06;
        if (temValeAlimentacao) salario += 300.0;
        return salario;
    }
    public static void main(String[] args) {
        Funcionario f = new Funcionario("João", 3000.0, true, true);
        System.out.println(f.calcularSalarioLiquido());
    }
}
