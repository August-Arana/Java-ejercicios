# Colecciones, genéricos aplicados, Comparable y Comparator

> **De dónde sale esto**
> - Materia 07: *Colecciones y jerarquía de colecciones*, *Colecciones paramétricas. Programación paramétrica*, *Interfaces Comparable y Comparator*
> - Curso objetos Java, M4/08: *Revisando conceptos: colecciones*
> - Curso Java Parte 2, M3: *Introducción a los arreglos*, *Colecciones en Java*, *Algoritmos de ordenamiento*, *Algoritmos de búsqueda*
>
> **Antes leé**: `00-igualdad-y-composicion.md`. Sin `equals()` y `hashCode()` no se entiende la mitad de este apunte.
> Ejercicios: **Acto X** de la guía de D&D.

---

## Repaso: el problema de los arreglos

Ya usaste arreglos (`Personaje[] grupo`). Lo que hay que tener claro:

- **Un arreglo en Java es un objeto**: se crea con `new` y la variable guarda una referencia.
- Tiene **tamaño fijo**: `new Item[10]` son 10 lugares para siempre. Si se llena, hay que crear otro más grande y copiar todo a mano.
- Tiene **un solo tipo**: en un `Item[]` solo entran `Item` (y sus hijas).
- Los índices van de `0` a `length - 1`. Fuera de eso, `ArrayIndexOutOfBoundsException`.
- Al crearlo, cada posición tiene un **valor por defecto**: `0` para `int`, `false` para `boolean`, `0.0` para `float` y **`null` para objetos**. Por eso `items[3].getNombre()` en un arreglo recién creado tira `NullPointerException`.

```java
int[] numeros = new int[5];       // [0, 0, 0, 0, 0]
Item[] items = new Item[3];       // [null, null, null]
numeros.length;                   // 5 (es un atributo, sin parentesis)
```

Las **colecciones** son la evolución de los arreglos: **crecen solas** a medida que agregás elementos, y no hace falta decir de antemano cuántos vas a guardar.

---

## El Java Collections Framework

Las colecciones viven en el paquete **`java.util`**. El conjunto se llama **Java Collections Framework** y está armado con **interfaces** (qué se puede hacer) e **implementaciones de referencia** (clases concretas que dicen cómo).

Hay **dos jerarquías**: las **colecciones** y los **mapas**.

```
            <<interface>> Collection                      <<interface>> Map
             /                    \                        /              \
  <<interface>> List       <<interface>> Set          HashMap     <<interface>> SortedMap
   /      |       \           /           \                                 |
ArrayList LinkedList Vector  HashSet  <<interface>> SortedSet             TreeMap
                                            |
                                         TreeSet
```

> **Map NO es una Collection.** Son dos jerarquías separadas. Es una pregunta trampa común.

### Collection: la bolsa

`Collection` es una simple **bolsa de elementos**, sin ningún orden en particular. Operaciones básicas:

| Método | Qué hace |
|---|---|
| `add(e)` | Agrega un elemento. |
| `remove(e)` | Saca un elemento (lo busca con `equals()`). |
| `contains(e)` | ¿Está? (también con `equals()`). |
| `size()` | **Cantidad de elementos** (no la "capacidad"). |
| `isEmpty()` | ¿Está vacía? |
| `clear()` | Vacía la colección. |
| `iterator()` | Devuelve un iterador para recorrerla. |

### List: elementos en fila, con posición

`List` es una `Collection` que guarda los elementos **de manera contigua**, como un arreglo: cada uno tiene una **posición** (índice, desde 0). Admite **repetidos** y admite `null`. Además de lo de `Collection`, agrega:

| Método | Qué hace |
|---|---|
| `add(int pos, e)` | Agrega en una posición, corriendo los demás. |
| `get(int pos)` | Devuelve el elemento de esa posición. |
| `set(int pos, e)` | Reemplaza el elemento de esa posición. |
| `remove(int pos)` | Saca el elemento de esa posición. |
| `indexOf(e)` | Posición de un elemento (con `equals()`), o `-1`. |

