public class Ponto2D {
    private double x;
    private double y;
    public Ponto2D(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public double getX() {
        return x;
    }
    public void setX(double x) {
        this.x = x;
    }
    public double getY() {
        return y;
    }
    public void setY(double y) {
        this.y = y;
    }
    public double calcularDistanciaOrigem() {
        return Math.sqrt(x * x + y * y);
    }
    public static void main(String[] args) {
        Ponto2D p = new Ponto2D(3, 4);
        System.out.println("Distância: " + p.calcularDistanciaOrigem());
    }
}
