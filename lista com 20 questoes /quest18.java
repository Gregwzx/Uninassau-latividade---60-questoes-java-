import java.util.Scanner;

public class VogalOuConsoante {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char c = sc.next().toLowerCase().charAt(0);
        if (c == 'a' || c == 'b' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
            System.out.println("Vogal");
        else
            System.out.println("Consoante");
    }
}
