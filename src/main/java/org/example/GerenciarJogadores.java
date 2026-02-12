package org.example;

import org.example.utill.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GerenciarJogadores {
    private Scanner sc = new Scanner(System.in);
    private Logger log = Logger.getInstance();

    public List<Jogador> cadastrarJogadores() {
        List<Jogador> jogadores = new ArrayList<>();
        log.log("Quantos jogadores irão participar?");
        int qtd = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < qtd; i++) {
            log.log("Digite o nome do jogador " + (i+1) + ":");
            String nome = sc.nextLine();
            jogadores.add(new Jogador(nome));
        }
        return jogadores;
    }
}
