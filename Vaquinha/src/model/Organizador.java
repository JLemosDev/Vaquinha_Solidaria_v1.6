package model;

public class Organizador extends Usuario {
    private String cpf;

    public Organizador() {}

    public Organizador(String nome, String email) {
        super(nome, email);
    }

    public Organizador(String nome, String email, String cpf) {
        super(nome, email);
        this.cpf = cpf;
    }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    @Override
    public void exibirInformacoes() {
        System.out.println("Organizador: " + getNome() + " (" + getEmail() + ")");
    }

    @Override
    public String toString() {
        return "Organizador{" +
                "nome='" + getNome() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", cpf='" + cpf + '\'' +
                '}';
    }
}
