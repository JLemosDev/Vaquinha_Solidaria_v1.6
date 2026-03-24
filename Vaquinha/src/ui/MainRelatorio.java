package ui;

import model.Relatorio;

public class MainRelatorio {
    public static void main(String[] args) {
        Relatorio r1 = new Relatorio();
        Relatorio r2 = new Relatorio("Relatório Mensal");
        Relatorio r3 = new Relatorio("Campanha Saúde", 5, 1200.0);

        r1.setTitulo("Relatório Geral");
        r1.setTotalDoadores(10);
        r1.setTotalArrecadado(2500.0);

        System.out.println("Relatório 1: " + r1.getTitulo());
        System.out.println("Relatório 2: " + r2.getTitulo());
        System.out.println("Relatório 3: " + r3.getTitulo() + " - Doadores: " + r3.getTotalDoadores() + " - Total: R$" + r3.getTotalArrecadado());
    }
}
