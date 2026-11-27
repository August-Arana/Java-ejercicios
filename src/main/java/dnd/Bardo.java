package dnd;

/**
 * Bardo
 */
public class Bardo extends Personaje {

    private Dado dado = new Dado();


    public int atacar(){
       return dado.tirar(); 
       // si no implemento el metodo atacar, da error
    }

}
