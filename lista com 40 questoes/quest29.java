public class LivroCompleto {
    private String titulo;
    private String autor;
    private int numPaginas;
    public LivroCompleto(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }
    public String getTitulo() {
        return titulo;
    }
    public void exibir() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
    }
    public static void main(String[] args) {
        LivroCompleto l = new LivroCompleto("Dom Casmurro", "Machado de Assis");
        l.exibir();
    }
}
