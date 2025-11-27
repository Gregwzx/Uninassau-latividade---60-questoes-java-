[public class Temperatura {
    private double celsius;
    public double getCelsius() {
        return celsius;
    }
    public void setCelsius(double celsius) {
        this.celsius = celsius;
    }
    public double paraFahrenheit() {
        return (celsius * 9.0 / 5.0) + 32.0;
    }
    public double paraKelvin() {
        return celsius + 273.15;
    }
    public void exibirConversoes() {
        System.out.println("Celsius: " + celsius);
        System.out.println("Fahrenheit: " + paraFahrenheit());
        System.out.println("Kelvin: " + paraKelvin());
    }
    public static void main(String[] args) {
        Temperatura t = new Temperatura();
        t.setCelsius(25.0);
        t.exibirConversoes();
    }
}

