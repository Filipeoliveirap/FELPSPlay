package org.example.desafio;

import org.example.Jogador;
import org.example.utill.Logger;

import java.util.Scanner;

public class DesafioGeografia implements Desafio{

    @Override
    public void executar(Jogador jogador) {
        Scanner sc = new Scanner(System.in);

        Logger.getInstance().log("Desafio de Geografia: Qual é a capital da França?");
        System.out.print("Sua resposta: ");
        String resposta = sc.nextLine().trim().toLowerCase();

        if (resposta.equals("paris")) {
            Logger.getInstance().log("Correto!");
            jogador.adicionarPontos(10);
        } else {
            Logger.getInstance().log("Incorreto! A resposta certa é Paris.");
            jogador.adicionarPontos(-5);
        }
    }
}