Implementaciones:
- **`ArrayList`**: por dentro usa **un arreglo**, que agranda solo cuando se llena. Acceder por posición es rapidísimo. Insertar o sacar en el medio es más lento, porque hay que correr todos los elementos. **Es la que vas a usar el 90% de las veces.**
- **`LinkedList`**: por dentro usa **nodos enlazados** (cada elemento apunta al siguiente). Insertar o sacar es barato, pero para llegar a la posición 500 tiene que recorrer 500 nodos.
- **`Vector`**: igual que `ArrayList` (también usa un arreglo), pero está preparada para **varios hilos accediendo a la vez** (sincronizada). Es más lenta y bastante vieja.

### Set: el conjunto

`Set` es una `Collection` que respeta la idea matemática de **conjunto**:
- **No admite repetidos.** "Repetido" se decide con **`equals()` y `hashCode()`**. Si agregás algo que ya está, `add()` devuelve `false` y no lo agrega.
- **No tiene posiciones**: no hay `get(i)`. Los elementos no están "en fila".

Implementaciones:
- **`HashSet`**: usa una **tabla de hash** (los cajones del apunte anterior). Es rapidísimo para agregar y para preguntar `contains()`. **No garantiza ningún orden** al recorrerlo.
- **`SortedSet`** es una sub-interfaz de `Set` que **mantiene los elementos ordenados**. Su implementación es **`TreeSet`**, que usa un **árbol**. Para ordenar necesita saber comparar los elementos: con `Comparable` o con un `Comparator` (ver más abajo).

> Bonus que no está en los apuntes pero te va a servir: **`LinkedHashSet`** es un `HashSet` que **recuerda el orden de inserción**.

### Map: pares clave → valor

Un `Map` guarda **tuplas** (pares **clave-valor**). Pensalo como un diccionario: buscás por la palabra (clave) y obtenés la definición (valor).
- **Las claves no se repiten**: el conjunto de claves es un `Set`. Si hacés `put` con una clave que ya existe, **se pisa el valor anterior**.
- **Cada clave tiene un solo valor.** Los valores sí se pueden repetir.

| Método | Qué hace |
|---|---|
| `put(clave, valor)` | Asocia el valor a la clave (y pisa el anterior, si había). |
| `get(clave)` | Devuelve el valor de esa clave, o **`null`** si no está. |
| `containsKey(clave)` | ¿Existe esa clave? |
| `remove(clave)` | Saca el par. |
| `size()` / `clear()` | Cantidad de pares / vaciar. |
| `keySet()` | Un **`Set`** con todas las claves. |
| `values()` | Una **`Collection`** con todos los valores. |
| `entrySet()` | Un `Set` de pares (`Map.Entry`), para recorrer clave y valor juntos. |

Implementaciones:
- **`HashMap`**: tabla de hash. Es la más común. **No garantiza orden.**
- **`SortedMap`** es una sub-interfaz que mantiene las **claves ordenadas**. Su implementación es **`TreeMap`** (árbol).

```java
Map<String, Integer> oroPorJugador = new HashMap<>();
oroPorJugador.put("Thorin", 50);
oroPorJugador.put("Raistlin", 120);
oroPorJugador.put("Thorin", 80);          // pisa el 50

oroPorJugador.get("Thorin");              // 80
oroPorJugador.get("Gandalf");             // null (no existe)
oroPorJugador.size();                     // 2

for (String jugador : oroPorJugador.keySet()) {
    System.out.println(jugador + " tiene " + oroPorJugador.get(jugador));
}
```

> **La clave del Map usa `hashCode()` y `equals()`.** Si usás como clave un objeto tuyo sin `hashCode()`, después **no lo encontrás** con otro objeto igual:
> ```java
> Map<Equipo, String> goleadores = new HashMap<>();
> goleadores.put(new Equipo("Parana", "Patronato"), "Tarragona");
> goleadores.get(new Equipo("Parana", "Patronato"));  // null !!! (sin hashCode)
> ```

### ¿Cuál uso?

