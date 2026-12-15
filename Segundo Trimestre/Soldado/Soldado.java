package Soldado;

public class Soldado {
    public static void main(String[] args) {
        private String nombre;
        private int balas;
        private String tipo;
        public static int municionEnDeposito;

    }

    public Soldado(String nombre, int balas, String tipo){

        this.nombre = nombre;
        this.balas = balas;
        this.tipo = tipo;

    }

    public Soldado(String nombre, String tipo){
        this(nombre);
        this.nombre = nombre;
        this.balas = 10;
        this.tipo = tipo;
    }

    public Soldado(String nombre) throws IllegalArgumentException{
        //Lógica de validación
        if(nombre.isBlank()){
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
        this.balas = 10;
        this.tipo = "Infanteria";
    };

    public void disparar(int balas){
        if(this.balas == 0){
            municionEnDeposito--;
            this.balas = 10;
        }
        this.balas--;
    }

    public void dispararRafaga(int balas){
        for(int i = 0; i< balas; i++){
            int disparar = 1;
            this.disparar(disparar);
        }
    }

    private boolean esNombreValido(String nombre){
        return !nombre.isblank();
    }

    
}

