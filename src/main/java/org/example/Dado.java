package org.example;

import org.example.utill.Logger;

import java.util.Random;

public class Dado {

    private Random random;

    public Dado() {
        this.random = new Random();
    }

    public int lancar() {
        int resultado = random.nextInt(6) + 1;
        Logger.getInstance().log("Dado rolou: " + resultado);
        return resultado;
    }
}
