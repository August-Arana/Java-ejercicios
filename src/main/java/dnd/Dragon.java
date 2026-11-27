package dnd;

/**
 * Dragon
 */
public class Dragon extends Monstruo implements Volador, Lanzahechizos {

    public Dragon() {
    };

    public int atacar() {
        return 20;
    }

    public int volar(int velocidad) {
        return velocidad * 10;
    }

    public String lanzarHechizo(){
        return "Aliento de fuego!";
    }

}
