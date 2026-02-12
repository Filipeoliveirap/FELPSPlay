package org.example;

import org.example.casa.*;
import org.example.desafio.*;

import java.util.Random;

public class TabuleiroBuilder {

    private static Random random = new Random();

    public static void popularTabuleiro(Tabuleiro tabuleiro) {
        int tamanho = tabuleiro.getTamanho();

        for (int i = 0; i < tamanho; i++) {
            Casa casa = gerarCasaAleatoria();
            tabuleiro.adicionarCasa(casa, i);
        }
    }

    private static Casa gerarCasaAleatoria() {
        int tipo = random.nextInt(100);

        if (tipo < 50) {
            return new CasaNeutra();
        } else if (tipo < 70) {
            return new CasaBonus();
        } else if (tipo < 85) {
            return new CasaPenalidade();
        } else {

            Desafio desafio = gerarDesafioAleatorio();
            return new CasaDesafio(desafio);
        }
    }

    private static Desafio gerarDesafioAleatorio() {
        int tipo = random.nextInt(4);
        switch (tipo) {
            case 0: return new DesafioMatematica();
            case 1: return new DesafioLogica();
            case 2: return new DesafioProgramacao();
            case 3: return new DesafioGeografia();
            default: return new DesafioMatematica();
        }
    }
}
