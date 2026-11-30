package dnd;

public class Arma {

    private String tipo;
    private int danio;

    public Arma(String nombre, int danio) {

        this.tipo = nombre;
        this.danio = danio;

    }

    public void setDanio(int damage) {
        this.danio = damage;
    }

    public int getDanio() {
        System.out.println("El danio es de " + this.danio);
        return this.danio;
    }

    public String getNombre() {
        return this.tipo;
    }

    public boolean equals(Arma otra) {
        return this.tipo.equals(otra.tipo) && this.danio == otra.danio;
        // fijate que esta comparando los valores intrinsecos del arma
    }

}
