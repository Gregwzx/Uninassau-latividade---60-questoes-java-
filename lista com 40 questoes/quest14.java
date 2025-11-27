public class Aluno {
    private String matricula;
    private String nome;
    private double nota1;
    private double nota2;
    public Aluno(String matricula, String nome, double nota1, double nota2) {
        this.matricula = matricula;
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }
    public String getMatricula() {
        return matricula;
    }
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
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
    public String verificarSituacao() {
        double m = calcularMedia();
        if (m >= 7.0) return "Aprovado";
        else if (m >= 5.0) return "Recuperação";
        else return "Reprovado";
    }
}