| Necesito... | Uso |
|---|---|
| Una lista en orden, con repetidos, acceso por posición | `ArrayList` |
| Que no haya repetidos, y el orden no me importa | `HashSet` |
| Que no haya repetidos, y siempre ordenado | `TreeSet` |
| Buscar algo por una clave (un nombre, un id) | `HashMap` |
| Buscar por clave y recorrer las claves ordenadas | `TreeMap` |

---

## Programar contra la interfaz

Esto es el **principio de diseño 2** (programar contra una interfaz) aplicado a colecciones, y la cátedra lo remarca mucho:

```java
List<Item> items = new ArrayList<>();       // BIEN: a la izquierda, la interfaz
ArrayList<Item> items = new ArrayList<>();  // EVITAR
```

¿Por qué? Si mañana encontrás un problema en `ArrayList` y querés pasar a `LinkedList`, cambiás **una sola palabra** (la de la derecha) y todo el resto del código sigue compilando. Si declaraste `ArrayList` y usaste algún método que solo existe en `ArrayList`, quedaste **acoplado** a esa implementación.

Lo mismo para parámetros y retornos:

```java
public void equipar(List<Item> items) { ... }   // acepta ArrayList, LinkedList, etc.
public Set<Monstruo> getBestiario() { ... }     // el que llama no sabe que es un HashSet
```

Esto es lo que logra el framework: **bajo acoplamiento**. Collection, List y Set son **contratos**. `ArrayList` y `HashSet` son **una** forma de cumplirlos. Incluso podrías inventar tu propia colección: el curso propone una lista circular, `Circulo implements Collection`. Si cumple el contrato, se puede usar en cualquier lugar donde se espere una `Collection`.

> **¿Quién garantiza que un Set no tenga repetidos?** La interfaz `Set` no puede: es una interfaz, sus métodos no tienen código. Lo garantiza **la implementación** (`HashSet`, `TreeSet`). La interfaz define el contrato y la clase lo cumple.

---

## Colecciones paramétricas: por qué existe `<T>`

### Antes de los genéricos (Java 1.4 y anteriores)

Las colecciones trabajaban con `Object`: `add(Object o)` y `Object get(int i)`. Como todo es un `Object`, podías **mezclar** cualquier cosa, y al sacar algo **tenías que castear**:

```java
List bienes = new ArrayList();      // sin <T>: "raw type"
bienes.add(new Auto());
bienes.add(new Computadora());
bienes.add(new Camion());

Auto a = (Auto) bienes.get(0);       // casteo obligatorio

for (int i = 0; i < bienes.size(); i++) {
    Bien b = (Bien) bienes.get(i);
    if (b instanceof Camion) {       // pregunto antes de castear...
        ((Camion) b).cargar();
    }
}

Auto x = (Auto) bienes.get(1);       // COMPILA, pero ClassCastException en ejecucion
```

El error recién aparece **cuando el programa corre**. Es tu `CofreViejo` del Ejercicio 25.

### Con genéricos (Java 1.5 en adelante)

```java
List<Camion> camiones = new ArrayList<Camion>();
List<Camion> camiones = new ArrayList<>();        // Java 1.7+: el <> "diamante" infiere el tipo

camiones.add(new Camion());
camiones.add(new Auto());       // NO COMPILA: es una lista de camiones

camiones.get(0).cargar();       // get() devuelve Camion: sin casteo
```

Con `List<Camion>`, los métodos pasan a ser `add(Camion c)`, `Camion get(int i)` e `Iterator<Camion> iterator()`.

**Ventajas:**
- **En compilación**: el compilador chequea los tipos. El error aparece **antes** de ejecutar.
- **En ejecución**: no hay casteos, así que no hay `ClassCastException`.

### Colecciones y primitivos: las clases "wrapper"

Las colecciones **solo guardan objetos** (tipos referencia). No existe `List<int>`. Para los primitivos se usan sus **clases envoltorio**:

