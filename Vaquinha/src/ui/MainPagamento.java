package ui;

import model.Pagamento;

public class MainPagamento {
    public static void main(String[] args) {
        Pagamento p1 = new Pagamento();
        Pagamento p2 = new Pagamento("PIX");
        Pagamento p3 = new Pagamento("Cartão", "Aprovado", 500.0);

        p1.setMetodo("Boleto");
        p1.setStatus("Pendente");
        p1.setValor(200.0);

        System.out.println("Pagamento 1: " + p1.getMetodo() + " - " + p1.getStatus() + " - R$" + p1.getValor());
        System.out.println("Pagamento 2: " + p2.getMetodo());
        System.out.println("Pagamento 3: " + p3.getMetodo() + " - " + p3.getStatus() + " - R$" + p3.getValor());
    }
}
