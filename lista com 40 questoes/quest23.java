public class NotaEscolar {
    private String disciplina;
    private double nota;
    public NotaEscolar(String disciplina, double nota) {
        this.disciplina = disciplina;
        setNota(nota);
    }
    public String getDisciplina() {
        return disciplina;
    }
    public double getNota() {
        return nota;
    }
    public void setNota(double nota) {
        if (nota >= 0 && nota <= 10) this.nota = nota;
    }
    public String getConceito() {
        if (nota >= 9) return "Excelente";
        else if (nota >= 7) return "Bom";
        else if (nota >= 5) return "Regular";
        else return "Insuficiente";
    }
}