| Primitivo | Wrapper |
|---|---|
| `int` | `Integer` |
| `double` | `Double` |
| `boolean` | `Boolean` |
| `char` | `Character` |
| `long`, `float`, `byte`, `short` | `Long`, `Float`, `Byte`, `Short` |

Java convierte solo de uno a otro (**autoboxing** y **unboxing**):

```java
List<Integer> tiradas = new ArrayList<>();
tiradas.add(17);              // autoboxing: int -> Integer
int primera = tiradas.get(0); // unboxing: Integer -> int
```

> 💀 **Trampa clásica**: en una `List<Integer>`, `tiradas.remove(1)` llama a `remove(int pos)` y saca **el de la posición 1**, no el número 1. Para sacar el número 1: `tiradas.remove(Integer.valueOf(1))`. Es sobrecarga resuelta en compilación, otra vez.

> 💀 Y como `Integer` es un objeto, **no compares dos `Integer` con `==`**: compará con `equals()`, igual que con los `String`.

---

## Recorrer colecciones

### Con índice (solo listas)

```java
for (int i = 0; i < items.size(); i++) {
    System.out.println(items.get(i));
}
```

Solo sirve para `List`, porque un `Set` no tiene `get(i)`.

### Con Iterator (cualquier Collection)

```java
Iterator<Item> it = mochila.iterator();
while (it.hasNext()) {
    Item item = it.next();
    System.out.println(item);
}
```

- `hasNext()`: ¿quedan elementos?
- `next()`: dame el siguiente.
- `remove()`: saca **el último que devolvió `next()`**.

**Iterator es un patrón de diseño**: sirve para recorrer los elementos de una colección **sin conocer cómo está armada por dentro** (arreglo, nodos, árbol, tabla de hash: da igual). Garantiza que se recorren **todos** los elementos una vez, pero **no** garantiza el orden (en un `HashSet`, el orden puede ser cualquiera).

### For-each (Java 1.5+)

```java
// Se lee: "por cada Item item en la mochila..."
for (Item item : mochila) {
    System.out.println(item);
}
```

Es lo más cómodo, y por dentro usa un `Iterator`. Sirve para colecciones y para arreglos. Para un `Map`, recorrés `keySet()`, `values()` o `entrySet()`.

### 💀 No modifiques la colección mientras la recorrés con for-each

```java
for (Monstruo m : horda) {
    if (!m.estaVivo()) {
        horda.remove(m);      // ConcurrentModificationException !!!
    }
}
```

El for-each usa un iterador por dentro, y el iterador detecta que alguien cambió la colección "por afuera". La solución es usar el `remove()` **del iterador**:

```java
Iterator<Monstruo> it = horda.iterator();
while (it.hasNext()) {
    if (!it.next().estaVivo()) {
        it.remove();          // OK
    }
}
```

---

## Genéricos: más allá del Balde

En tus notas ya tenés `Balde<T>`: una clase con un **parámetro de tipo** que se decide al usarla. Repaso rápido: **"Generics consiste en diferir la pregunta '¿de qué tipo es este objeto?'"**. La `T` es una convención (por *Type*), pero puede ser cualquier letra. `E` (element), `K` (key) y `V` (value) también son comunes.

### Tipos acotados: `<T extends Algo>`

A veces la clase genérica necesita **llamar métodos** sobre su contenido. Con una `T` libre no puede, porque `T` podría ser cualquier cosa y el compilador solo sabe que es un `Object`. Le ponemos un **límite**:

```java
public class Cofre<T extends Comerciable> {   // T: cualquier cosa que ES UN Comerciable
    private T contenido;

    public int valor() {
        return contenido.getPrecio();   // compila: seguro que T tiene getPrecio()
    }
}

Cofre<PocionDeVuelo> c1 = new Cofre<>();   // OK, PocionDeVuelo implements Comerciable
Cofre<Grifo> c2 = new Cofre<>();           // OK
Cofre<Arma> c3 = new Cofre<>();            // NO COMPILA: Arma no es Comerciable
```

