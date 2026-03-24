package ui;

import model.Organizador;

public class MainOrganizador {
    public static void main(String[] args) {
        Organizador o1 = new Organizador();
        Organizador o2 = new Organizador("Mariana", "mariana@email.com");
        Organizador o3 = new Organizador("Rafael", "rafael@email.com", "123.456.789-00");

        o1.setNome("Joana");
        o1.setEmail("joana@email.com");

        System.out.println("Organizador 1: " + o1.getNome());
        System.out.println("Organizador 2: " + o2.getNome());
        System.out.println("Organizador 3: " + o3.getNome() + " CPF: " + o3.getCpf());
    }
}


