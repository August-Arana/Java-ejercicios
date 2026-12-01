package dnd;

/**
 * Esqueleto
 */
public class Esqueleto extends Monstruo implements NoMuerto {

    public int atacar() {
        return 2;
    }

    public void resucitar() {
        System.out.println("Esqueleto resucita");
    }

    public void quemarseAlSol() {
        System.out.println("Esqueleto se quema al sol");
    }

}
