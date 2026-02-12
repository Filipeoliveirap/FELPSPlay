package org.example.casa;

import org.example.Jogador;
import org.example.utill.Logger;

public class CasaPenalidade implements Casa {
    private int pontosPerdidos;
    private boolean perdeTurno;

    public CasaPenalidade() {
        this.pontosPerdidos = 5;
        this.perdeTurno = true;
    }

    @Override
    public void executarAcao(Jogador jogador) {
        Logger.getInstance().log(jogador.getNome() + " caiu em uma casa de penalidade!");
        jogador.adicionarPontos(-pontosPerdidos);
        if (perdeTurno) {
            jogador.perderTurno();
        }
    }
}
