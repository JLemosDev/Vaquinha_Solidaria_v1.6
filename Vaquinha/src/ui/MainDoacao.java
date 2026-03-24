package ui;

import model.Doacao;

public class MainDoacao {
    public static void main(String[] args) {
        Doacao d1 = new Doacao();
        Doacao d2 = new Doacao(150.0);
        Doacao d3 = new Doacao(250.0, "09/10/2025", "PIX");

        d1.setValor(100.0);
        d1.setMetodo("Cartão");

        System.out.println("Doação 1: R$" + d1.getValor() + " via " + d1.getMetodo());
        System.out.println("Doação 2: R$" + d2.getValor());
        System.out.println("Doação 3: R$" + d3.getValor() + " em " + d3.getData() + " via " + d3.getMetodo());
    }
}
