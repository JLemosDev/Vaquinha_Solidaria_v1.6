package model;

public class Pagamento {
    private String metodo;
    private String status;
    private double valor;

    public Pagamento() {}

    public Pagamento(String metodo) {
        this.metodo = metodo;
    }

    public Pagamento(String metodo, String status, double valor) {
        this.metodo = metodo;
        this.status = status;
        this.valor = valor;
    }

    public String getMetodo() { return metodo; }
    public void setMetodo(String metodo) { this.metodo = metodo; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    @Override
    public String toString() {
        return "Pagamento{" +
                "metodo='" + metodo + '\'' +
                ", status='" + status + '\'' +
                ", valor=" + valor +
                '}';
    }
}
