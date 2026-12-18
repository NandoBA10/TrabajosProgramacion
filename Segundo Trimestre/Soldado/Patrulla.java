package Soldado;

import java.util.Arrays;

public class Patrulla {
    private Soldado[] Soldados;

    public Patrulla(Soldado[]soldados){
        this.Soldados = Arrays.copyOf(soldados, soldados.length);
    }

    public Soldado getJefe() {
        return this.Soldados[0];
    }
}

