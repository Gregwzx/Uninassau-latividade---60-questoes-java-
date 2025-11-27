public class Turma {
    private String disciplina;
    private String professor;
    private int numeroAlunos;
    private String sala;
    public Turma(String disciplina, String professor, int numeroAlunos, String sala) {
        setDisciplina(disciplina);
        setProfessor(professor);
        setNumeroAlunos(numeroAlunos);
        this.sala = sala;
    }
    public String getDisciplina() {
        return disciplina;
    }
    public void setDisciplina(String disciplina) {
        if (disciplina != null && !disciplina.trim().isEmpty()) this.disciplina = disciplina;
    }
    public String getProfessor() {
        return professor;
    }
    public void setProfessor(String professor) {
        if (professor != null && !professor.trim().isEmpty()) this.professor = professor;
    }
    public int getNumeroAlunos() {
        return numeroAlunos;
    }
    public void setNumeroAlunos(int numeroAlunos) {
        if (numeroAlunos >= 0) this.numeroAlunos = numeroAlunos;
    }
    public String getSala() {
        return sala;
    }
    public void setSala(String sala) {
        this.sala = sala;
    }
    public void adicionarAluno() {
        numeroAlunos++;
    }
    public void removerAluno() {
        if (numeroAlunos > 0) numeroAlunos--;
    }
    public boolean estaCheia() {
        return numeroAlunos >= 40;
    }
    public void exibirInfo() {
        System.out.println("Disciplina: " + disciplina);
        System.out.println("Professor: " + professor);
        System.out.println("Número de Alunos: " + numeroAlunos);
        System.out.println("Sala: " + sala);
    }
    public static void main(String[] args) {
        Turma t = new Turma("POO", "Prof. Silva", 0, "Lab 01");
        t.adicionarAluno();
        t.adicionarAluno();
        t.exibirInfo();
        System.out.println("Turma cheia? " + t.estaCheia());
    }
}
