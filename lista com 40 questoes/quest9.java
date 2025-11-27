public class Retangulo {
    public double base;
    public double altura;
    public Retangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }
    public double calcularArea() {
        return base * altura;
    }
    public double calcularPerimetro() {
        return 2 * (base + altura);
    }
    public static void main(String[] args) {
        Retangulo r = new Retangulo(4.0, 3.0);
        System.out.println("Área: " + r.calcularArea());
        System.out.println("Perímetro: " + r.calcularPerimetro());
    }
}
