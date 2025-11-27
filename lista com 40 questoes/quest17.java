public class Cliente {
    private String nome;
    private String cpf;
    private String email;
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        if (cpf == null) return;
        String cpfLimpo = cpf.replaceAll("[^0-9]", "");
        if (cpfLimpo.length() == 11) this.cpf = cpfLimpo;
        else System.out.println("CPF inválido! Deve conter 11 dígitos.");
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
