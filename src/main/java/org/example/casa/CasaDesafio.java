package org.example.casa;

import org.example.Jogador;
import org.example.desafio.Desafio;
import org.example.utill.Logger;

public class CasaDesafio implements Casa {

    private Desafio desafio; // Strategy

    public CasaDesafio(Desafio desafio) {
        this.desafio = desafio;
    }

    @Override
    public void executarAcao(Jogador jogador) {
        Logger.getInstance().log(jogador.getNome() + " caiu em uma casa de desafio!");
        desafio.executar(jogador);
    }
}
