package dnd;

/**
 * Lanzador
 */
public abstract class Lanzador extends Personaje {

    private int mana;
    private String name;

    public Lanzador() {
    }

    public Lanzador(String name) {
        this.name = name;
    }

    public abstract int lanzarHechizo();

    public int atacar() {
        if (this.mana > 0) {
            return 10;
        } else {
            return 1;
        }
    }

    // las clases, si tienen al menos 1 metodo abstracto, deben ser abstractas, las clases abstractas indican que una sub clase debe, obligatoriamente implementar un metodo. no les dice como hacerlo, simplemente lo hacen.
    // Por otr lado, una clase abstracta puede no tener metodos abstractos. recorda que las clases abstractas son aquellas que no se pueden instancias, sino que se usan como plantillas para que otras implementen sus metodos.
    // la idea que la primera clase concreta implementa todo lo que esta en deuda
    // atacar:
    // P (metodo abs) -> L (metodo concreto) -> M (acceso sin definicion) aca aparece el problema que resolvemos luego con interfaces.

}
