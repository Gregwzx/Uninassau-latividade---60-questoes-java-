public class ContadorSimples {
    private int valor = 0;
    public void incrementar() {
        valor++;
    }
    public void decrementar() {
        valor--;
    }
    public void zerar() {
        valor = 0;
    }
    public int getValor() {
        return valor;
    }
    public static void main(String[] args) {
        ContadorSimples c1 = new ContadorSimples();
        ContadorSimples c2 = new ContadorSimples();
        c1.incrementar();
        c1.incrementar();
        c2.incrementar();
        System.out.println("C1: " + c1.getValor());
        System.out.println("C2: " + c2.getValor());
    }
}
