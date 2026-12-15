package Soldado;

import java.util.Arrays;

public class Patrulla {
    private Soldado[] Soldados;

    public Patrulla(Soldado[]soldados){
        this.soldados = Arrays.copyOf(soldados, soldados.length);
    }

    public Soldado getJefe() {
        return this.soldados[0];
    }
}

