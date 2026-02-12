package org.example;

import org.example.casa.Casa;

import org.example.utill.Logger;

import java.util.ArrayList;
import java.util.List;

public class Tabuleiro {

    private List<Casa> casas;

    public Tabuleiro(int tamanho) {
        casas = new ArrayList<>();
        inicializarCasas(tamanho);
    }

    private void inicializarCasas(int tamanho) {
        for (int i = 0; i < tamanho; i++) {
            casas.add(new org.example.casa.CasaNeutra());
        }
        Logger.getInstance().log("Tabuleiro criado com " + tamanho + " casas.");
    }

    public Casa getCasa(int posicao) {
        if (posicao >= casas.size()) {
            posicao = casas.size() - 1;
        }
        return casas.get(posicao);
    }

    public void adicionarCasa(Casa casa, int posicao) {
        if (posicao >= 0 && posicao < casas.size()) {
            casas.set(posicao, casa);
        } else {
            Logger.getInstance().log("Posição inválida para adicionar casa.");
        }
    }

    public int getTamanho() {
        return casas.size();
    }

    public List<Casa> getCasas() {
        return casas;
    }
}
