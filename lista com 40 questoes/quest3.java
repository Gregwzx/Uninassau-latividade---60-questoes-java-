public class Cachorro {
    public String nome;
    public String raca;
    public void latir() {
        System.out.println("Au au! Meu nome é " + nome);
    }
    public static void main(String[] args) {
        Cachorro dog = new Cachorro();
        dog.nome = "Rex";
        dog.raca = "Labrador";
        dog.latir();
    }
}
