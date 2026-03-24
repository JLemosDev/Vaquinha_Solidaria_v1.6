package ui;

import model.Vaquinha;

public class MainVaquinha {
    public static void main(String[] args) {
        Vaquinha v1 = new Vaquinha();
        Vaquinha v2 = new Vaquinha("Ajuda Hospitalar", 5000.0);
        Vaquinha v3 = new Vaquinha("Campanha Animal", 3000.0, 1200.0);

        v1.setTitulo("Nova Esperança");
        v1.setMeta(8000.0);

        System.out.println("Vaquinha 1: " + v1.getTitulo() + " - Meta: R$" + v1.getMeta());
        System.out.println("Vaquinha 2: " + v2.getTitulo() + " - Meta: R$" + v2.getMeta());
        System.out.println("Vaquinha 3: " + v3.getTitulo() + " - Arrecadado: R$" + v3.getArrecadado());
    }
}

