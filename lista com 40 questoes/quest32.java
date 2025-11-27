public class Termometro {
    private double temperaturaC;
    public double getCelsius() {
        return temperaturaC;
    }
    public double getFahrenheit() {
        return (temperaturaC * 1.8) + 32.0;
    }
    public void setCelsius(double temp) {
        this.temperaturaC = temp;
    }
    public void setFahrenheit(double temp) {
        this.temperaturaC = (temp - 32.0) / 1.8;
    }
}