Ojo: en un genérico se usa `extends` **también para interfaces** (no `implements`). Es lo que pide el "extra" del Ejercicio 25 y el `Grupo<T extends Combatiente>` del Jefe Final.

### Métodos genéricos

Un método también puede tener su propio parámetro de tipo:

```java
public static <T> T primero(List<T> lista) {
    return lista.get(0);
}

String s = primero(nombres);   // T = String
Item i = primero(items);       // T = Item
```

### 💀 Una `List<Agua>` NO es una `List<Bebible>`

Aunque `Agua` **ES UN** `Bebible`, una lista de agua **no es** una lista de bebibles:

```java
List<Agua> aguas = new ArrayList<>();
List<Bebible> bebibles = aguas;     // NO COMPILA
```

¿Por qué? Si compilara, podrías hacer esto:

```java
bebibles.add(new Jugo());   // Jugo ES UN Bebible, asi que lo dejaria...
Agua a = aguas.get(0);      // ...y aca sacarias un JUGO de una lista de AGUA. Boom.
```

Ahora, en una `List<Bebible>` sí podés poner agua y jugo (los dos **son** bebibles):

```java
List<Bebible> bebibles = new ArrayList<>();
bebibles.add(new Agua());   // OK
bebibles.add(new Jugo());   // OK
```

### El comodín `?`

¿Y si quiero un método que reciba **una lista de cualquier tipo de bebible** (`List<Agua>`, `List<Jugo>`...)? Para eso existe el **comodín** `?`:

```java
public static void tomarTodo(List<? extends Bebible> bebidas) {
    for (Bebible b : bebidas) {    // LEER: sí, todo lo que sale es un Bebible
        b.tomar();
    }
    bebidas.add(new Agua());       // ESCRIBIR: NO COMPILA
}

tomarTodo(aguas);      // OK
tomarTodo(jugos);      // OK
```

`? extends Bebible` significa "**una lista de algún tipo que extiende de `Bebible`, no sé cuál**". Por eso:
- **Podés leer** como `Bebible`, porque sea lo que sea, es un `Bebible`.
- **No podés agregar** nada (salvo `null`): no sabés si es una lista de agua o de jugo, así que el compilador no te deja meter un `Agua` por las dudas de que sea de `Jugo`.

> Regla para recordar: **`? extends` sirve para LEER** (la colección te "produce" elementos). (Existe también `? super Tipo`, que sirve para escribir, pero no está en los apuntes.)

### Type erasure

Todos los chequeos de genéricos ocurren **en compilación**. Cuando el programa corre, los `<T>` **ya no existen**: en el bytecode, una `List<Camion>` es una `List` a secas. Esto se llama **type erasure** (borrado de tipos). Por eso no se puede hacer `new T()` ni preguntar `instanceof List<Camion>`.

---

## Comparable y Comparator: ordenar

Con `equals()` sabemos si dos objetos son **iguales**. Ahora necesitamos saber si uno es **menor o mayor** que otro, para poder **ordenar**.

### Comparable: el orden natural

Una clase que implementa **`Comparable<T>`** define su **orden natural**: la forma "obvia" en que se ordenan sus objetos. Te obliga a implementar:

```java
public int compareTo(T otro)
```

El resultado es:
- **Negativo** (< 0): `this` es **menor** que `otro`.
- **Cero**: son **iguales** en orden.
- **Positivo** (> 0): `this` es **mayor** que `otro`.

No importa *cuánto* negativo o positivo: solo importa el signo.

```java
public class Libro implements Comparable<Libro> {
    private String titulo;
    private double puntaje;
    private int anioPublicacion;

    // Orden natural: por año de publicacion
    @Override
    public int compareTo(Libro otro) {
        return Integer.compare(this.anioPublicacion, otro.anioPublicacion);
    }
}
```

```java
List<Libro> libros = new ArrayList<>();
libros.add(new Libro("El Perfume", 8.3, 1985));
libros.add(new Libro("Cien años de soledad", 8.7, 1967));
libros.add(new Libro("Harry Potter", 8.4, 1997));

Collections.sort(libros);   // usa compareTo: 1967, 1985, 1997
```

