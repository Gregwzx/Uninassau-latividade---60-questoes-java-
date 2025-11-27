import java.util.Scanner;

public class AdivinheNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int chute = sc.nextInt();
        int segredo = 7;
        if (chute == segredo) System.out.println("Acertou");
        else System.out.println("Errou");
    }
}
