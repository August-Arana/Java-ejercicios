package dnd;

/**
 * Main
 */
public class Main6 {

    public static void main(String[] args) {
        Guerrero Thorin = new Guerrero("Thorin", 14);
        Personaje p = new Mago("Raistlin");
        // Personaje p declara la referencia, crea el "control remoto"
        // new mago reserva espacio de memoria en el heap y ejecuta el constructuor del mago. el objeto es un mago real y lo sera por siempre
        // el = hace la atadura, es vaida porque mago es un personaje.
        Picaro Frodo = new Picaro("Frodo", 20, 1);
        Guerrero Aragorn = new Guerrero("Arangorn", 16);
        Personaje[] grupo = new Personaje[] { Thorin, p, Frodo, Aragorn };
        for (Personaje pe : grupo) {
            pe.atacar();
        // Compilacion decide:
        // - tipo estatico de la referecia. 
        // si pe.atacar es legal, el compilador mira si la clase Personaje tiene un metodo atacar
        // si fuera p.lanzarHechizo(), ese metodo solo es de los magos, entonces no compila, aunque sea un mago (estas queriendo apretar un boton que no esta en tu conttrol remoto base)
        // En ejecucion:
        // cual implementacion atacar() se ejecuta realmente
        // aca la jvm mira el objeto que es apuntado y ejecuta su metodo, no el generico del control remoto.
        // dynamic binding:
        // en ejecucion, que metodo sobreescrito se ejecuta segun la reformulacion de "dynamic binding" -->
        // dynamic binding: el metodo sobreescrito se ejecuta, es lo que hace funcionar al polimorfismo.
        // fallo de casteo: es cuando haces un cast explicito hacia abajo, como (guerrero p) y el objeto real no es de ese tipo
        //  ahi la jvm comprueba tipo real en ejecucion, pero verifica si el objeto es compatible con el cast, no elige metodos
        // ambos usan el objeto real en ejecucion.
        //
        // lo que se decide dinamicamente es que implementacion de un metodo sobreescrito se ejecuta, segun la clase real del objeto.
        }
    }
//- 📜 En una de tus notas, "dynamic binding" aparece asociado a fallos de casteo. Reformulalo: ¿qué es lo que realmente se decide dinámicamente?
// esto no lo se!

}
