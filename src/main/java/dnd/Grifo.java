package dnd;

/**
 * Grifo
 */
public class Grifo extends Monstruo implements Volador, Comerciable {

    public int atacar() {
        return 5;
    }

    public int volar(int cantidad) {
        System.out.println("El grifo vuela rapido, pero un dragon seguro seria mas rapido!");
        return cantidad*3;
    }

    public int getPrecio() {
        return 200;
    }
}
