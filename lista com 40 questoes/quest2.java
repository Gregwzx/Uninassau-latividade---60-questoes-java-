public class CriarTresPessoas {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa();
        Pessoa p2 = new Pessoa();
        Pessoa p3 = new Pessoa();
        p1.nome = "Maria";
        p1.idade = 30;
        p2.nome = "Carlos";
        p2.idade = 40;
        p3.nome = "Ana";
        p3.idade = 22;
        System.out.println(p1.nome + " tem " + p1.idade + " anos");
        System.out.println(p2.nome + " tem " + p2.idade + " anos");
        System.out.println(p3.nome + " tem " + p3.idade + " anos");
    }
}
