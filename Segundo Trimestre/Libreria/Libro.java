package Libreria;
public class Libro {
    private String titulo;
    int paginas;
    private boolean prestado = false;
    private final String ISBN;
    private static boolean reservable;
    private Trilogia trilogia;
    private static int cambiosDeTitulo = 0;


    public void setPaginas(int paginas) {
        this.paginas = paginas;   
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }

    public boolean isPrestado() {
        return prestado;
    }

    public String getISBN() {
        return ISBN;
    }

    public static void setReservable(boolean reservable) {
        Libro.reservable = reservable;
    }

    public static boolean isReservable() {
        return reservable;
    }

    public void setTrilogia(Trilogia trilogia) {
        this.trilogia = trilogia;
    }

    public Trilogia getTrilogia() {
        return trilogia;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }
    
    public String getTitulo() {
        return this.titulo;
    }

    

    


}
