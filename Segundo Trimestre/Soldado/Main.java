package Soldado;

import java.util.Arrays;

/**
 * Main
 */
public class Main {

    public static void main(String[] args) {

        Soldado.municionEnDeposito = 10;

        Soldado solAdri = new Soldado ("Adrian", 7, TiposSoldado.FRANCOTIRADOR);
        Soldado solBria = new Soldado ("Brian", 3, TiposSoldado.MARINE);
        Soldado solJuan = new Soldado ("Juanca", 10, TiposSoldado.INFANTERIA);
        
        
        Soldado[] misSoldados = new Soldado[]{solAdri, solBria, solJuan};
        
        Patrulla miPatrulla = new Patrulla(misSoldados);

        System.out.println(solAdri.toString());

        misSoldados[0] = null;

        solAdri.getTipo().getSueldo();

        if (solAdri.getTipo() == TiposSoldado.FRANCOTIRADOR) {
            System.out.println("Adri es un francotirador");
        }

        switch (solAdri.getTipo()) {
            case TiposSoldado.FRANCOTIRADOR:

                break;
            case TiposSoldado.MARINE:

                break;
            case TiposSoldado.INFANTERIA:

                break;
            
        }
    }
}
