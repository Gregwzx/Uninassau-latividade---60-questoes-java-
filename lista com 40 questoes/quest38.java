public class Tamagotchi {
    private String nome;
    private int fome;
    private int felicidade;
    public Tamagotchi(String nome) {
        this.nome = nome;
        this.fome = 50;
        this.felicidade = 50;
    }
    public void alimentar() {
        fome -= 20;
        if (fome < 0) fome = 0;
    }
    public void brincar() {
        felicidade += 20;
        if (felicidade > 100) felicidade = 100;
    }
    public String getEstado() {
        if (felicidade >= 70) return "Feliz";
        else if (felicidade >= 40) return "Normal";
        else return "Triste";
    }
    public void exibirStatus() {
        System.out.println("Nome: " + nome);
        System.out.println("Fome: " + fome);
        System.out.println("Felicidade: " + felicidade);
        System.out.println("Estado: " + getEstado());
    }
}
