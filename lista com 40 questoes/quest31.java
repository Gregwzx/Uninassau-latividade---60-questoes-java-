public class Hora {
    private int horas;
    private int minutos;
    private int segundos;
    public Hora(int horas, int minutos, int segundos) {
        setHoras(horas);
        setMinutos(minutos);
        setSegundos(segundos);
    }
    public int getHoras() {
        return horas;
    }
    public void setHoras(int horas) {
        if (horas >= 0 && horas <= 23) this.horas = horas;
    }
    public int getMinutos() {
        return minutos;
    }
    public void setMinutos(int minutos) {
        if (minutos >= 0 && minutos <= 59) this.minutos = minutos;
    }
    public int getSegundos() {
        return segundos;
    }
    public void setSegundos(int segundos) {
        if (segundos >= 0 && segundos <= 59) this.segundos = segundos;
    }
    public String formatar() {
        return String.format("%02d:%02d:%02d", horas, minutos, segundos);
    }
    public static void main(String[] args) {
        Hora h = new Hora(14, 30, 45);
        System.out.println(h.formatar());
    }
}
