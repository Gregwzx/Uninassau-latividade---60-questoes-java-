import java.util.Scanner;

public class idade {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o ano que você nasceu: ");
        int ano = entrada.nextInt();

        int idade = 2025 - ano; // calcula a idade

        if (idade < 18) {
            System.out.print("Você é menor de 18 anos!Sua idade é: "+idade + "anos");
        } else {
            System.out.print("Você é maior de idade! Você tem: "+idade + "anos");
        }

        entrada.close();
    }
}