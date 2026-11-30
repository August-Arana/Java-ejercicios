package dnd;

/**
 * CofreViejo
 */
public class CofreViejo {

    Arma arma;

    public CofreViejo() {
    }

    public void guardar(Arma item) {
        this.arma = item;

    }

    public Arma abrir() {
        return arma;
    }

    public boolean estaVacio() {
        return this.arma == null;
    }
}
