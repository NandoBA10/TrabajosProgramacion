package Soldado;

import java.util.Arrays;

/**
 * Main
 */
public class Main {

    public static void main(String[] args) {

        Soldado.municionEnDeposito = 10;

        Soldado solAdri = new Soldado ("Adrian", 7, "Fracotirador");
        Soldado solBria = new Soldado ("Brian", 3, "Marine");
        Soldado solJuan = new Soldado ("Juanca", 10, "Infanteria");
        solAdri.disparar();
        
        Soldado[] misSoldados = new Soldado[]{solAdri, solBria, solJuan};
        
        Patrulla miPatrulla = new Patrulla(misSoldados);

        misSoldados[0] = null;
    }
}
