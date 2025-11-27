import java.util.Scanner;

public class CalculadoraSimples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n1 = sc.nextDouble();
        double n2 = sc.nextDouble();
        char op = sc.next().charAt(0);
        double r = 0;

        if (op == '+') r = n1 + n2;
        else if (op == '-') r = n1 - n2;
        else if (op == '*') r = n1 * n2;
        else if (op == '/') r = n1 / n2;
        else {
            System.out.println("Operador inválido");
            return;
        }

        System.out.println(r);
    }
}
