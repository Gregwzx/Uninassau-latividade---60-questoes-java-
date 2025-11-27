public class Carro {
    public String marca;
    public String modelo;
    public int ano;
    public void acelerar() {
        System.out.println("O carro está acelerando!");
    }
    public void frear() {
        System.out.println("O carro está freando!");
    }
    public void exibirInfo() {
        System.out.println(marca + " " + modelo + " " + ano);
    }
    public static void main(String[] args) {
        Carro c = new Carro();
        c.marca = "Fiat";
        c.modelo = "Uno";
        c.ano = 2020;
        c.exibirInfo();
        c.acelerar();
        c.frear();
    }
}
