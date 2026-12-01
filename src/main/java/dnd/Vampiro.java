package dnd;

/**
 * Vampiro
 */
public class Vampiro extends Monstruo implements NoMuerto {

    public int atacar() {
        return 5;
    }

    public void resucitar() {
        System.out.println("Vampiro resucita");
    }

    public void quemarseAlSol() {
        System.out.println("Vampiro se quema al sol");
    }

}
