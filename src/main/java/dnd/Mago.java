package dnd;

public class Mago extends Lanzador implements Volador {

    private String name;
    private Dado dado = new Dado();
    private int hp;
    private int mana;
    private String color;
    private final Familiar cuervo = new Familiar("Volador", 10, "Majestic");
    // private -> desde afuera no se accede
    // final -> no se puede re asignar
    // static ->

    public Mago() {

    }

    public Mago(String name) {
        super(name);
    }

    public void lanzarHechizo(String hechizo) throws HechizoInvalidoException {
        if (hechizo == null || hechizo.isEmpty()) {
            throw new HechizoInvalidoException("El hechizo no tiene ningun nombre!!");
        }
    }

    public void familiarAtaca() {
        this.cuervo.atacar();
    }

    public int lanzarHechizo() {
        return dado.tirar();
    }

    public int volar(int cantidad){
        System.out.println("El mago sale volando!");

        return cantidad * 5;
    }

}
