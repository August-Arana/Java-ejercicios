package dnd;

/**
 * Main
 */
public class Main9 {

    public static void main(String[] args) {
        Guerrero Thorin = new Guerrero("Thorin", 14);
        TiradaConVentaja bendicion = new TiradaConVentaja();
        TiradaConDesventaja maldicion = new TiradaConDesventaja();
        Dado dad = new Dado();

        for (int i = 0; i < 10; i++) {
            int resultado = Thorin.tirarEstrategia(dad);
            System.out.println("Thorin saco " + resultado + " en esta tirada");

        }

        System.out.println("Thorin recibe una bendicion");

        Thorin.setEstrategia(bendicion);

        for (int i = 0; i < 10; i++) {
            int resultado = Thorin.tirarEstrategia(dad);
            System.out.println("Thorin saco " + resultado + " en esta tirada");

        }

        Thorin.setEstrategia(maldicion);
        for (int i = 0; i < 10; i++) {
            int resultado = Thorin.tirarEstrategia(dad);
            System.out.println("Thorin saco " + resultado + " en esta tirada");

        }
        // - 📜 **Pregunta corta**: en este ejercicio, ¿quién es el **contexto**, quién
        // es la **estrategia** y quiénes son las **estrategias concretas**? Escribí el
        // enunciado del patrón.
        // el contexto, entiendo, es el personaje en si mismo, si esta bendito, maldito
        // o normal, la estrategia y las estrategias concretas... no lo se!
        //
        // contexto ---> clase que tiene una estrategia y le delega el trabajo a esa
        // estrategia
        // estrategia ---> la interfaz comun, el contrato que cumplen las variantes
        // concretas ---> cada implementacion del algoritmo
        // ┌───────────────┬──────────────────────────────┬────────────────────────────┐
        // │ Rol │ Qué es │ En tu código │
        // ├───────────────┼──────────────────────────────┼────────────────────────────┤
        // │ │ La clase que tiene una │ │
        // │ Contexto │ estrategia y le delega el │ Personaje (y por herencia │
        // │ │ trabajo. No sabe cuál le │ Guerrero/Thorin) │
        // │ │ tocó. │ │
        // ├───────────────┼──────────────────────────────┼────────────────────────────┤
        // │ │ La interfaz común, el │ EstategiaDeTirada, con int │
        // │ Estrategia │ contrato que cumplen todas │ tirar(Dado) │
        // │ │ las variantes │ │
        // ├───────────────┼──────────────────────────────┼────────────────────────────┤
        // │ Estrategias │ Cada implementación del │ TiradaNomral, │
        // │ concretas │ algoritmo │ TiradaConVentaja, │
        // │ │ │ TiradaConDesventaja │
        // └───────────────┴──────────────────────────────┴────────────────────────────┘
    }
}
