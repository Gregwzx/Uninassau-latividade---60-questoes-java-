import java.util.Scanner;
import java.util.Locale;

public class conversor {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
         entrada.useLocale(new Locale("pt", "BR"));

        System.out.print("Digite o valor em real que você quer converter em dólar: ");
        double valor_real = entrada.nextDouble();

        double valor = valor_real / 5.29;
        System.out.printf("O valor em dolar é %.2f%n:", valor);

        entrada.close();



    }
    
}
