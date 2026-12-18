package Soldado;

public class Soldado {
        private String nombre;
        private int balas;
        private TiposSoldado tipo;
        public static int municionEnDeposito = 10;

    public Soldado(String nombre, int balas, TiposSoldado tipo){

        this.nombre = nombre;
        this.balas = balas;
        this.tipo = tipo;

    }

    public Soldado(String nombre, TiposSoldado tipo){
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
        this.tipo = TiposSoldado.INFANTERIA;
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

    
    public String toString() {
        return "Soldado [nombre=" + nombre + ", balas=" + balas + ", tipo=" + tipo + "]";
    }

    public TiposSoldado getTipo() {
        return tipo;
    }

    

}