`Collections` (con **s**) es una clase utilitaria con métodos estáticos para colecciones: `sort`, `max`, `min`, `reverse`, `shuffle`... No confundir con `Collection` (sin s), que es la interfaz.

**Las clases de Java ya traen su orden natural**: `String` (alfabético), `Integer` y `Double` (numérico). Por eso podés hacer `Collections.sort(listaDeStrings)` sin hacer nada.

> **Sobre restar**: el apunte hace `return this.anio - otro.anio;`. Funciona con números chicos, pero con números muy grandes la resta puede desbordar el `int` y dar el signo equivocado. Lo seguro es `Integer.compare(a, b)` y, para decimales, `Double.compare(a, b)`.

### Comparator: un criterio externo

¿Y si a veces quiero ordenar los libros por puntaje, y otras veces por título? El orden natural es **uno solo**. Para otros criterios, se usa un **`Comparator<T>`**: una clase **aparte** que sabe comparar dos objetos.

```java
public int compare(T o1, T o2)   // mismas reglas: negativo, cero o positivo
```

```java
public class ComparadorPorPuntaje implements Comparator<Libro> {
    @Override
    public int compare(Libro l1, Libro l2) {
        return Double.compare(l1.getPuntaje(), l2.getPuntaje());
    }
}

public class ComparadorPorTitulo implements Comparator<Libro> {
    @Override
    public int compare(Libro l1, Libro l2) {
        return l1.getTitulo().compareTo(l2.getTitulo());  // String ya sabe compararse
    }
}
```

```java
Collections.sort(libros, new ComparadorPorPuntaje());
Collections.sort(libros, new ComparadorPorTitulo());
```

| | Comparable | Comparator |
|---|---|---|
| Método | `compareTo(T otro)` | `compare(T o1, T o2)` |
| Dónde se implementa | **En la propia clase** (`Libro implements Comparable<Libro>`) | En **otra clase** |
| Cuántos criterios | **Uno**, el orden natural | **Todos los que quieras** |
| Hace falta tocar la clase | Sí | No (sirve hasta para clases que no son tuyas) |
| Uso | `Collections.sort(lista)` | `Collections.sort(lista, comparador)` |

> **¿Te suena?** Un `Comparator` es una **"forma de comparar"** intercambiable que se le pasa al algoritmo de ordenamiento, que la usa sin saber cuál es. **Es el patrón Strategy.**

### Clase interna anónima

Si el criterio lo necesitás una sola vez, no hace falta crear un archivo `.java` nuevo. Se puede implementar **"sobre la marcha"** con una **clase interna anónima** (una clase sin nombre, declarada en el mismo lugar donde se usa):

```java
Collections.sort(libros, new Comparator<Libro>() {
    @Override
    public int compare(Libro l1, Libro l2) {
        return l2.getAnioPublicacion() - l1.getAnioPublicacion();  // del mas nuevo al mas viejo
    }
});
```

`new Comparator<Libro>() { ... }` crea **una instancia de una clase sin nombre que implementa `Comparator<Libro>`**. Este mismo truco lo vas a ver todo el tiempo en Swing, con los listeners.

> En Java moderno esto se escribe más corto con una **lambda**: `libros.sort((l1, l2) -> Double.compare(l1.getPuntaje(), l2.getPuntaje()));`. Los apuntes de la materia usan la clase anónima. Para el final, sabé la anónima y entendé que la lambda es lo mismo, más corto.

### 💀 TreeSet, TreeMap y compareTo

`TreeSet` y `TreeMap` **no usan `equals()` para detectar repetidos: usan `compareTo()` (o el `Comparator`)**. Si dos objetos dan `compareTo() == 0`, para el `TreeSet` **son el mismo**, y el segundo **no entra**.

```java
Set<Libro> biblioteca = new TreeSet<>();      // ordena por año (orden natural)
biblioteca.add(new Libro("Libro A", 7.0, 1990));
biblioteca.add(new Libro("Libro B", 9.0, 1990));   // mismo año -> compareTo da 0
biblioteca.size();   // 1 !!! el Libro B se perdio
```

