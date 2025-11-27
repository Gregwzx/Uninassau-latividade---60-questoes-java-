public class Circulo {
    public double raio;
    public double calcularArea() {
        return Math.PI * raio * raio;
    }
    public double calcularCircunferencia() {
        return 2 * Math.PI * raio;
    }
    public static void main(String[] args) {
        Circulo c = new Circulo();
        c.raio = 5.0;
        System.out.println("Área: " + c.calcularArea());
        System.out.println("Circunferência: " + c.calcularCircunferencia());
    }
}
