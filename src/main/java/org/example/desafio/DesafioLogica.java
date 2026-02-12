package org.example.desafio;

import org.example.Jogador;
import org.example.utill.Logger;

import java.util.Scanner;

public class DesafioLogica implements Desafio{
    @Override
    public void executar(Jogador jogador) {
        Scanner sc = new Scanner(System.in);

        Logger.getInstance().log("Desafio de Lógica: Qual é o próximo número da sequência 2, 4, 8, 16, ?");
        System.out.print("Sua resposta: ");
        int resposta = sc.nextInt();

        if (resposta == 32) {
            Logger.getInstance().log("Correto!");
            jogador.adicionarPontos(10);
        } else {
            Logger.getInstance().log("Incorreto!");
            jogador.adicionarPontos(-5);
        }
    }
}
