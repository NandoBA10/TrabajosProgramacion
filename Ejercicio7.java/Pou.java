public class Pou {
    private String nombre;
    private int energia;
    private int diversion;


    public Pou(String nombre, int energia, int diversion){
        if (nombre == null || nombre == "" || energia < 0 || energia > 100 | diversion < 0 | diversion > 100) {
            throw new IllegalArgumentException();
        } else {
            this.nombre = nombre;
            this.energia = energia;
            this.diversion = diversion;
        }
    }


    public String getNombre() {
        return nombre;
    }


    public int getEnergia() {
        return energia;
    }


    public int getDiversion() {
        return diversion;
    }

    public void comer(){
        this.energia += 20;
        this.diversion -= 5;

        if(this.energia > 100) {
            this.energia = 100;
        }

        if(this.diversion < 0) {
            this.diversion = 0;
        }
    }

    public void jugar () {
        if (this.energia < 15) {
            throw new IllegalStateException();
        }
        this.energia -= 15;
        this.diversion += 25;

        if(this.diversion > 100) {
            this.diversion = 100;
        }
    }
    
}
