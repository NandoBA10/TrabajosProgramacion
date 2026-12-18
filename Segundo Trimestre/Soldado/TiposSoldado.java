package Soldado;

/**
 * TiposSoldado
 */
public enum TiposSoldado {
    MARINE(1500, "Rifle"),
    FRANCOTIRADOR(2000, "AWM"),
    INFANTERIA(1200, "Fusil");

    private int sueldo;
    private String arma;

    private TiposSoldado(int sueldo, String arma) {
        this.sueldo = sueldo;
        this.arma = arma;
    }

    public int getSueldo() {
        return sueldo;
    }

    public String getArma() {
        return arma;
    }

    
}