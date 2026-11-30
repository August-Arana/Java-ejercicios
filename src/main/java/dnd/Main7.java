package dnd;

/**
 * Main
 */
public class Main7 {

    static int valorTotal(Comerciable[] cosas) {
        int acumulador = 0;
        for (Comerciable c : cosas) {
            acumulador += c.getPrecio();

        }
        return acumulador;
    }

    public static void main(String[] args) {
        Volador[] escuadron = { new Mago(), new Dragon(), new Grifo() };

        for (Volador v : escuadron) {
            v.volar(10);
        }

        Comerciable[] items = { new Grifo(), new PocionDeVuelo() };

        int total = valorTotal(items);

        System.out.println("El valor total de los items a comprar es: " + total);

    }
}
