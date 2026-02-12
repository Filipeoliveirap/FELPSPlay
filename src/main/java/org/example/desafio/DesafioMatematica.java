package org.example.desafio;

import org.example.Jogador;
import org.example.utill.Logger;

import java.util.Scanner;

public class DesafioMatematica implements Desafio{
    @Override
    public void executar(Jogador jogador) {
        Scanner sc = new Scanner(System.in);

        Logger.getInstance().log("Desafio de Matemática: Qual é o resultado de 8 * 7?");
        System.out.print("Sua resposta: ");
        int resposta = sc.nextInt();

        if (resposta == 56) {
            Logger.getInstance().log("Correto!");
            jogador.adicionarPontos(10);
        } else {
            Logger.getInstance().log("Incorreto!");
            jogador.adicionarPontos(-5);
        }
    }
}
