public class Animal {
    private String nome;
    private int idade;
    private String tipo;
    public Animal(String nome, String tipo) {
        this.nome = nome;
        this.tipo = tipo;
        this.idade = 0;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        if (idade >= 0) this.idade = idade;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public void fazerAniversario() {
        idade += 1;
    }
    public void exibirInfo() {
        System.out.println("Nome: " + nome);
        System.out.println("Tipo: " + tipo);
        System.out.println("Idade: " + idade);
    }
    public static void main(String[] args) {
        Animal animal = new Animal("Rex", "Cachorro");
        animal.setIdade(3);
        animal.exibirInfo();
        animal.fazerAniversario();
        animal.exibirInfo();
    }
}
