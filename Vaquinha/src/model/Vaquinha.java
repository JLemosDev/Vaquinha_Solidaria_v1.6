package model;

public class Vaquinha {
    private String titulo;
    private double meta;
    private double arrecadado;

    public Vaquinha() {}

    public Vaquinha(String titulo, double meta) {
        this.titulo = titulo;
        this.meta = meta;
    }

    public Vaquinha(String titulo, double meta, double arrecadado) {
        this.titulo = titulo;
        this.meta = meta;
        this.arrecadado = arrecadado;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public double getMeta() { return meta; }
    public void setMeta(double meta) { this.meta = meta; }

    public double getArrecadado() { return arrecadado; }
    public void setArrecadado(double arrecadado) { this.arrecadado = arrecadado; }

    public double getPercentualArrecadado() {
        if (meta <= 0) return 0;
        return (arrecadado / meta) * 100;
    }

    @Override
    public String toString() {
        return "Vaquinha{" +
                "titulo='" + titulo + '\'' +
                ", meta=" + meta +
                ", arrecadado=" + arrecadado +
                ", percentual=" + String.format("%.2f", getPercentualArrecadado()) + "%" +
                '}';
    }
}