Por eso conviene que el orden natural sea **consistente con `equals()`**: que `compareTo()` dé 0 solo cuando `equals()` da `true`. Si dos libros pueden tener el mismo año, desempatá por otro atributo (el título, por ejemplo).

---

## Algoritmos de búsqueda y ordenamiento (Curso Parte 2)

`Collections.sort()` ya ordena por vos, pero el curso explica qué hay "detrás de escena". Lo básico:

### Notación O (orden de complejidad)

Mide **cómo crece el trabajo** cuando crece la cantidad de datos (n):
- **O(n)**: lineal. El doble de datos, el doble de trabajo.
- **O(n²)**: cuadrático. El doble de datos, **cuatro veces** el trabajo. Aparece con dos `for` anidados.
- **O(log n)**: logarítmico. El doble de datos, **un paso más**. Muy eficiente.
- **O(n log n)**: lo que logran los buenos algoritmos de ordenamiento.

### Búsqueda lineal: O(n)

Recorro uno por uno hasta encontrarlo. Funciona aunque los datos estén **desordenados**. Devuelve la posición, o **-1** si no está (por convención).

```java
public static int busquedaLineal(int buscado, int[] valores) {
    for (int i = 0; i < valores.length; i++) {
        if (valores[i] == buscado) {
            return i;
        }
    }
    return -1;
}
```

### Búsqueda binaria: O(log n)

**Solo funciona si los datos están ordenados.** Miro el elemento del medio: si es el buscado, listo. Si el buscado es menor, descarto la mitad derecha; si es mayor, descarto la izquierda. Repito. Es como buscar una palabra en un diccionario de papel.

```java
public static int busquedaBinaria(int buscado, int[] ordenados) {
    int izquierda = 0;
    int derecha = ordenados.length - 1;
    while (izquierda <= derecha) {
        int medio = izquierda + (derecha - izquierda) / 2;
        if (ordenados[medio] == buscado) {
            return medio;
        }
        if (ordenados[medio] < buscado) {
            izquierda = medio + 1;     // descarto la mitad izquierda
        } else {
            derecha = medio - 1;       // descarto la mitad derecha
        }
    }
    return -1;
}
```

Con 1.000.000 de elementos, la lineal puede hacer un millón de comparaciones y la binaria hace como mucho unas 20.

### Ordenamiento: burbuja (Bubble Sort), O(n²)

Recorro comparando **de a pares vecinos**. Si están al revés, los intercambio. En cada pasada, el mayor "burbujea" hasta el final, así que la siguiente pasada puede ignorar el último elemento.

```java
int[] valores = {321, 43, 12, 56, 76};
for (int pasada = 0; pasada < valores.length - 1; pasada++) {
    for (int i = 0; i < valores.length - pasada - 1; i++) {
        if (valores[i] > valores[i + 1]) {
            int aux = valores[i];          // intercambio usando una variable auxiliar
            valores[i] = valores[i + 1];
            valores[i + 1] = aux;
        }
    }
}
```

### Ordenamiento por inserción (Insertion Sort), O(n²)

Como ordenar las cartas en la mano: tomo cada elemento y lo **inserto** en su lugar dentro de la parte que ya está ordenada, corriendo los mayores un lugar. Si los datos ya están casi ordenados, es muy rápido (cerca de O(n)).

```java
int[] valores = {43, 12, 56, 321, 24};
for (int i = 1; i < valores.length; i++) {
    int actual = valores[i];
    int j = i - 1;
    while (j >= 0 && valores[j] > actual) {
        valores[j + 1] = valores[j];   // corro el mayor un lugar a la derecha
        j--;
    }
    valores[j + 1] = actual;           // inserto en el hueco
}
```

### Terminología

