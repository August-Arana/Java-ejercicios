package dnd;

/**
 * Main
 */
public class Main {

    public static void main(String[] args) {
        Volador[] escuadron = {new Mago(), new Dragon(), new Grifo()};

        for(Volador v : escuadron){
            v.volar(10);
        }

        static int valorTotal(Comerciable[] cosas){
            int acumulador = 0;
            for (Comerciable c : cosas){
                acumulador += c.getPrecio();

            } 
            return acumulador;
        }

    }
}
