package org.example;

import org.example.utill.Logger;

import java.util.Scanner;

public class ConfigurarRodadas {
    private Scanner sc = new Scanner(System.in);
    private Logger log = Logger.getInstance();

    public int configurarRodadas() {
        log.log("Escolha o tipo de jogo (limite de rodadas):");
        log.log("1 - Rápido (10 rodadas)");
        log.log("2 - Médio (20 rodadas)");
        log.log("3 - Demorado (30 rodadas)");
        int opcao = sc.nextInt();
        sc.nextLine();

        return switch (opcao) {
            case 1 -> 10;
            case 2 -> 20;
            case 3 -> 30;
            default -> 20;
        };
    }
}
