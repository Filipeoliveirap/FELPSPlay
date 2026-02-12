package org.example;

import org.example.casa.Casa;
import org.example.utill.Logger;

import java.util.List;

public class Jogo {

    private List<Jogador> jogadores;
    private Tabuleiro tabuleiro;
    private Dado dado;
    private int turnoAtual;
    private int rodadaAtual;
    private int rodadasMaximas;
    private boolean finalizado;


    public Jogo() {
        turnoAtual = 0;
        rodadaAtual = 1;
        finalizado = false;
        dado = new Dado();
    }
    public void iniciarJogo() {
        GerenciarJogadores gerenciador = new GerenciarJogadores();
        ConfigurarTabuleiro configuradorTabuleiro = new ConfigurarTabuleiro();
        ConfigurarRodadas configuradorRodadas = new ConfigurarRodadas();

        jogadores = gerenciador.cadastrarJogadores();
        tabuleiro = configuradorTabuleiro.criarTabuleiro();
        rodadasMaximas = configuradorRodadas.configurarRodadas();

        Logger.getInstance().log("Iniciando jogo...");

        this.rodadaAtual = 1;
        this.turnoAtual = 0;
        this.finalizado = false;

        while (!finalizado) {
            Jogador jogadorAtual = jogadores.get(turnoAtual);

            if (!jogadorAtual.isPerdeProximoTurno()) {
                Logger.getInstance().log("\nÉ a vez de " + jogadorAtual.getNome());
                executarTurno(jogadorAtual);
            } else {
                Logger.getInstance().log(jogadorAtual.getNome() + " perdeu este turno!");
                jogadorAtual.setPerdeProximoTurno(false);
            }

            turnoAtual = (turnoAtual + 1) % jogadores.size();
            if (turnoAtual == 0) rodadaAtual++;

            if (verificarVitoria() || rodadaAtual > rodadasMaximas) {
                finalizar();
                finalizado = true;
            }
        }
    }

    private void executarTurno(Jogador jogador) {
        int resultadoDado = dado.lancar();
        Logger.getInstance().log(jogador.getNome() + " rolou o dado: " + resultadoDado);

        jogador.avancar(resultadoDado);

        if (jogador.getPosicao() >= tabuleiro.getTamanho()) {
            jogador.setPosicao(tabuleiro.getTamanho() - 1);
        }


        Casa casaAtual = tabuleiro.getCasa(jogador.getPosicao());
        casaAtual.executarAcao(jogador);

        Logger.getInstance().log(jogador.getNome() + " agora está na casa " + jogador.getPosicao() +
                " com " + jogador.getPontos() + " pontos");
    }


    private boolean verificarVitoria() {
        for (Jogador jogador : jogadores) {
            if (jogador.getPosicao() == tabuleiro.getTamanho() - 1) {
                Logger.getInstance().log(jogador.getNome() + " chegou ao final!");
                return true;
            }
        }
        return false;
    }


    private void finalizar() {
        Logger.getInstance().log("\nJogo finalizado! Ranking final:");

        jogadores.sort((j1, j2) -> Integer.compare(j2.getPontos(), j1.getPontos()));

        for (int i = 0; i < jogadores.size(); i++) {
            Jogador j = jogadores.get(i);
            Logger.getInstance().log((i + 1) + "º - " + j.getNome() + " : " + j.getPontos() + " pontos");
        }

        Logger.getInstance().log("Obrigado por jogar!");
    }



}
