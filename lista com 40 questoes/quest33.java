public class Estudante {
    private String nome;
    private double nota1;
    private double nota2;
    public Estudante(String nome, double nota1, double nota2) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }
    public String getNome() {
        return nome;
    }
    public double getNota1() {
        return nota1;
    }
    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }
    public double getNota2() {
        return nota2;
    }
    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }
    public double calcularMedia() {
        return (nota1 + nota2) / 2.0;
    }
    public boolean foiAprovado() {
        return calcularMedia() >= 6.0;
    }
    public static void main(String[] args) {
        Estudante e = new Estudante("Ana", 7.5, 8.0);
        System.out.println("Média: " + e.calcularMedia());
        System.out.println("Aprovado: " + e.foiAprovado());
    }
}
