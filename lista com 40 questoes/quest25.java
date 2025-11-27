public class Lampada {
    private boolean ligada = false;
    private int potencia;
    public Lampada(int potencia) {
        this.potencia = potencia;
    }
    public void ligar() {
        ligada = true;
    }
    public void desligar() {
        ligada = false;
    }
    public String getEstado() {
        return ligada ? "Ligada" : "Desligada";
    }
    public void mostrarInfo() {
        System.out.println("Potência: " + potencia + "W");
        System.out.println("Estado: " + getEstado());
    }
    public static void main(String[] args) {
        Lampada l = new Lampada(60);
        l.mostrarInfo();
        l.ligar();
        l.mostrarInfo();
    }
}
