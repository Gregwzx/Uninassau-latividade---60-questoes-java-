import java.util.Scanner;

public class IMC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double peso = sc.nextDouble();
        double altura = sc.nextDouble();
        System.out.println(peso / (altura * altura));
    }
}
