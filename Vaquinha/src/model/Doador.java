package model;

public class Doador extends Usuario {
    private double ultimaDoacao;

    public Doador() {}

    public Doador(String nome, String email) {
        super(nome, email);
    }

    public Doador(String nome, String email, double ultimaDoacao) {
        super(nome, email);
        this.ultimaDoacao = ultimaDoacao;
    }

    public double getUltimaDoacao() { return ultimaDoacao; }
    public void setUltimaDoacao(double ultimaDoacao) { this.ultimaDoacao = ultimaDoacao; }

    @Override
    public void exibirInformacoes() {
        System.out.println("Doador: " + getNome() + " (" + getEmail() + ")");
    }

    @Override
    public String toString() {
        return "Doador{" +
                "nome='" + getNome() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", ultimaDoacao=" + ultimaDoacao +
                '}';
    }
}

