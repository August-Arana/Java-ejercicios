package dnd;

/**
 * CofreViejo
 */
public class CofreViejo {

    Object arma;

    public CofreViejo() {
    }

    public void guardar(Object item) {
        this.arma = item;

    }

    public Object abrir() {
        return arma;
    }

    public boolean estaVacio() {
        return this.arma == null;
    }
}
