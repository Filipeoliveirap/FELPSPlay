package org.example.casa;

import org.example.Jogador;
import org.example.utill.Logger;

public class CasaNeutra implements Casa {

    @Override
    public void executarAcao(Jogador jogador) {
        Logger.getInstance().log(jogador.getNome() + " caiu em uma casa neutra. Nada acontece.");
    }
}
