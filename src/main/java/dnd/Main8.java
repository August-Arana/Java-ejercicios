package dnd;

/**
 * Main
 */
public class Main8 {

    public static void main(String[] args) {
        Guerrero Thorin = new Guerrero("Thorin", 14);
        Dado dado = new Dado();
        Arma espada = new Arma("Espada", 2);
        FormaDeAtacar Espada = new AtaqueConArma(dado, espada);
        FormaDeAtacar punos = new AtaqueDesarmado();
        FormaDeAtacar magia = new AtaqueConHechizo(dado);

        Thorin.setEstilo(Espada);
        int ataque = Thorin.atacar();
        System.out.println("Thorin ataca y hace " + ataque + " de danio");
        Thorin.setEstilo(punos);
        ataque = Thorin.atacar();
        System.out.println("Thorin ataca y hace " + ataque + " de danio");
        Thorin.setEstilo(magia);
        ataque = Thorin.atacar();
        System.out.println("Thorin ataca y hace " + ataque + " de danio");

        // - 📜 **Pregunta corta**: ¿qué significa "favorecer la composición por sobre
        // la herencia" y qué ganaste en este ejercicio?
        // Lo que gane en este ejercicio es poder modificar el comportamiento de una
        // clase... en ejecucion!

    }
}
