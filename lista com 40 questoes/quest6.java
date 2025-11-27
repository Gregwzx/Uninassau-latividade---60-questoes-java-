public class Livro {
    public String titulo;
    public String autor;
    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }
    public static void main(String[] args) {
        Livro livro = new Livro("1984", "George Orwell");
        System.out.println(livro.titulo + " - " + livro.autor);
    }
}
