package org.example.desafio;

import org.example.Jogador;
import org.example.utill.Logger;

import java.util.Scanner;

public class DesafioProgramacao implements Desafio{

    @Override
    public void executar(Jogador jogador) {
        Scanner sc = new Scanner(System.in);

        Logger.getInstance().log("Desafio de Programação: Qual será a saída deste código?");
        Logger.getInstance().log("int a = 5; int b = 3; System.out.println(a + b);");
        System.out.print("Sua resposta: ");
        int resposta = sc.nextInt();

        if (resposta == 8) {
            Logger.getInstance().log("Correto!");
            jogador.adicionarPontos(10);
        } else {
            Logger.getInstance().log("Incorreto!");
            jogador.adicionarPontos(-5);
        }
    }
}
