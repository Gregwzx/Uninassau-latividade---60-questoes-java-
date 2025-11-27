public class ContaBancaria {
    private String numeroConta;
    private String titular;
    private double saldo;
    public ContaBancaria(String numeroConta, String titular) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = 0.0;
    }
    public String getNumeroConta() {
        return numeroConta;
    }
    public String getTitular() {
        return titular;
    }
    public double getSaldo() {
        return saldo;
    }
    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }
    public void sacar(double valor) {
        if (valor > 0 && saldo >= valor) saldo -= valor;
    }
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("12345", "Maria");
        conta.depositar(1000);
        conta.sacar(500);
        System.out.println("Saldo: " + conta.getSaldo());
    }
}
