package dnd;

/**
 * Cofre
 */
public class Cofre<T> {

    T item;

    public Cofre() {
    }

    public void guardar(T item) {
        this.item = item;
    }

    public T abrir() {
        return item;
    }

    public boolean estaVacio() {
        return this.item == null;
    }

}
