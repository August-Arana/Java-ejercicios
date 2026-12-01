package dnd;

/**
 * Zombi
 */
public class Zombi extends Monstruo implements NoMuerto {

    public int atacar() {
        return 3;
    }

    public void resucitar() {
        System.out.println("Zombi resucita");
    }

    public void quemarseAlSol() {
        System.out.println("Zombi se quema al sol");
    }

}
