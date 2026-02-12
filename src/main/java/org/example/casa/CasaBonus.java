package org.example.casa;

import org.example.Jogador;
import org.example.utill.Logger;

public class CasaBonus  implements Casa{
    private int pontosBonus;
    private int casasAvanco;

    public CasaBonus() {
        this.pontosBonus = 5;   // ou parametrizar
        this.casasAvanco = 2;   // ou parametrizar
    }

    @Override
    public void executarAcao(Jogador jogador) {
        Logger.getInstance().log(jogador.getNome() + " caiu em uma casa bônus!");
        jogador.adicionarPontos(pontosBonus);
        jogador.avancar(casasAvanco);
    }
}
