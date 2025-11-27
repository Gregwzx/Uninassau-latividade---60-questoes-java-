public class Jogo {
    private String nomeJogador;
    private int pontos;
    private int nivel;
    public Jogo(String nomeJogador) {
        this.nomeJogador = nomeJogador;
        this.pontos = 0;
        this.nivel = 1;
    }
    public void ganharPontos(int valor) {
        if (valor > 0) pontos += valor;
    }
    public void subirNivel() {
        nivel++;
    }
    public void exibirStatus() {
        System.out.println("Jogador: " + nomeJogador);
        System.out.println("Pontos: " + pontos);
        System.out.println("Nível: " + nivel);
    }
}
