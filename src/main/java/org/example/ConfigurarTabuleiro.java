package org.example;

import org.example.utill.Logger;

import java.util.Scanner;

public class ConfigurarTabuleiro {
    private Scanner sc = new Scanner(System.in);
    private Logger log = Logger.getInstance();

    public Tabuleiro criarTabuleiro() {
        log.log("Escolha o tamanho do tabuleiro:");
        log.log("1 - Pequeno (20 casas)");
        log.log("2 - Médio (30 casas)");
        log.log("3 - Grande (50 casas)");
        int opcao = sc.nextInt();
        sc.nextLine();

        int tamanho;
        switch (opcao) {
            case 1 -> tamanho = 20;
            case 2 -> tamanho = 30;
            case 3 -> tamanho = 50;
            default -> tamanho = 30;
        }

        Tabuleiro tabuleiro = new Tabuleiro(tamanho);
        TabuleiroBuilder.popularTabuleiro(tabuleiro);
        return tabuleiro;
    }
}
