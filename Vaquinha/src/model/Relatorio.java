package model;

public class Relatorio {
    private String titulo;
    private int totalDoadores;
    private double totalArrecadado;

    public Relatorio() {}

    public Relatorio(String titulo) {
        this.titulo = titulo;
    }

    public Relatorio(String titulo, int totalDoadores, double totalArrecadado) {
        this.titulo = titulo;
        this.totalDoadores = totalDoadores;
        this.totalArrecadado = totalArrecadado;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public int getTotalDoadores() { return totalDoadores; }
    public void setTotalDoadores(int totalDoadores) { this.totalDoadores = totalDoadores; }

    public double getTotalArrecadado() { return totalArrecadado; }
    public void setTotalArrecadado(double totalArrecadado) { this.totalArrecadado = totalArrecadado; }

    @Override
    public String toString() {
        return "Relatorio{" +
                "titulo='" + titulo + '\'' +
                ", totalDoadores=" + totalDoadores +
                ", totalArrecadado=" + totalArrecadado +
                '}';
    }
}
