public class FuncionarioBasico {
    public String nome;
    public String cargo;
    public double salario;
    public void darAumento(double percentual) {
        salario = salario + salario * percentual / 100.0;
    }
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salário: " + salario);
    }
    public static void main(String[] args) {
        FuncionarioBasico f = new FuncionarioBasico();
        f.nome = "Pedro";
        f.cargo = "Analista";
        f.salario = 3000.0;
        f.darAumento(10);
        f.exibirDados();
    }
}
