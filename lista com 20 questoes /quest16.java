import java.util.Scanner;

public class LoginSimples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String usuarioCorreto = "admin";
        String senhaCorreta = "1234";
        String u = sc.next();
        String s = sc.next();
        if (u.equals(usuarioCorreto) && s.equals(senhaCorreta)) System.out.println("Acesso permitido");
        else System.out.println("Acesso negado");
    }
}
