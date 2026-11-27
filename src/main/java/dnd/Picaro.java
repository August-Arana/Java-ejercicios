package dnd;

public class Picaro extends Personaje {

    private Boolean estaEscondido;
    private Dado dado = new Dado();

    public Picaro(String nombre, int hp, int nivel) {
        super(nombre, hp, nivel);
        this.estaEscondido = false;
    }

    public void esconderse() {
        this.estaEscondido = true;
    }

    public int atacar() {
        if (estaEscondido) {
            System.out.println("Ataque furtivo x2!");
            return dado.tirar() *2;
        } else {
            return dado.tirar();
        }
    }

}
