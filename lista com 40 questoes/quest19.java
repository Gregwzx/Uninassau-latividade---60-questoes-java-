public class Data {
    private int dia;
    private int mes;
    private int ano;
    public Data(int dia, int mes, int ano) {
        setDia(dia);
        setMes(mes);
        setAno(ano);
    }
    public int getDia() {
        return dia;
    }
    public void setDia(int dia) {
        if (dia >= 1 && dia <= 31) this.dia = dia;
    }
    public int getMes() {
        return mes;
    }
    public void setMes(int mes) {
        if (mes >= 1 && mes <= 12) this.mes = mes;
    }
    public int getAno() {
        return ano;
    }
    public void setAno(int ano) {
        if (ano >= 1900 && ano <= 2100) this.ano = ano;
    }
    public String formatarData() {
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }
    public static void main(String[] args) {
        Data d = new Data(15, 8, 2024);
        System.out.println(d.formatarData());
    }
}
