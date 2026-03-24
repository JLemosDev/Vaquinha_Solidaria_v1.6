package model;

public class Doacao {
    private double valor;
    private String data;
    private String metodo;

    public Doacao() {}

    public Doacao(double valor) {
        this.valor = valor;
    }

    public Doacao(double valor, String data, String metodo) {
        this.valor = valor;
        this.data = data;
        this.metodo = metodo;
    }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public String getData() { return data; }
    public void setData(String data) { this.data = data; }

    public String getMetodo() { return metodo; }
    public void setMetodo(String metodo) { this.metodo = metodo; }

    @Override
    public String toString() {
        return "Doacao{" +
                "valor=" + valor +
                ", data='" + data + '\'' +
                ", metodo='" + metodo + '\'' +
                '}';
    }
}

