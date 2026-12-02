package dnd;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;

/**
 * Main
 */

public class Main10 {

    public static void main(String[] args) {
        List<Personaje> grupo = new LinkedList<>();

        Personaje guerrero = new Guerrero("Thorin", 100, 5, 15);
        Personaje mago = new Mago("Gandalf");
        Personaje picaro = new Picaro("Garrett", 70, 4);
        Personaje clerigo = new Clerigo();

        grupo.add(guerrero);
        grupo.add(mago);
        grupo.add(picaro);
        grupo.add(clerigo);

        Map<String, Monstruo> bestiario = new HashMap<>();
        Monstruo goblien = new Goblin();
        bestiario.put("Goblin", goblien);
        bestiario.put("Goblin", goblien);
        int tamano = bestiario.size();
        System.out.println(tamano); // para mi imprime 1

        System.out.println(bestiario.keySet()); // solo devuelve goblin

        List<Monstruo> monstruos = new LinkedList<>();

        monstruos.add(new Esqueleto());
        monstruos.add(new Zombi());
        monstruos.add(new Vampiro());
        monstruos.add(new Goblin());
        monstruos.add(new Dragon());

        // es una linked list! esto no sirve:
        // for (Monstruo monstruo : monstruos) {
        // if (monstruo instanceof NoMuerto) {
        // monstruos.remove(monstruo);
        //
        // }
        //
        // }

        Iterator<Monstruo> it = monstruos.iterator();
        while (it.hasNext()) {
            Monstruo monstruo = it.next();
            if (monstruo instanceof NoMuerto) {
                it.remove();
            }

        }
    }

    // 1. ¿Por qué `List<X> l = new ArrayList<>()` y no `ArrayList<X> l`? →
    // usas l con una interfaz concreta y creas con clase concreta, asi el resto de
    // codigo trabaja contra list.
    // aca tenes polimorfismo en el sentido de que programas contra el contrado de
    // la variable l
    // es decir la interfaz de List
    //
    // sin importar la implementacion concreta, en este caso el arrayList;
    //
    // 2. ¿Cuándo `List`, cuándo `Set` y cuándo `Map`? ¿`Map` es una `Collection`? →
    // map no es una collection! guarda pares y no elementos sueltos, no encaja en
    // esa interfaz.
    //
    // list -> objetos ordenados, acceso por posicion
    // set -> sin repetir
    //
    // 3. ¿Por qué falla el for-each al borrar y el `Iterator` no?
    // porque el for each no conoce la posicion usa un iteratos por abajo, si removes algo, no le avisa al iterador y en la siguiente iteracion, no funciona 
    //
    // 4. **Genéricos (40)**: ¿qué significa `<T extends Combatiente>`? ¿Por qué una
    // `List<Guerrero>` no es una `List<Personaje>`?
    // T es cualquier tipo que sea combatiente o hijo de el, podes llamar a los metodos de combatiente
    //
    // 5. `Comparable` contra `Comparator`: ¿qué devuelve `compareTo`? →
    //
    // 6. **Búsqueda (42)**: ¿qué requisito tiene la búsqueda binaria y por qué es
    // O(log n)? → [Búsqueda
    // binaria](apuntes/07-colecciones.md#búsqueda-binaria-olog-n)
}
