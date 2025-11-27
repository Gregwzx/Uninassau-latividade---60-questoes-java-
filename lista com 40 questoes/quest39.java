public class Cofre {
    private String dono;
    private double saldo;
    private double meta;
    public Cofre(String dono, double meta) {
        this.dono = dono;
        this.meta = meta;
        this.saldo = 0.0;
    }
    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }
    public boolean atingiuMeta() {
        return saldo >= meta;
    }
    public double faltaParaMeta() {
        return meta - saldo;
    }
    public void exibirProgresso() {
        double percentual = (meta == 0) ? 100 : (saldo / meta) * 100;
        System.out.println("Saldo: " + saldo);
        System.out.println("Meta: " + meta);
        System.out.println("Percentual: " + percentual + "%");
    }
}
