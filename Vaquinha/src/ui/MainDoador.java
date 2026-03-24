package ui;

import model.Doador;

public class MainDoador {
    public static void main(String[] args) {
        Doador d1 = new Doador();
        Doador d2 = new Doador("Ana", "ana@email.com");
        Doador d3 = new Doador("Carlos", "carlos@email.com", 200.0);

        d1.setNome("Lucas");
        d1.setEmail("lucas@email.com");

        System.out.println("Doador 1: " + d1.getNome() + " - " + d1.getEmail());
        System.out.println("Doador 2: " + d2.getNome() + " - " + d2.getEmail());
        System.out.println("Doador 3: " + d3.getNome() + " - Última doação R$" + d3.getUltimaDoacao());
    }
}