- **In-place** (interno): ordena sin usar espacio extra. **Not-in-place** (externo): necesita espacio auxiliar.
- **Estable**: si dos elementos son "iguales" para el criterio, **mantienen el orden relativo que tenían**. Importa cuando ordenás objetos: si tenía la lista ordenada por nombre y la ordeno por apellido con un algoritmo estable, los que tienen el mismo apellido **siguen ordenados por nombre**. Bubble e Insertion son estables. (`Collections.sort()` también es estable.)
- Otros, más eficientes, que solo hay que conocer de nombre: **ShellSort** (mejora de inserción), **MergeSort** (divide y reinarás, estable, O(n log n)) y **QuickSort** (divide y reinarás con un pivote; O(n log n) en promedio, O(n²) en el peor caso).

---

## Lo que te pueden preguntar en el final

- ¿Qué ventajas tienen las colecciones sobre los arreglos?
- Dibujá la jerarquía del Collections Framework. ¿`Map` es una `Collection`?
- Diferencias entre `List`, `Set` y `Map`. ¿Cuándo usás cada uno?
- `ArrayList` contra `LinkedList`: ¿cómo están hechas por dentro? ¿Cuándo conviene cada una?
- `HashSet` contra `TreeSet`.
- ¿Por qué se declara `List<X> l = new ArrayList<>()` y no `ArrayList<X>`?
- ¿Qué problema resuelven las colecciones paramétricas? ¿Qué pasaba antes?
- ¿Qué es el type erasure?
- ¿Qué es un `Iterator`? ¿Por qué es un patrón de diseño?
- `Comparable` contra `Comparator`. ¿Qué devuelve `compareTo`?
- ¿Qué tiene que ver `Comparator` con el patrón Strategy?
- ¿Qué es una clase interna anónima?
- ¿Por qué un `HashSet` o un `HashMap` necesitan `hashCode()`?
- Búsqueda lineal contra binaria. ¿Qué requisito tiene la binaria?
- ¿Qué es un ordenamiento estable?

---

## ⚠️ Ojo con los apuntes (tienen errores)

Esto es importante, porque algunos son errores de concepto, no de tipeo. Si en el oral te preguntan algo de esto, respondé lo correcto y, si querés, mencioná que el apunte lo dice distinto.

1. **Comodín `? extends`** (apunte de colecciones paramétricas). El apunte dice que con un `Balde<Bebible>` no compila `b.setContenido(new Agua())`, y que con `Balde<? extends Bebible>` sí. **Es al revés:**
   - `Balde<Bebible>` **acepta** `Agua` y `Jugo`, porque los dos **son** `Bebible`.
   - `Balde<? extends Bebible>` **no acepta** nada en el setter (salvo `null`). Solo sirve para **leer**.
   - Lo que el apunte quiso mostrar (y está bien) es que **una `List<Agua>` no se puede asignar a una variable `List<Bebible>`**, y que para eso existe el comodín.
   - En el Acto X lo vas a comprobar compilando.
2. **`Vector`** (apunte de jerarquía): dice "igual que el `LinkedList`". **No**: `Vector` es como `ArrayList` (usa un arreglo), pero sincronizada. El apunte de la Parte 2 lo dice bien.
3. **`Set` y `null`**: los apuntes dicen que un `Set` no admite nulos. `HashSet` **sí** admite un `null` (uno solo, porque no hay repetidos). `TreeSet` no, porque no puede comparar `null`. Lo mismo pasa con las claves de `HashMap` y `TreeMap`.
4. **`values()`**: el apunte de jerarquía dice que devuelve una `List`. Devuelve una **`Collection`** (el apunte de la Parte 2 lo dice bien).
5. **Versión de Java**: un apunte dice que las colecciones aparecieron en "Java 2 (Java 1.4)". Fueron en **Java 1.2** (que se llamó "Java 2").
6. **QuickSort** (apunte de ordenamiento): dice que es estable. **No lo es.** El mismo apunte también confunde estable con inestable en el ejemplo de nombre y apellido: para **conservar** el orden previo hace falta un algoritmo **estable**.
7. **`hashCode()`**: en el apunte de Comparable, el ejemplo vuelve a declarar `public boolean hashCode()`. Es **`int`**.
