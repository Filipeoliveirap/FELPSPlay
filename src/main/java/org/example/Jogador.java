package org.example;

import org.example.utill.Logger;


public class Jogador {

    private String nome;
    private int posicao;
    private int pontos;
    private boolean perdeProximoTurno;

    public Jogador(String nome) {
        this.nome = nome;
        this.posicao = 0;
        this.pontos = 0;
        this.perdeProximoTurno = false;
    }

    public void avancar(int casas) {
        this.posicao += casas;
        Logger.getInstance().log(nome + " avançou " + casas + " casas. Agora está na posição " + posicao);
    }


    public void adicionarPontos(int pontos) {
        this.pontos += pontos;
        if (this.pontos < 0) this.pontos = 0;
        Logger.getInstance().log(nome + " agora tem " + this.pontos + " pontos.");
    }

    public void perderTurno() {
        this.perdeProximoTurno = true;
        Logger.getInstance().log(nome + " perderá o próximo turno!");
    }

    public String getNome() {
        return nome;
    }

    public int getPosicao() {
        return posicao;
    }

    public void setPosicao(int posicao) {
        this.posicao = posicao;
    }

    public int getPontos() {
        return pontos;
    }

    public boolean isPerdeProximoTurno() {
        return perdeProximoTurno;
    }

    public void setPerdeProximoTurno(boolean perdeProximoTurno) {
        this.perdeProximoTurno = perdeProximoTurno;
    }

    public void resetar() {
        this.posicao = 0;
        this.pontos = 0;
        this.perdeProximoTurno = false;
    }
}
