# Ejercicios Java OOP: La Campaña de la Mazmorra

Guía de práctica para el final de Laboratorio I. Los Actos I a VII se basan en **"Otras notas, comparar.md"**. Desde el Acto VIII, cada acto tiene su propio apunte en la carpeta `apuntes/`: **leé el apunte antes de arrancar el acto**.

## Mapa de la campaña

| Acto | Tema | Apunte | Ejercicios |
|---|---|---|---|
| I a VII | Fundamentos: clases, relaciones, constructores, herencia, excepciones, static, abstractas, interfaces, genéricos | [`Otras notas, comparar.md`](Otras%20notas,%20comparar.md) | 1 a 25 |
| VIII | Igualdad e identidad · composición sobre herencia | [`apuntes/00-igualdad-y-composicion.md`](apuntes/00-igualdad-y-composicion.md) | 26 a 31 |
| 🐲 | Mini-jefe: combate por turnos en consola (Actos I a VIII) | | |
| IX | Patrones de diseño: Strategy, Template Method, State, Singleton | [`apuntes/05-patrones-de-diseno.md`](apuntes/05-patrones-de-diseno.md) | 32 a 36 |
| X | Colecciones · genéricos · `Comparable` y `Comparator` · búsqueda y ordenamiento | [`apuntes/07-colecciones.md`](apuntes/07-colecciones.md) | 37 a 42 |
| XI | Entrada/salida · serialización · librerías de E/S y de validación | [`apuntes/08-entrada-salida.md`](apuntes/08-entrada-salida.md) | 43 a 48 |
| XII | JDBC · DAO · diseño en capas · librería de base de datos | [`apuntes/09-jdbc-dao-capas.md`](apuntes/09-jdbc-dao-capas.md) | 49 a 53 |
| XIII | Swing: componentes, layouts, menús, diálogos, JTable | [`apuntes/10-swing.md`](apuntes/10-swing.md) | 54 a 59 |
| XIV | Eventos · arquitectura de una aplicación Swing · reutilización · CRUD completo | [`apuntes/11-eventos-y-arquitectura-swing.md`](apuntes/11-eventos-y-arquitectura-swing.md) | 60 a 65 |
| XV | Threads | [`apuntes/12-threads.md`](apuntes/12-threads.md) | 66 a 71 |
| 🐉 | Jefe Final: *La Crónica del Dragón*, que integra toda la materia | todos | 4 etapas + defensa |

Los apuntes están numerados según la **carpeta de la materia** de donde salen. Ojo: en la materia, los nombres de las carpetas 09 a 12 no coinciden con su contenido (la 09 es base de datos, la 10 es Swing, la 11 es eventos y arquitectura Swing, y la 12 es threads).

## 🧭 Ruta para el final (TP integrador + defensa)

**La prioridad es tu TP y su defensa.** Por eso, desde el Ejercicio 25, cada ejercicio está dividido en dos partes:

- **⭐ Fundamental (no saltear)**: lo mínimo de cada ejercicio, que siempre cierra con una **📜 pregunta corta** de teoría (como las del oral). En los ejercicios que **solo aportan teoría**, el fundamental es leer la sección del apunte y responder la pregunta: unos 10 minutos.
- **➕ Extras (para reforzar)**: todo lo demás. Hacelos solo si te sobra tiempo, o después del final.
- **🎯 Pieza del TP**: los ejercicios y actos que construyen partes que tu TP necesita (validación, DAO, capas, pantallas, CRUD). **Si querés ahorrar tiempo, hacelos directamente con las entidades de tu TP** en vez de las de D&D.

| Semana | Actos | Foco |
|---|---|---|
| 1 | Terminar el 25 · VIII · IX · X · XI | Fundamentales: teoría para la defensa (igualdad, composición, patrones, colecciones) y el `Validador` 🎯 |
| 2 | XII · XIII · XIV · XV | Fundamentales: las piezas del TP 🎯 (DAO, capas, pantallas, CRUD). Usá el Ejercicio 65 como checklist del TP |
| Antes del final | 🐉 Defensa oral | Las 12 preguntas del [Jefe Final](#-la-defensa-oral-fundamental-aplicada-a-tu-tp), aplicadas a tu TP |

El Mini-jefe y la construcción del Jefe Final son **➕ extras**: tu TP cumple ese papel.

## Cómo usar esta guía

- Hacé los ejercicios **en orden**: cada acto reutiliza clases del anterior. Armá un proyecto Java por acto, o uno solo con paquetes (`acto1`, `acto2`, ...).
- 🎲 **Predecí antes de ejecutar**: cuando un ejercicio te pide adivinar la salida o si compila, escribí tu respuesta en un comentario **antes** de correrlo. Ahí está el aprendizaje.
- 💀 **Trampa**: hay ejercicios con código que no compila o falla a propósito. El objetivo es explicar *por qué*.
- 📜 **Pregunta teórica**: respondé en 2-3 líneas con tus palabras, como si fuera el oral del final.
- Al final de cada acto hay un **checkpoint** con lo que tendrías que poder explicar sin mirar tus notas.
- 📖 **Links al apunte**: debajo de cada acto y de cada ejercicio hay links a la sección exacta del apunte que explica ese tema. Si no sabés cómo seguir, volvé ahí.
- 🔍 Algunos ejercicios te piden **verificar un error de los PDFs de la cátedra**. Cada apunte tiene al final una sección "Ojo con el apunte" con la lista.

---

## ACTO I: Creación de personajes
*Clases, objetos, instancias, encapsulamiento y ocultamiento de información.*
📖 **Apunte**: tu resumen, [`Otras notas, comparar.md`](Otras%20notas,%20comparar.md#clases-objetos-e-instancias-estado-y-comportamiento)

### Ejercicio 1: Tu primer aventurero
📖 [Clases, objetos e instancias](Otras%20notas,%20comparar.md#clases-objetos-e-instancias-estado-y-comportamiento) · [Apunte 00: igualdad e identidad](apuntes/00-igualdad-y-composicion.md#igualdad-e-identidad)
Creá la clase `Aventurero` con nombre, raza, nivel y puntos de vida (`hp`).
- En un `main`, instanciá tres aventureros distintos.
- Instanciá **dos** aventureros con exactamente los mismos datos (`"Thorin", "Enano", 5, 40`).
- 🎲 Predecí y después comprobá: ¿qué devuelve `a1 == a2`? ¿Y `a1.equals(a2)`?
- 📜 Explicá la diferencia entre objetos **iguales** e **idénticos** usando a estos dos Thorins.

Hecho

### Ejercicio 2: Los puntos de vida no se tocan
📖 [Encapsulamiento](Otras%20notas,%20comparar.md#encapsulamiento) · [Ocultamiento de la información](Otras%20notas,%20comparar.md#ocultamiento-de-la-informacion)
Hacé privados todos los atributos de `Aventurero`.
- No hagas `setHp(int)`. En su lugar, creá `recibirDanio(int cantidad)` y `curar(int cantidad)`.
- Reglas: el HP nunca baja de 0 ni supera `hpMaximo`. Si llega a 0, `estaVivo()` devuelve `false`.
- 📜 ¿Por qué `recibirDanio` es mejor que un `setHp` público? Relacionalo con **encapsulamiento** y **ocultamiento de información**.

Hecho

### Ejercicio 3: El modificador oculto
📖 [Ocultamiento de la información](Otras%20notas,%20comparar.md#ocultamiento-de-la-informacion)
Agregá el atributo `fuerza` (un valor entre 1 y 20) y el método `getModificadorFuerza()`.
- En D&D el modificador se calcula como `(fuerza - 10) / 2`, redondeado hacia abajo.
- **Primera versión**: guardás `fuerza` y calculás el modificador cada vez que te lo piden.
- **Segunda versión**: guardás directamente el modificador ya calculado en un atributo.
- El `main` que usa `getModificadorFuerza()` **no debe cambiar** entre las dos versiones.
- 📜 Esto es el ejemplo de la "edad" de tus notas. ¿Qué es lo que queda oculto? ¿Qué gana quien usa la clase?

Hecho

### Ejercicio 4: Modelar según el contexto
📖 [Proceso de abstracción](Otras%20notas,%20comparar.md#proceso-de-abstracción-encapsulamiento-y-ocultamiento-de-información)
Vas a modelar un `Dragon` en dos contextos distintos. Escribí solo los atributos y las firmas de los métodos, sin implementarlos.
- **Contexto A**: un simulador de combate.
- **Contexto B**: el sistema contable de un gremio de cazadores que vende partes de dragón.
- 📜 ¿Qué atributos u operaciones aparecen en un contexto y no en el otro? ¿Por qué tus notas dicen que el contexto es el factor más importante al abstraer?

Hecho

### Ejercicio 5: Cohesión rota 💀
📖 [Acoplamiento y cohesión](Otras%20notas,%20comparar.md#acoplamiento-y-cohesion)
Te heredan esta clase:

```java
public class Taberna {
    private List<String> clientes;
    private int oro;
    public void servirCerveza(String cliente) { ... }
    public void tirarDado20() { ... }
    public void calcularDanioDeEspada(int fuerza) { ... }
    public void imprimirMapaDeLaMazmorra() { ... }
    public void cobrar(String cliente, int monto) { ... }
}
```

- 📜 Identificá qué responsabilidades **no** le corresponden a una taberna.
- Rediseñala en varias clases cohesivas (`Taberna`, `Dado`, `Arma`, `Mapa`...).
- 📜 Explicá qué pasa con el **acoplamiento** si `Taberna` necesita tirar dados. ¿Puede ser cero?

> **Checkpoint Acto I**: clase vs objeto vs instancia · igual vs idéntico · encapsulamiento vs ocultamiento · modularidad · alta cohesión y bajo acoplamiento.

---

## ACTO II: El inventario
*Referencias, pasaje de parámetros y relaciones entre objetos.*
📖 **Apunte**: tu resumen, [`Otras notas, comparar.md`](Otras%20notas,%20comparar.md#relaciones-entre-objetos)

### Ejercicio 6: Los controles remotos 🎲
📖 [Referencias](Otras%20notas,%20comparar.md#referencias-pase-de-argumentos-en-java)
Creá `Arma` con nombre y `danio`, con getter y setter de `danio`. Predecí la salida y después comprobala:

```java
Arma espada = new Arma("Espada larga", 8);
Arma otra = espada;
otra.setDanio(12);
System.out.println(espada.getDanio());   // ¿?

otra = new Arma("Daga", 4);
System.out.println(espada.getNombre());  // ¿?
```

- Dibujá en papel las variables y las flechas hacia los objetos en cada paso.

### Ejercicio 7: El hechizo de mejora 🎲
📖 [Pasaje de parámetros](Otras%20notas,%20comparar.md#pasaje-de-parametros)
Escribí en una clase `Herrero` estos tres métodos:

```java
public void mejorarNumero(int danio)   { danio = danio + 5; }
public void mejorarArma(Arma a)        { a.setDanio(a.getDanio() + 5); }
public void reemplazarArma(Arma a)     { a = new Arma("Martillo de guerra", 20); }
```

- Llamá a cada método y después imprimí el valor original.
- 🎲 Predecí cuál de los tres modifica realmente lo que tenía el llamador.
- 📜 Usá este ejercicio para justificar la frase **"Java siempre pasa por valor; en los objetos pasa el valor de la referencia"**. El tercer método es la prueba clave: explicá por qué no reemplaza el arma.

### Ejercicio 8: Agregación: la mochila
📖 [Relaciones entre objetos](Otras%20notas,%20comparar.md#relaciones-entre-objetos) · [Relaciones en código Java](Otras%20notas,%20comparar.md#relaciones-en-codigo-java)
Un `Aventurero` **tiene una** `Mochila`, y la mochila contiene una lista de `Item`.
- La mochila se crea afuera y se le asigna al aventurero con `setMochila(...)`.
- Hacé que un aventurero muera y que **otro** aventurero recoja la misma mochila (el mismo objeto).
- 📜 ¿Por qué esto es agregación y no composición?

### Ejercicio 9: Composición: el familiar del mago
📖 [Relaciones en código Java](Otras%20notas,%20comparar.md#relaciones-en-codigo-java)
Un `Mago` es **dueño de** su `Familiar` (un cuervo, un gato...). El familiar no tiene sentido sin su mago.
- **Versión 1**: `private final Familiar familiar = new Familiar(...)` dentro de `Mago`, sin getter ni setter.
- **Versión 2 (purista)**: hacé que `Familiar` sea una **clase interna privada** de `Mago`.
- 💀 Desde un `main` en otra clase, intentá `new Familiar()` en ambas versiones. ¿En cuál compila y en cuál no?
- Exponé el comportamiento del familiar solo a través del mago, por ejemplo con `mago.enviarFamiliarAExplorar()`.

### Ejercicio 10: El gremio (cardinalidad y direccionalidad)
📖 [Relaciones entre objetos](Otras%20notas,%20comparar.md#relaciones-entre-objetos) · [UML](Otras%20notas,%20comparar.md#uml)
Modelá estas relaciones. Para cada una, indicá la cardinalidad, la direccionalidad y si es una asociación libre, una agregación o una composición:
1. Un `Gremio` tiene muchos `Aventurero`.
2. Un `Aventurero` pertenece a un solo gremio, y además necesitás saber a cuál.
3. Un `Aventurero` puede haber completado muchas `Mision`, y una misión puede haberla completado más de un aventurero.
4. Un `Dado` le da un número al `Aventurero` cuando ataca (solo colaboran).

- Implementá la relación 2 en las dos direcciones. 💀 Cuidá que agregar un aventurero al gremio deje **ambos lados** consistentes.
- Dibujá el diagrama UML con las flechas correctas (rombo vacío para agregación, rombo lleno para composición).

> **Checkpoint Acto II**: referencia vs objeto · por qué Java no pasa por referencia · agregación vs composición en código · clase interna · cardinalidad y direccionalidad.

---

## ACTO III: La forja de personajes
*Constructores, sobrecarga y firma de métodos.*
📖 **Apunte**: tu resumen, [`Otras notas, comparar.md`](Otras%20notas,%20comparar.md#constructores-en-java)

### Ejercicio 11: Constructores encadenados
📖 [Constructores en Java](Otras%20notas,%20comparar.md#constructores-en-java)
Dale a `Aventurero` estos constructores:
- `Aventurero(String nombre)`: nivel 1 y HP 10.
- `Aventurero(String nombre, String raza)`
- `Aventurero(String nombre, String raza, int nivel)`
- Cada uno debe reutilizar al anterior con `this(...)`. **No se puede repetir ninguna asignación.**
- 💀 Poné el `this(...)` en la segunda línea en lugar de la primera. Anotá el error y explicá por qué el compilador lo exige primero.
- 💀 Borrá todos los constructores, menos el de tres parámetros, e intentá `new Aventurero()`. ¿Por qué ya no existe el constructor por defecto?

### Ejercicio 12: El dado sobrecargado
📖 [El mecanismo de sobrecarga](Otras%20notas,%20comparar.md#el-mecanismo-de-sobrecarga) · [Sobrecarga](Otras%20notas,%20comparar.md#sobrecarga--overloading)
Creá la clase `Dado` con el método `tirar` sobrecargado:
- `tirar()`: tira 1d20.
- `tirar(int caras)`: por ejemplo 1d6.
- `tirar(int cantidad, int caras)`: por ejemplo 3d6, suma los resultados.
- `tirar(int cantidad, int caras, int modificador)`: por ejemplo 2d8+3.
- Cada versión debe reutilizar a la más simple.
- 💀 Agregá `tirar(int caras, int cantidad)`. ¿Compila? Explicalo con la definición de **firma**.
- 💀 Agregá `int tirar(int caras)` además de una versión `long tirar(int caras)`. ¿Compila? ¿El tipo de retorno forma parte de la firma?

### Ejercicio 13: ¿Cuál se ejecuta? 🎲
📖 [Firma de métodos](Otras%20notas,%20comparar.md#firma-de-metodos) · [Sobrecarga](Otras%20notas,%20comparar.md#sobrecarga--overloading)
Con estos métodos en una clase `Clerigo`:

```java
void lanzar(String hechizo)                 { System.out.println("A"); }
void lanzar(String hechizo, int nivel)      { System.out.println("B"); }
void lanzar(int nivel, String hechizo)      { System.out.println("C"); }
void lanzar(String hechizo, Aventurero obj) { System.out.println("D"); }
```

Predecí la salida de cada llamada:

```java
c.lanzar("Curar heridas");
c.lanzar("Curar heridas", 3);
c.lanzar(3, "Curar heridas");
c.lanzar("Bendición", thorin);
c.lanzar("Bendición", null);   // 💀 ¿qué pasa acá?
```

- 📜 La elección del método sobrecargado, ¿se decide en **compilación** o en **ejecución**? (Ver la sección de correcciones al final.)

> **Checkpoint Acto III**: constructor implícito y cuándo se pierde · `this(...)` · firma = nombre + cantidad, tipo y orden de parámetros · sobrecarga.

---

## ACTO IV: Clases y linajes
*Herencia, `super`, sobreescritura y casteo.*
📖 **Apunte**: tu resumen, [`Otras notas, comparar.md`](Otras%20notas,%20comparar.md#herencias-er-interfaces)

### Ejercicio 14: La jerarquía de clases
📖 [Relación ES-UN](Otras%20notas,%20comparar.md#relacion-es-un) · [¿Para qué sirve la herencia?](Otras%20notas,%20comparar.md#para-que-sirve-la-herencia)
Creá `Personaje` (nombre, hp, nivel) con los métodos `atacar()` (devuelve `"Ataca con los puños"`) y `presentarse()`.
- Creá las clases `Guerrero`, `Mago` y `Picaro`, que heredan de `Personaje`.
- `Guerrero` agrega `int armadura` y el método `cubrirAliado()`.
- `Picaro` agrega `esconderse()`.
- Probá que `new Guerrero(...).presentarse()` funciona sin haberlo escrito en `Guerrero`.

### Ejercicio 15: Los dos errores del constructor 💀
📖 [Keyword super](Otras%20notas,%20comparar.md#keyword-super) · [Constructores](Otras%20notas,%20comparar.md#constructores-en-java)
Hacé que `Personaje` tenga **únicamente** el constructor `Personaje(String nombre)`, con `nombre` privado. Después escribí esto en `Guerrero`:

```java
public Guerrero(String nombre, int armadura) {
    this.nombre = nombre;
    this.armadura = armadura;
}
```

- Tus notas dicen "son 2 razones por las que no compila". Encontrá y escribí las dos.
- Arreglalo de las **dos** formas posibles que mencionan tus notas, y explicá cuál preferís y por qué.

### Ejercicio 16: Cada clase ataca a su manera
📖 [Sobreescritura y casteo](Otras%20notas,%20comparar.md#sobreescritura-y-casteo) · [Sobreescritura y reutilización](Otras%20notas,%20comparar.md#sobreescritura-y-reutilizacion-de-codigo)
Sobreescribí `atacar()` en cada subclase:
- `Guerrero`: `"Ataca con los puños"` + `" ... y luego con su hacha!"`, reutilizando el padre con `super.atacar()`.
- `Mago`: reemplaza todo por `"Lanza un proyectil mágico"`.
- `Picaro`: si está escondido, `"Ataque furtivo x2!"`; si no, el comportamiento del padre.
- 💀 En `Guerrero`, escribí `return atacar() + "..."` sin `super`. Ejecutalo y explicá el `StackOverflowError`.
- Agregá `@Override` en todos los métodos sobreescritos. 💀 Equivocate a propósito en el nombre (`atacr()`) con y sin `@Override`. ¿Qué te aporta la anotación?

### Ejercicio 17: El espejo del cambiaformas (casteo) 🎲
📖 [Sobreescritura y casteo](Otras%20notas,%20comparar.md#sobreescritura-y-casteo)
Predecí qué compila, qué falla en ejecución y qué funciona:

```java
Personaje p1 = new Guerrero("Conan", 3);
Personaje p2 = new Mago("Elminster");

p1.atacar();                       // ¿qué versión se ejecuta?
p1.cubrirAliado();                 // ¿?
((Guerrero) p1).cubrirAliado();    // ¿?
((Guerrero) p2).cubrirAliado();    // ¿?
Guerrero g = new Personaje("x");   // ¿?
```

- Escribí el método `void ordenarDefensa(Personaje p)`. Si `p` es un `Guerrero`, debe cubrir a un aliado; si no, debe imprimir que no puede. Usá `instanceof` y casteo, y que nunca lance `ClassCastException`.

> **Checkpoint Acto IV**: relación ES-UN · qué se hereda y qué no (lo privado) · `super()` vs `super.metodo()` · el `super()` implícito · sobreescritura vs sobrecarga · upcasting/downcasting · `instanceof`.

---

## ACTO V: Las trampas de la mazmorra
*Excepciones.*
📖 **Apunte**: tu resumen, [`Otras notas, comparar.md`](Otras%20notas,%20comparar.md#exceptions-in-java)

### Ejercicio 18: Excepciones propias del calabozo
📖 [Excepciones propias](Otras%20notas,%20comparar.md#construir-nuestras-propias-excepciones) · [Apunte de excepciones](Otras%20notas,%20comparar.md#excepciones-propias)
Creá esta jerarquía de excepciones:

```
MazmorraException (checked, extends Exception)
├── TrampaException          → atributo int danio
└── PuertaCerradaException   → atributo String llaveNecesaria

HechizoInvalidoException (unchecked, extends RuntimeException)
```

- Cada una debe tener los **4 constructores clásicos**: vacío, con mensaje, con causa, y con mensaje y causa. Sumales constructores con sus atributos propios.
- Los atributos tienen getter pero **no** setter. 📜 ¿Por qué?

### Ejercicio 19: Explorar la sala
📖 [Checked y unchecked](Otras%20notas,%20comparar.md#checked-and-unchecked-exceptions) · [Mejor opción](Otras%20notas,%20comparar.md#mejor-opcion)
En la clase `Sala`, escribí `void entrar(Aventurero a) throws MazmorraException`:
- Con un 1d20 aleatorio: si sale menos de 5, lanza `TrampaException` con daño 1d6; si sale entre 5 y 8, lanza `PuertaCerradaException`; con cualquier otro valor, el aventurero entra.
- En `Mago`, `lanzarHechizo(String nombre)` lanza `HechizoInvalidoException` si el nombre está vacío.
- En el `main`:
  - Atrapá **por separado** las dos subclases de `MazmorraException`, para aplicar el daño en un caso y pedir la llave en el otro.
  - Agregá un `finally` que imprima "El aventurero sale de la sala" **siempre**.
  - 💀 Poné el `catch (MazmorraException e)` **antes** que el `catch (TrampaException e)`. ¿Qué dice el compilador?
- 📜 ¿Por qué el compilador te obliga a manejar `entrar(...)` pero no `lanzarHechizo(...)`?

### Ejercicio 20: El grimorio en la nube (causa y desacoplamiento)
📖 [Apunte de excepciones](Otras%20notas,%20comparar.md#apunte-excepciones-mas-completo) · [Apunte Ej20](Apunte%20Ej20%20-%20Excepciones%20y%20causas.md)
`Grimorio.cargarHechizo(String nombre) throws GrimorioException` debe buscar el hechizo:
- primero en un archivo local `hechizos/<nombre>.txt`, leído con `FileReader`;
- si el archivo no existe, en una "biblioteca arcana" simulada, que lanza tu propia `BibliotecaNoDisponibleException`.
- Cualquier fallo se envuelve en `GrimorioException(codigo, mensaje, causa)`. Usá el código 1001 si falla el archivo y el 1002 si falla la biblioteca.
- Cerrá el `FileReader` en un `finally`, chequeando `null`. Después rehacelo con **try-with-resources** y compará los dos.
- En el `main`, imprimí `e.getCode()`, `e.getMessage()` y `e.getCause()`, y llamá a `e.printStackTrace()`. Buscá el **"Caused by:"**.
- 📜 ¿Por qué el `main` no debería saber si el hechizo vino de un archivo o de la nube?

> **Checkpoint Acto V**: excepción vs error · checked vs unchecked · `throw` vs `throws` · las tres opciones de manejo (relanzar otra, manejar, declarar) · `finally` · excepciones propias y sus 4 constructores · causa · desacoplamiento.

---

## ACTO VI: Las reglas del Dungeon Master
*Miembros estáticos, constantes, ambientes y binding.*
📖 **Apunte**: tu resumen, [`Otras notas, comparar.md`](Otras%20notas,%20comparar.md#atributos-y-metodos-de-clase-y-de-instancia-ambientes-estaticos)

### Ejercicio 21: El reglamento universal
📖 [Atributos y métodos de clase](Otras%20notas,%20comparar.md#atributos-y-metodos-de-clase-y-de-instancia-ambientes-estaticos) · [Constantes](Otras%20notas,%20comparar.md#constantes) · [Ambientes](Otras%20notas,%20comparar.md#ambientes)
En la clase `Personaje`:
- `public static final int NIVEL_MAXIMO = 20;` Intentá modificarla y anotá el error.
- `private static int personajesCreados;`, que se incrementa en el constructor. Agregá `public static int getPersonajesCreados()`.
- `private static double multiplicadorExperiencia = 1.0;`, con un getter y un setter estáticos. El DM lo cambia a 2.0 en un "fin de semana de doble XP" y afecta a **todos** los personajes.
- En el setter estático, usá un parámetro con el mismo nombre que el atributo y desambiguá **sin** `this` (con el nombre de la clase).
- 💀 Dentro de `getPersonajesCreados()`, intentá leer `this.nombre` o llamar a `atacar()`. Explicá el error con la idea de **ambiente estático**.
- Al revés: desde `ganarExperiencia(int xp)`, un método de instancia, usá `multiplicadorExperiencia`. ¿Por qué esto sí funciona?
- 📜 ¿Por qué no se recomienda `thorin.multiplicadorExperiencia` aunque compile?

### Ejercicio 22: Static y dynamic binding 🎲
📖 [Static y dynamic binding](Otras%20notas,%20comparar.md#static-y-dynamic-binding)
Armá un arreglo `Personaje[] grupo` con un guerrero, un mago, un pícaro y otro guerrero. Recorrelo y llamá a `atacar()`.
- 📜 En la línea `Personaje p = new Mago("Raistlin");`, señalá las 3 partes (declaración de la referencia, creación del objeto y la atadura) y explicá qué se decide en compilación y qué en ejecución.
- 📜 En una de tus notas, "dynamic binding" aparece asociado a fallos de casteo. Reformulalo: ¿qué es lo que realmente se decide dinámicamente?

> **Checkpoint Acto VI**: atributos y métodos de clase vs de instancia · `static final` · por qué no hay `this` en un ambiente estático · static vs dynamic binding.

---

## ACTO VII: Contratos arcanos
*Clases abstractas, interfaces, polimorfismo y genéricos.*
📖 **Apunte**: tu resumen, [`Otras notas, comparar.md`](Otras%20notas,%20comparar.md#clases-abstractas)

### Ejercicio 23: El personaje abstracto
📖 [Clases abstractas](Otras%20notas,%20comparar.md#clases-abstractas)
Convertí `Personaje` en una clase **abstracta**:
- `atacar()` pasa a ser `public abstract int atacar();` y devuelve el daño.
- `presentarse()` sigue siendo concreto, porque es comportamiento compartido.
- 💀 Intentá `new Personaje("x")`.
- 💀 Creá `Bardo extends Personaje` sin implementar `atacar()`. Leé el error.
- Creá la **clase abstracta intermedia** `Lanzador extends Personaje`, que:
  - agrega `int mana` y el método abstracto `lanzarHechizo()`;
  - implementa `atacar()` como "usa el hechizo si tiene maná, si no, golpea con el bastón".
- Hacé `Mago` y `Clerigo extends Lanzador`, que solo implementan `lanzarHechizo()`.
- 📜 Verificá cada regla de tus notas con código: "si tiene un método abstracto debe ser abstracta", "una clase abstracta puede no tener métodos abstractos" y "la primera subclase concreta implementa todo lo pendiente".

### Ejercicio 24: Interfaces que cruzan linajes
📖 [Interfaces y polimorfismo](Otras%20notas,%20comparar.md#interfases-y-polimorfismo) · [El problema de los contratos](Otras%20notas,%20comparar.md#el-problema-con-los-contratos-y-la-herencia) · [Polimorfismo en Java](Otras%20notas,%20comparar.md#polimorfismo-en-java)
Hay comportamientos que no respetan la jerarquía de `Personaje`:
- Interfaz `Volador` con `int volar(int metros)`.
- Interfaz `Lanzahechizos` con `String lanzarHechizo()`.
- Interfaz `Comerciable` con `int getPrecio()`.

Implementalas en clases de jerarquías **distintas**:
- `Mago extends Lanzador implements Volador` (con el hechizo *Volar*).
- `Dragon` (no es un `Personaje`, es un `Monstruo`) `implements Volador, Lanzahechizos`.
- `Grifo extends Monstruo implements Volador, Comerciable`.
- `PocionDeVuelo extends Item implements Comerciable`.

En el `main`:
- `Volador[] escuadron = { new Mago(...), new Dragon(...), new Grifo(...) };` Recorrelo y hacelos volar a todos.
- Escribí `int valorTotal(Comerciable[] cosas)`, que sume el precio de un grifo y de pociones mezclados.
- 📜 ¿Por qué no podías resolver `volar()` poniéndolo en `Personaje` o en `Monstruo`? Relacionalo con el problema de **vestir()** de tus notas y con que Java no tenga herencia múltiple.
- 📜 Tus notas dicen "en Java solo hay polimorfismo si utilizamos interfaces". Explicá qué quiere decir el apunte con eso, y por qué el arreglo `Personaje[]` del ejercicio 22 también se comporta polimórficamente.

### Ejercicio 25: El cofre genérico
📖 [Tipos de datos paramétricos](Otras%20notas,%20comparar.md#tipos-de-datos-parametricos) · [Apunte 07: colecciones paramétricas](apuntes/07-colecciones.md#colecciones-paramétricas-por-qué-existe-t)

Creá `Cofre<T>` con `guardar(T item)`, `T abrir()` y `boolean estaVacio()`.

**⭐ Fundamental (no saltear)**
- `Cofre<Arma> armero`, `Cofre<PocionDeVuelo> botiquin` y `Cofre<Integer> tesoro` (monedas de oro).
- 💀 Intentá `armero.guardar(new PocionDeVuelo())`. ¿Se detecta el error en compilación o en ejecución?
- Mostrá que `armero.abrir().getDanio()` funciona **sin casteo**.
- **Versión sin genéricos**: `CofreViejo` con `Object` (no con `Arma`). Mostrá que tenés que castear y que podés recibir una `ClassCastException` en ejecución.
- 📜 **Pregunta corta**: ¿qué problema resuelven los genéricos?

**➕ Extras (para reforzar)**
- `Cofre<T extends Comerciable>` con un método `int valor()` que llame a `getPrecio()` sobre el contenido. (También está en el Ejercicio 40.)

> **Checkpoint Acto VII**: clase abstracta vs concreta · método abstracto · clases abstractas intermedias · interfaz como contrato · `implements` múltiple · polimorfismo con parámetros y arreglos · genéricos.

---

## ACTO VIII: El espejo y el arsenal
*Igualdad e identidad, `equals` y `hashCode`, el caso Zoo virtual y composición sobre herencia.*
📖 **Apunte**: [`apuntes/00-igualdad-y-composicion.md`](apuntes/00-igualdad-y-composicion.md)

Hacé los mains de este acto en `Main8`, `Main9`, etc.

### Ejercicio 26: Los gemelos de la armería
📖 [Igualdad e identidad](apuntes/00-igualdad-y-composicion.md#igualdad-e-identidad) · [Receta de equals](apuntes/00-igualdad-y-composicion.md#la-versión-bien-hecha-de-equals-la-que-genera-el-ide) · [Dónde aparece equals](apuntes/00-igualdad-y-composicion.md#dónde-aparece-equals-sin-que-lo-llames)

```java
Item antorcha1 = new Item("Antorcha", 1, 0.5f);
Item antorcha2 = new Item("Antorcha", 1, 0.5f);
Item antorcha3 = antorcha1;
```

**⭐ Fundamental (no saltear)**
- 🎲 Predecí `antorcha1 == antorcha2`, `antorcha1 == antorcha3`, `antorcha1.equals(antorcha2)` y `antorcha1.equals(antorcha3)`.
- 🎲 Guardá `antorcha1` en tu `Mochila` y hacé `mochila.removeItem(new Item("Antorcha", 1, 0.5f))`. ¿Se saca? (Tu `removeItem` usa `indexOf()`.)
- Implementá `equals()` en `Item` **a mano**, con los 4 pasos de la receta. Volvé a correr las predicciones y la mochila.
- 📜 **Pregunta corta**: ¿qué diferencia hay entre igualdad e identidad, y con qué se compara cada una?

**➕ Extras (para reforzar)**
- 📜 Decidí y justificá en un comentario cuándo dos `Item` son iguales en tu juego (¿importa el `valor`? ¿el `peso`?).
- 🎲 Con `String a = "Excalibur"`, `String b = "Excalibur"` y `String c = new String("Excalibur")`, predecí `a == b`, `a == c` y `a.equals(c)`.
- 💀 Hacé que tu `equals()` compare `nombre` con `==` y encontrá un caso en el que falla (pista: `new String(...)`). Después dejalo bien.

### Ejercicio 27: El impostor de la forja 💀
📖 [La trampa de la firma](apuntes/00-igualdad-y-composicion.md#-la-trampa-de-la-firma-equalscaja-otra) · [Sobrecarga (tus notas)](Otras%20notas,%20comparar.md#sobrecarga--overloading)

En `Arma`, escribí este equals **sin** `@Override`:
```java
public boolean equals(Arma otra) {
    return this.tipo.equals(otra.tipo) && this.danio == otra.danio;
}
```

**⭐ Fundamental (no saltear)**
- 🎲 Con `Arma a1 = new Arma("Hacha", 8)`, `Arma a2 = new Arma("Hacha", 8)` y `Object o = a2`, predecí `a1.equals(a2)` y `a1.equals(o)`.
- Agregale `@Override` y leé el error. Arreglalo con `equals(Object)`.
- 📜 **Pregunta corta**: ¿por qué `equals(Arma otra)` es sobrecarga y no sobreescritura, y por qué eso es un problema?

**➕ Extras (para reforzar)**
- 🎲 Con `a1` dentro de un `List<Arma> armero`, predecí `armero.contains(new Arma("Hacha", 8))` antes del arreglo.
- 📜 ¿En qué momento se elige cuál de los dos `equals` se ejecuta? Conectalo con el Ejercicio 13 y la corrección 1 de tus notas.

### Ejercicio 28: El registro del botín
📖 [hashCode](apuntes/00-igualdad-y-composicion.md#hashcode-el-compañero-obligatorio) · [Las reglas](apuntes/00-igualdad-y-composicion.md#las-reglas-el-contrato-de-equals-y-hashcode) · [Sin hashCode](apuntes/00-igualdad-y-composicion.md#qué-pasa-si-hago-equals-y-me-olvido-del-hashcode)

El DM lleva un registro de botín **sin repetidos**: `Set<Item> botin = new HashSet<>();`

**⭐ Fundamental (no saltear)**
- 🎲 Con `equals()` pero **sin** `hashCode()`, agregá dos antorchas iguales. Predecí `botin.size()`.
- Implementá `hashCode()` a mano con el 31, usando **los mismos atributos** que tu `equals()` (para el `float`: `Float.hashCode(valor)`). Volvé a medir.
- 📜 **Pregunta corta**: ¿por qué si sobreescribís `equals()` tenés que sobreescribir `hashCode()`?

**➕ Extras (para reforzar)**
- 💀 **Regla rota**: un `hashCode()` que usa un atributo que el `equals()` no usa. ¿Qué regla se rompe?
- 💀 **La llave que cambia**: con un `setNombre()`, cambiale el nombre a un item que ya está en el `HashSet` y preguntá `contains()`. 📜 ¿Qué atributos conviene usar en `equals` y `hashCode`?
- `static void verificarContrato(Object a, Object b, Object c)`, que chequee las reglas de `equals` y `hashCode`.
- Reescribí `equals` y `hashCode` con `Objects.equals(...)` y `Objects.hash(...)`.
- 💀 **Simetría**: `ArmaMagica extends Arma` con `bonus` y un `equals` con `instanceof`. Compará `espada.equals(espadaMagica)` con `espadaMagica.equals(espada)`. 📜 ¿Por qué la receta usa `getClass()`?

### Ejercicio 29: El Dracolich (el ornitorrinco de la mazmorra)
📖 [Caso Zoo virtual](apuntes/00-igualdad-y-composicion.md#caso-zoo-virtual-cuando-la-jerarquía-no-alcanza) · [Intento 3: interfaces](apuntes/00-igualdad-y-composicion.md#intento-3-interfaces) · [instanceof por especie vs. por interfaz](apuntes/00b-instanceof-por-especie-vs-por-interfaz.md)

Hay **bestias** (`Lobo`, `Dragon` y `Grifo`) y **no-muertos** (`Esqueleto` y `Zombi`, que tienen `resucitar()` y `quemarseAlSol()`). El **Dracolich** es un dragón no-muerto: necesita las dos cosas.

**⭐ Fundamental (no saltear)**
- Leé el [caso Zoo virtual](apuntes/00-igualdad-y-composicion.md#caso-zoo-virtual-cuando-la-jerarquía-no-alcanza) del apunte (10 minutos).
- 📜 **Pregunta corta**: ¿por qué conviene que `NoMuerto` sea una **interfaz** y no un método más de `Monstruo`? Usá la frase "si una clase tiene una operación que no hace nada...".

**➕ Extras (para reforzar)**
1. **Intento 1**: `resucitar()` y `quemarseAlSol()` en `Monstruo`. Contá las implementaciones vacías.
2. **Intento 2**: `static int amanecer(Monstruo[] horda)` con un `instanceof` por especie. Agregá un `Vampiro` y contá cuántos lugares tocaste.
3. **Intento 3**: la interfaz `NoMuerto`, `Dracolich extends Dragon implements NoMuerto`, y `amanecer()` con un solo `instanceof NoMuerto`.
- 🎲 `Monstruo m = new Dracolich();` ¿Compilan `m.volar(10)`, `((Volador) m).volar(10)` y `((NoMuerto) m).resucitar()`?
- 📜 ¿Cómo se resolvería `amanecer()` sin ningún `instanceof`?
- 📜 **Debate**: ¿un `int reaccionarAlSol()` en `Monstruo` que devuelve 0 es una "implementación vacía" o un comportamiento legítimo?

### Ejercicio 30: El arsenal intercambiable (composición sobre herencia)
📖 [Batalla del futuro](apuntes/00-igualdad-y-composicion.md#caso-batalla-del-futuro-composición-sobre-herencia) · [Composición sobre herencia](apuntes/00-igualdad-y-composicion.md#principio-de-diseño-3-favorecer-la-composición-por-sobre-la-herencia)

**⭐ Fundamental (no saltear)**
- La interfaz `FormaDeAtacar` con `int atacar()`, implementada en `AtaqueConArma` (que **tiene** un `Arma` y un `Dado`), `AtaqueDesarmado` y `AtaqueConHechizo`.
- `Personaje` **tiene una** `FormaDeAtacar`, con su setter. `atacar()` pasa a ser **concreto** y **delega**. `Guerrero` elige su forma por defecto en el constructor.
- En un `main`: Thorin ataca con su hacha, se le rompe y pasa a `AtaqueDesarmado`, levanta una varita y pasa a `AtaqueConHechizo`. **Sin crear un `Guerrero` nuevo.**
- 📜 **Pregunta corta**: ¿qué significa "favorecer la composición por sobre la herencia" y qué ganaste en este ejercicio?

**➕ Extras (para reforzar)**
- 📜 En el Acto VII hiciste `atacar()` abstracto. ¿Qué se gana y qué se pierde? ¿Sigue teniendo sentido que `Personaje` sea abstracta?
- 📜 El ataque furtivo del `Picaro`, ¿es una forma de atacar o un **estado**? (Se retoma en el Ejercicio 34.)
- 📜 ¿Cuántas subclases de `Guerrero` hubieras necesitado con herencia?
- **Segunda familia**: `FormaDeMoverse` (`Caminar`, `VolarConPocion`) y `PocionDeVuelo.beber(Personaje p)`. 📜 ¿En qué se diferencia de tu interfaz `Volador`?
- 🎲 **Estrategias compartidas**: un solo `AtaqueConArma` asignado a dos personajes, y el herrero mejora la espada. ¿Qué daño hace cada uno? 📜 ¿Es agregación o composición?
- `AtaqueFurioso`: recibe otra `FormaDeAtacar` en el constructor y duplica su daño.

### Ejercicio 31: Auditoría del DM (revisá tu propio código)
📖 [Herencia o composición](apuntes/00-igualdad-y-composicion.md#entonces-la-herencia-es-mala) · [Principio 1](apuntes/00-igualdad-y-composicion.md#principio-de-diseño-1-encapsular-lo-que-varía)

**⭐ Fundamental (no saltear)** (esto lo vas a hacer en la defensa del TP)
- Completá la tabla con tu código actual:

  | Relación | ¿Herencia, interfaz o composición? | ¿Es la correcta? ¿Por qué? |
  |---|---|---|
  | `Mago` y `Familiar` | | |
  | `Personaje` y `Dado` | | |
  | `Personaje` y `FormaDeAtacar` | | |
  | `Dragon` y `Monstruo` | | |
  | `PocionDeVuelo` e `Item` | | |
  | `Mochila` e `Item` | | |

- **La prueba del Paladín**: un `Paladin` ataca con espada y cura aliados. ¿Qué clases tenés que **crear** y cuáles **modificar**?
- 📜 **Pregunta corta**: ¿cuándo usarías herencia y cuándo composición? Dá un ejemplo de cada una de tu código.

**➕ Extras (para reforzar)**
- 🎲 **Atributos duplicados**: `Mago` declara `name`, `hp` y `mana`, que ya existen en sus padres. Si `Mago` hace `this.mana = 50`, ¿qué `mana` lee `Lanzador.atacar()`? Arreglalo.
- **El instanceof que quedó**: proponé dos diseños para sacar el `instanceof Guerrero` de `ordenarDefensa()`, elegí uno e implementalo.

> **Checkpoint Acto VIII**: igualdad vs identidad · `==` vs `equals()` · qué hace el `equals` de `Object` · receta de `equals` · por qué `equals(MiClase)` es una trampa · reglas de `equals` y `hashCode` · qué se rompe en un `HashSet` sin `hashCode` · caso Zoo virtual (ornitorrinco) · desventajas de la herencia · los 3 principios de diseño · composición sobre herencia y cambio de comportamiento en runtime.

---

## 🐲 MINI-JEFE: El combate por turnos (Actos I a VIII) ➕ Extra

> **Todo este desafío es extra.** Si tenés tiempo, integra los fundamentos en un juego de consola. Si no, salteálo: tu TP cumple ese rol.
>
> 📖 Repaso: [tu resumen completo](Otras%20notas,%20comparar.md) · [Apunte 00: composición sobre herencia](apuntes/00-igualdad-y-composicion.md#caso-batalla-del-futuro-composición-sobre-herencia)

Un mini juego de consola que usa todo lo de los Actos I a VIII. Requisitos:

1. **Modelo**: `Personaje` (abstracta) → `Guerrero`, `Picaro`, `Lanzador` (abstracta) → `Mago`, `Clerigo`. Además, `Monstruo` (abstracta) → `Goblin`, `Dragon`.
2. **Interfaz `Combatiente`** con `int atacar(Combatiente objetivo)`, `void recibirDanio(int)`, `boolean estaVivo()` y `String getNombre()`. La implementan **tanto** los personajes como los monstruos.
3. **`Dado`** con `tirar` sobrecargado (ejercicio 12). Inyectalo por constructor (agregación) para que en los tests puedas usar un dado "trucado" que extienda `Dado` y devuelva siempre el mismo valor.
4. **`Grupo<T extends Combatiente>`** genérico, que maneje una lista de combatientes, con `estaDerrotado()` y `vivos()`.
5. **`Combate`** recibe un `Grupo<Personaje>` y un `Grupo<Monstruo>`. Alterna turnos, imprime cada acción y termina cuando un grupo queda derrotado.
6. **Excepciones**:
   - `ObjetivoMuertoException` (checked), si alguien ataca a un combatiente con 0 HP.
   - `SinManaException` (checked), que un `Lanzador` atrapa para atacar con el bastón.
   - `CombateInvalidoException` (unchecked), si se arranca el combate con un grupo vacío.
7. **Static**: `Combate.contadorTurnos` y la constante `Combate.MAX_TURNOS = 100`, que lanza una excepción si se supera.
8. **Composición**: `Mago` tiene un `Familiar` como clase interna privada, que una vez por combate le da +2 de daño.
9. **Polimorfismo real**: `Combate` **no** puede usar ni `instanceof` ni casteos. Si sentís que los necesitás, falta un método en el contrato.
10. **Encapsulamiento**: ningún atributo público salvo las constantes, y nada de setters de HP.

**Preguntas de defensa** (como si te las tomaran en el final):
- ¿Dónde hay agregación y dónde composición? Justificá cada una.
- ¿Qué relaciones hiciste con herencia y cuáles con interfaces? ¿Por qué?
- ¿Por qué el requisito 9 es una buena señal de diseño?
- Si mañana agregás `Paladin`, ¿qué clases tenés que tocar? (Lo ideal es que solo crees una nueva.)

---

## ACTO IX: Los grimorios del arquitecto
*Patrones de diseño: Strategy, Template Method, State y Singleton.*
📖 **Apunte**: [`apuntes/05-patrones-de-diseno.md`](apuntes/05-patrones-de-diseno.md)

> **Para la defensa**: te van a preguntar qué patrones usaste en el TP y por qué. Con los fundamentales de este acto alcanza para reconocerlos y explicarlos.

### Ejercicio 32: La tirada con ventaja (Strategy)
📖 [Strategy](apuntes/05-patrones-de-diseno.md#strategy) · [Partes del patrón](apuntes/05-patrones-de-diseno.md#partes-del-patrón-el-uml-estándar)

En D&D, con **ventaja** tirás dos dados y te quedás con el mayor; con **desventaja**, con el menor.

**⭐ Fundamental (no saltear)**
- La interfaz `EstrategiaDeTirada` con `int tirar(Dado dado)`, implementada en `TiradaNormal`, `TiradaConVentaja` y `TiradaConDesventaja`.
- `Personaje` **tiene una** `EstrategiaDeTirada` (por defecto, `TiradaNormal`), con setter, y `int tirarParaAtacar()` delega en ella.
- En un `main`, Thorin recibe una bendición (ventaja), después una maldición (desventaja) y al final vuelve a normal. **Ni un `if`** en `Personaje`.
- 📜 **Pregunta corta**: en este ejercicio, ¿quién es el **contexto**, quién es la **estrategia** y quiénes son las **estrategias concretas**? Escribí el enunciado del patrón.

**➕ Extras (para reforzar)**
- 🎲 Hacé 1000 tiradas con cada estrategia y compará los promedios (predecí antes).
- 📜 Dibujá el UML, y señalá los mismos roles en tu `FormaDeAtacar` del Ejercicio 30.

### Ejercicio 33: El ritual de la misión (Template Method)
📖 [Template Method](apuntes/05-patrones-de-diseno.md#template-method) · [`abstract` y `final`](apuntes/05-patrones-de-diseno.md#las-dos-palabras-clave-de-este-patrón) · [Hooks](apuntes/05-patrones-de-diseno.md#hooks-ganchos)

Toda misión sigue el mismo ritual: **partir, viajar, cumplir el objetivo, regresar y cobrar**.

**⭐ Fundamental (no saltear)**
- La clase abstracta `MisionDelGremio` con `public final String emprender()`, que ejecuta los pasos en orden y devuelve la crónica.
  - `partir()` y `viajar()` son iguales para todas (implementados en el padre). `cumplirObjetivo()` y `regresar()` son **abstractos**.
- Dos hijas: `MisionDeCaza` y `MisionDeRescate`.
- 📜 **Pregunta corta**: ¿por qué `emprender()` es `final` y por qué algunos pasos son `abstract`?

**➕ Extras (para reforzar)**
- El **hook** `boolean cobraRecompensa()` (por defecto `true`), y una `MisionBenefica` que no cobra. Agregá una `MisionDeEscolta`.
- 💀 Sobreescribí `emprender()` en una hija. 💀 Creá una hija sin `regresar()`. Leé los errores.
- 📜 Completá la tabla "Strategy contra Template Method" con los Ejercicios 32 y 33.

### Ejercicio 34: Las sombras del pícaro (State)
📖 [State](apuntes/05-patrones-de-diseno.md#state) · [El approach ingenuo](apuntes/05-patrones-de-diseno.md#el-approach-ingenuo-un-atributo-y-muchos-if) · [Transiciones](apuntes/05-patrones-de-diseno.md#quién-maneja-las-transiciones) · [Strategy contra State](apuntes/05-patrones-de-diseno.md#strategy-contra-state-iguales-en-forma-distintos-en-intención)

El pícaro tiene 3 estados:

| Estado | `esconderse()` | `atacar()` | `recibirGolpe(int)` |
|---|---|---|---|
| **Visible** | pasa a Escondido | daño normal | recibe el daño |
| **Escondido** | "ya estoy escondido" | daño **x2** y pasa a **Visible** | lo encontraron: recibe el daño **x2** y pasa a Visible |
| **Aturdido** | no puede | no puede (daño 0); al siguiente turno pasa a Visible | recibe el daño |

**⭐ Fundamental (no saltear)**
- **Versión State**: la interfaz `EstadoPicaro` con las tres operaciones, una clase por estado y `Picaro` delegando **sin un solo `if` sobre el estado**.
- 📜 **Pregunta corta**: `FormaDeAtacar` y `EstadoPicaro` tienen el mismo UML. ¿Por qué uno es Strategy y el otro State?

**➕ Extras (para reforzar)**
- Hacé primero la **versión ingenua** (constantes `int` + `if`/`else`), agregá un estado `Envenenado` y contá los lugares que tocaste. Repetí con la versión State.
- 🎲 Con `esconderse()`, `atacar()`, `atacar()`, `recibirGolpe(5)`, `esconderse()` y `recibirGolpe(5)`, predecí el estado y el HP después de cada paso.
- 📜 ¿Quién maneja las transiciones en tu diseño, los estados o el pícaro? ¿Qué ganás y qué perdés?

### Ejercicio 35: El único Dungeon Master (Singleton)
📖 [Singleton](apuntes/05-patrones-de-diseno.md#singleton) · [¿Por qué no `public static`?](apuntes/05-patrones-de-diseno.md#por-qué-no-una-variable-public-static) · [Lazy contra eager](apuntes/05-patrones-de-diseno.md#lazy-contra-eager)

**⭐ Fundamental (no saltear)**
- `DungeonMaster` como Singleton **lazy** (constructor privado + `getInstance()`), con una bitácora: `anotar(String)` y `getBitacora()`. Un `println` en el constructor.
- 🎲 Pedí la instancia dos veces. ¿Cuántas veces se imprime el mensaje? ¿`a == b`?
- 💀 Intentá `new DungeonMaster()` desde el `main`.
- 📜 **Pregunta corta**: ¿por qué el constructor es privado y por qué `getInstance()` es `static`?

**➕ Extras (para reforzar)**
- Anotá eventos desde `Personaje.ganarExperiencia()` y desde `MisionDelGremio.emprender()`.
- 💀 La versión "mala" con `public static DungeonMaster DM`: hacé `Otra.DM = null;` desde otra clase. 📜 ¿Qué principio rompe?
- Pasalo a **eager**. 📜 ¿Qué cambia?
- (En el Ejercicio 70 se rompe con threads.)

### Ejercicio 36: El detective de patrones 📜
📖 [Resumen de los patrones](apuntes/05-patrones-de-diseno.md#resumen-de-una-línea-por-patrón)

**⭐ Fundamental (no saltear)**: decí qué patrón aplicarías en cada caso, y por qué, en una línea:
1. Cada arma calcula el daño a su manera, y el jugador puede cambiar de arma en medio del combate.
2. Una puerta puede estar **abierta**, **cerrada**, **cerrada con llave** o **rota**, y `abrir()`, `cerrar()` y `patear()` hacen cosas distintas en cada caso.
3. Hay un único generador de ids para toda la aplicación.
4. 📜 **Pregunta corta**: ¿qué patrones aparecen (o podrían aparecer) en **tu TP**?

**➕ Extras (para reforzar)**
5. Todos los monstruos juegan su turno igual (moverse, actuar, terminar), pero cada uno se mueve y actúa distinto.
6. `Collections.sort(lista, new ComparadorPorNivel())`.
7. `panel.setLayout(new BorderLayout())`.
8. Un `if (clima == SOLEADO) ... else if (clima == LLUVIA) ...` repetido en `viajar()`, `acampar()` y `combatir()`, con un clima que cambia solo con los días.

> **Checkpoint Acto IX**: enunciado de los 4 patrones · Strategy contra State (misma forma, distinta intención) · Strategy contra Template Method (composición contra herencia) · por qué `final` en el template method · hooks · constructor privado y `getInstance()` estático · lazy contra eager · por qué no alcanza con `public static`.

---

## ACTO X: El tesoro del dragón
*Colecciones, genéricos aplicados, `Comparable` y `Comparator`, búsqueda y ordenamiento.*
📖 **Apunte**: [`apuntes/07-colecciones.md`](apuntes/07-colecciones.md)

Antes de empezar, asegurate de que `Personaje` y `Monstruo` tengan getters para nombre, HP y nivel, y un método `boolean estaVivo()`.

### Ejercicio 37: Del arreglo a la lista
📖 [El problema de los arreglos](apuntes/07-colecciones.md#repaso-el-problema-de-los-arreglos) · [List](apuntes/07-colecciones.md#list-elementos-en-fila-con-posición) · [Programar contra la interfaz](apuntes/07-colecciones.md#programar-contra-la-interfaz) · [Wrappers](apuntes/07-colecciones.md#colecciones-y-primitivos-las-clases-wrapper)

**⭐ Fundamental (no saltear)**
- Pasá tu `Personaje[] grupo` del Ejercicio 22 a `List<Personaje> grupo = new ArrayList<>()`. Agregá 6, sacá el tercero e insertá uno en la posición 0.
- Cambiá **una sola palabra** para que sea `LinkedList`. ¿Compiló todo igual?
- 📜 **Pregunta corta**: ¿por qué se declara `List<X> lista = new ArrayList<>()` y no `ArrayList<X> lista`?

**➕ Extras (para reforzar)**
- 🎲 ¿Qué pasa con `grupo[4]` en un arreglo de 4? ¿Qué hay en cada posición de un `new Personaje[4]`?
- 💀 **Raw type**: `List botin = new ArrayList();` con un `Item` y un `Dragon`, casteando todo a `Item`. ¿Cuándo falla?
- 💀 **Wrappers**: en `List<Integer> tiradas = [5, 1, 20, 1]`, predecí `remove(1)` y `remove(Integer.valueOf(1))`.
- 🎲 `Integer a = 127, b = 127; Integer c = 128, d = 128;` Predecí `a == b` y `c == d`.

### Ejercicio 38: El bestiario y las arcas (Map y Set)
📖 [Map](apuntes/07-colecciones.md#map-pares-clave--valor) · [Set](apuntes/07-colecciones.md#set-el-conjunto) · [¿Cuál uso?](apuntes/07-colecciones.md#cuál-uso) · [Apunte 00: hashCode](apuntes/00-igualdad-y-composicion.md#hashcode-el-compañero-obligatorio)

**⭐ Fundamental (no saltear)**
- `Map<String, Monstruo> bestiario`, con el nombre de la especie como clave. Agregá 5 monstruos.
- 🎲 Hacé `put` dos veces con `"Goblin"`. ¿Qué `size()` da y cuál queda?
- 💀 `bestiario.get("Beholder").atacar()` con una especie que no está. Arreglalo con `containsKey`.
- Recorrelo con `keySet()` y con `values()`.
- 📜 **Pregunta corta**: ¿cuándo usás `List`, cuándo `Set` y cuándo `Map`? ¿`Map` es una `Collection`?

**➕ Extras (para reforzar)**
- Recorrelo con `entrySet()`.
- `Map<String, Integer> oroPorAventurero` y `void repartirBotin(int oroTotal, List<Personaje> grupo)`.
- 💀 Un inventario `Map<Item, Integer>` sin `hashCode()`: agregá "2 antorchas" y después "3 antorchas" con otro objeto igual. ¿Cuántas entradas quedan?
- `Map<String, Integer> contarPorTipo(List<Monstruo> horda)`.
- 🎲 Los idiomas del mago en `HashSet`, `TreeSet` y `LinkedHashSet`: ¿en qué orden imprime cada uno?

### Ejercicio 39: Limpiar el campo de batalla 💀
📖 [Recorrer colecciones](apuntes/07-colecciones.md#recorrer-colecciones) · [No modifiques mientras recorrés](apuntes/07-colecciones.md#-no-modifiques-la-colección-mientras-la-recorrés-con-for-each) · [Iterator](apuntes/07-colecciones.md#con-iterator-cualquier-collection)

**⭐ Fundamental (no saltear)**
- En una `List<Monstruo> horda` con algunos muertos, 💀 sacá los muertos con un for-each y `horda.remove(m)`. ¿Qué excepción sale?
- Hacelo bien con un `Iterator` y su `remove()`.
- 📜 **Pregunta corta**: ¿por qué falla el for-each y por qué el `Iterator` no?

**➕ Extras (para reforzar)**
- 💀 Con `for (int i...)` y `remove(i)`: 🎲 con dos muertos **seguidos**, ¿se borran los dos?
- Recorriendo con índice de atrás para adelante. 📜 ¿Por qué así sí funciona?
- 📜 ¿Por qué `Iterator` es un patrón de diseño?

### Ejercicio 40: El cofre del rey (genéricos aplicados)
📖 [Tipos acotados](apuntes/07-colecciones.md#tipos-acotados-t-extends-algo) · [Métodos genéricos](apuntes/07-colecciones.md#métodos-genéricos) · [List&lt;Agua&gt; no es List&lt;Bebible&gt;](apuntes/07-colecciones.md#-una-listagua-no-es-una-listbebible) · [Comodín](apuntes/07-colecciones.md#el-comodín-) · [Type erasure](apuntes/07-colecciones.md#type-erasure) · [Errores del apunte](apuntes/07-colecciones.md#-ojo-con-los-apuntes-tienen-errores)

**⭐ Fundamental (no saltear)**
- La interfaz **`Combatiente`** (`getNombre()`, `getHp()`, `estaVivo()`), implementada en `Personaje` y en `Monstruo`.
- **`Grupo<T extends Combatiente>`**, con una `List<T>` adentro, `agregar(T)`, `List<T> vivos()` y `boolean estaDerrotado()`. Usalo como `Grupo<Personaje>` y como `Grupo<Monstruo>`.
- 📜 **Pregunta corta**: ¿qué significa `<T extends Combatiente>` y qué te permite hacer adentro de `Grupo` que una `T` sola no?

**➕ Extras (para reforzar)**
- `T elMasFuerte()` en `Grupo`, y el método genérico `static <T> T elegirAlAzar(List<T> lista)`.
- El extra del Ejercicio 25: `Cofre<T extends Comerciable>`.
- 💀 `List<Personaje> personajes = guerreros;` (con `guerreros` declarado como `List<Guerrero>`). 📜 ¿Por qué no compila?
- `static int hpTotal(List<? extends Combatiente> grupo)`, más 💀 un `grupo.add(...)` adentro.
- 🔍 Verificá compilando el error del apunte de la cátedra con `Balde<Bebible>` y `Balde<? extends Bebible>`.
- 💀 `if (lista instanceof List<Guerrero>)`. 📜 Explicalo con *type erasure*.

### Ejercicio 41: El ranking de la taberna (Comparable y Comparator)
📖 [Comparable](apuntes/07-colecciones.md#comparable-el-orden-natural) · [Comparator](apuntes/07-colecciones.md#comparator-un-criterio-externo) · [Clase anónima](apuntes/07-colecciones.md#clase-interna-anónima) · [TreeSet y compareTo](apuntes/07-colecciones.md#-treeset-treemap-y-compareto)

**⭐ Fundamental (no saltear)**
- `Personaje implements Comparable<Personaje>`, por nivel. Ordená con `Collections.sort(grupo)`.
- Un `ComparadorPorHp` y ordená con él.
- Ordená "del más débil al más fuerte" con una **clase interna anónima**. (La vas a ver de nuevo en los listeners de Swing.)
- 📜 **Pregunta corta**: ¿qué diferencia hay entre `Comparable` y `Comparator`? ¿Qué devuelve `compareTo`?

**➕ Extras (para reforzar)**
- `ComparadorPorNombre`, la versión con lambda y `Collections.max(grupo, new ComparadorPorHp())`.
- 💀 Un `TreeSet<Personaje>` con dos del mismo nivel: 🎲 ¿qué `size()` da? Desempatá por nombre.
- 💀 Un `compareTo` por resta con `Integer.MIN_VALUE`. Arreglalo con `Integer.compare`.
- 📜 ¿Por qué un `Comparator` es un Strategy?

### Ejercicio 42: El archivista del gremio (búsqueda y ordenamiento)
📖 [Notación O](apuntes/07-colecciones.md#notación-o-orden-de-complejidad) · [Búsqueda lineal](apuntes/07-colecciones.md#búsqueda-lineal-on) · [Búsqueda binaria](apuntes/07-colecciones.md#búsqueda-binaria-olog-n) · [Burbuja](apuntes/07-colecciones.md#ordenamiento-burbuja-bubble-sort-on²) · [Inserción](apuntes/07-colecciones.md#ordenamiento-por-inserción-insertion-sort-on²) · [Estabilidad](apuntes/07-colecciones.md#terminología)

**⭐ Fundamental (no saltear)**
- Leé la sección de [búsqueda y ordenamiento](apuntes/07-colecciones.md#algoritmos-de-búsqueda-y-ordenamiento-curso-parte-2).
- 📜 **Pregunta corta**: ¿qué requisito tiene la búsqueda binaria y por qué es más rápida que la lineal?

**➕ Extras (para reforzar)**
- `buscarPorNombre` (lineal) y `buscarExperiencia` (binaria, con contador de comparaciones). 🎲 Comparaciones con 1.000 y 1.000.000 de elementos.
- 💀 Una búsqueda binaria sobre un arreglo desordenado.
- `static <T> void burbuja(T[] arreglo, Comparator<T> criterio)` y el ordenamiento por inserción.
- 🎲 **Estabilidad**: ordená por nombre y después por clase. ¿Siguen ordenados por nombre?
- 🎲 `get(i)` en `ArrayList` contra `LinkedList` con 50.000 elementos.

> **Checkpoint Acto X**: jerarquía del Collections Framework (`Map` no es `Collection`) · List, Set y Map, y sus implementaciones · programar contra la interfaz · raw types contra genéricos · wrappers y autoboxing · Iterator y `ConcurrentModificationException` · `<T extends X>` · `? extends` (para leer) · type erasure · Comparable contra Comparator · TreeSet usa `compareTo` · búsqueda lineal contra binaria · estabilidad · O(n), O(n²) y O(log n).

---

## ACTO XI: Los pergaminos de la biblioteca
*Flujos, archivos, consola, buffers, serialización, `RandomAccessFile` y las Actividades oficiales de E/S y de validación.*
📖 **Apunte**: [`apuntes/08-entrada-salida.md`](apuntes/08-entrada-salida.md)

Recordá las reglas de las Actividades: **nada de `System.out` dentro de los métodos de una librería** (salvo justificado con un comentario), **nombres que se documenten solos** y **excepciones propias**.

### Ejercicio 43: La crónica de la campaña (archivos de texto)
📖 [Reader y Writer](apuntes/08-entrada-salida.md#los-flujos-de-texto) · [Componer flujos](apuntes/08-entrada-salida.md#componer-flujos-los-flujos-se-enchufan-entre-sí) · [Abrir, usar y cerrar](apuntes/08-entrada-salida.md#abrir-usar-y-cerrar) · [try-with-resources](apuntes/08-entrada-salida.md#try-with-resources-java-7)

**⭐ Fundamental (no saltear)**
- `CronicaDeCampania` con `void registrar(String evento)` (agrega al final: `FileWriter` en modo *append* + `BufferedWriter`) y `List<String> leer()` (`BufferedReader` + `readLine()`), cerrando en el `finally`.
- `CronicaException`: **chequeada** y **siempre con la causa**.
- 📜 **Pregunta corta**: ¿por qué hay que cerrar los flujos y por qué el cierre va en el `finally`?

**➕ Extras (para reforzar)**
- 💀 Escribí sin cerrar ni hacer `flush()` y leé el archivo. 🎲 ¿Qué hay?
- 💀 `catch (IOException e)` antes de `catch (FileNotFoundException e)`.
- 🎲 `leer()` cuando el archivo no existe: ¿qué te llega y cuál es la causa?
- Reescribí `leer()` con try-with-resources.

### Ejercicio 44: El escriba de la taberna (consola)
📖 [Entrada y salida por consola](apuntes/08-entrada-salida.md#entrada-y-salida-por-consola) · [Leer de la consola](apuntes/08-entrada-salida.md#leer-de-la-consola)

**⭐ Fundamental (no saltear)**
- 📜 **Pregunta corta**: ¿qué son `System.in`, `System.out` y `System.err`? ¿Qué hace cada flujo en `new BufferedReader(new InputStreamReader(System.in))`?

**➕ Extras (para reforzar)**
- Un menú de consola para crear y listar aventureros, leyendo con `BufferedReader`.
- 💀 Ingresá `"tres"` como nivel: atrapá la `NumberFormatException` y volvé a pedir el dato.
- La ficha con `printf("%-12s nivel %2d  HP %3d%n", ...)` y los errores por `System.err`.

### Ejercicio 45: La biblioteca del escriba (ACTIVIDAD OFICIAL de la carpeta 08)
📖 [Consigna de la Actividad](apuntes/08-entrada-salida.md#la-actividad-de-la-materia-librería-de-entradasalida) · [Recetas básicas](apuntes/08-entrada-salida.md#recetas-básicas) · [La clase File](apuntes/08-entrada-salida.md#la-clase-file) · [Buffers](apuntes/08-entrada-salida.md#buffers-leer-de-a-lotes)

**⭐ Fundamental (no saltear)**
- En `dnd.io`, una librería con **copiar** (binario, con buffer), **leer texto** y **agregar texto** al final.
- Una excepción propia, `ArchivoException` (chequeada, con causa). **Ningún** `System.out` en la librería.
- 📜 **Pregunta corta**: ¿qué diferencia hay entre un flujo binario y uno de texto, y por qué `read()` devuelve `int`?

**➕ Extras (para reforzar)**
- La Actividad completa: **mover**, **borrar** y **leer binario** (`byte[]`), usando herencia, sobrecarga y polimorfismo (por ejemplo, `GestorDeArchivo` con `GestorDeTexto` y `GestorBinario`).
- Una jerarquía de excepciones: convertí el `false` de `delete()` y `renameTo()` en excepciones tuyas.
- 💀 Copiá con `write(buffer)` en lugar de `write(buffer, 0, leidos)` y compará los tamaños.
- 📜 ¿"Mover" es `renameTo()` o copiar y borrar?

### Ejercicio 46: Las runas de validación (ACTIVIDAD OFICIAL de la carpeta 06) 🎯
📖 [Consigna de la Actividad](apuntes/08-entrada-salida.md#la-otra-actividad-que-entra-en-este-acto-librería-de-validación-carpeta-06) · [Tus notas de excepciones](Otras%20notas,%20comparar.md#exceptions-in-java)

> 🎯 **Pieza del TP**: esta librería la vas a usar en cada formulario. Si podés, hacela directamente para los campos de tu TP.

**⭐ Fundamental (no saltear)**
- La clase `Validador` en `dnd.validacion`, con `validarTextoNoVacio`, `validarSoloLetras`, `validarRango(int valor, int minimo, int maximo, ...)` y `convertirAEntero(String)`, que traduce la `NumberFormatException`. Cada método recibe el nombre del campo para el mensaje.
- Una jerarquía: `ValidacionException` (chequeada) con `CampoVacioException`, `FueraDeRangoException` y `FormatoInvalidoException`.
- Un `main` que pruebe valores válidos e inválidos.
- 📜 **Pregunta corta**: ¿elegiste excepciones chequeadas o no chequeadas? Justificalo pensando en los formularios del TP.

**➕ Extras (para reforzar)**
- `validarPositivo` y `validarAlfanumerico`.
- Usá el `Validador` en el menú del Ejercicio 44.

### Ejercicio 47: Guardar la partida (serialización)
📖 [Serialización](apuntes/08-entrada-salida.md#serialización-guardar-objetos-enteros) · [Serializable](apuntes/08-entrada-salida.md#1-la-clase-tiene-que-implementar-serializable) · [transient](apuntes/08-entrada-salida.md#transient-lo-que-no-se-guarda) · [Apunte 00: igualdad e identidad](apuntes/00-igualdad-y-composicion.md#igualdad-e-identidad)

**⭐ Fundamental (no saltear)**
- `Partida` (con `List<Personaje>` y `int turnoActual`) y `GuardadoDePartida` con `guardar(Partida, String)` y `cargar(String)`, con `ObjectOutputStream` y `ObjectInputStream` y una excepción propia.
- 💀 Olvidate a propósito el `Serializable` en `Item`. ¿Qué excepción sale?
- 📜 **Pregunta corta**: ¿qué hace falta para que una clase sea serializable y qué significa `transient`?

**➕ Extras (para reforzar)**
- 🎲 ¿`original == cargada`? ¿Y `equals()` entre un personaje original y su versión cargada?
- `Dado` como `transient`: 🎲 ¿qué pasa al atacar después de cargar? Arreglalo.
- 🎲 ¿Se guarda el `static multiplicadorExperiencia`?
- 💀 Agregale un atributo a `Personaje` y cargá un archivo viejo, sin y con `serialVersionUID`.

### Ejercicio 48: El registro de héroes (RandomAccessFile)
📖 [RandomAccessFile](apuntes/08-entrada-salida.md#randomaccessfile-archivos-de-acceso-aleatorio)

**⭐ Fundamental (no saltear)**
- 📜 **Pregunta corta**: ¿qué es un `RandomAccessFile`, para qué sirve `seek()` y por qué los registros tienen que tener tamaño fijo?

**➕ Extras (para reforzar)**
- `heroes.dat` con registros de nombre (20 caracteres = 40 bytes), nivel y oro. Calculá dónde empieza el héroe 7.
- `escribir`, `leerNombre`, `leerOro` y `actualizarOro` con `seek()`.
- 💀 Un nombre de 25 caracteres sin recortar: 🎲 ¿qué le pasa al registro siguiente?

> **Checkpoint Acto XI**: entrada contra salida (desde el programa) · binario contra texto · por qué `read()` devuelve `int` · `File` no lee contenido · componer flujos · cerrar en `finally` y `flush()` · buffers (pros y contras) · `System.in`, `out` y `err` · `RandomAccessFile` y `seek()` · `Serializable`, `transient` y `serialVersionUID` · librerías sin consola y con excepciones propias.

---

## ACTO XII: Los archivos del gremio 🎯
*JDBC con H2, `PreparedStatement`, transacciones, DAO, diseño en capas y la Actividad oficial de base de datos.*
📖 **Apunte**: [`apuntes/09-jdbc-dao-capas.md`](apuntes/09-jdbc-dao-capas.md)

> 🎯 **Este acto construye la base de tu TP.** Si querés ahorrar tiempo, hacé los fundamentales directamente con **una entidad de tu TP** en lugar de `Personaje`.

Antes de empezar, agregá la dependencia de H2 al `pom.xml`, como dice [el apunte](apuntes/09-jdbc-dao-capas.md#h2-la-base-que-usa-la-cátedra), y dale a `Personaje` un atributo `int id`.

### Ejercicio 49: Primeros pasos en los archivos del gremio 🎯
📖 [Los 4 pasos](apuntes/09-jdbc-dao-capas.md#los-4-pasos-de-siempre) · [ResultSet](apuntes/09-jdbc-dao-capas.md#resultset-leer-los-resultados) · [SQLException](apuntes/09-jdbc-dao-capas.md#sqlexception) · [PreparedStatement](apuntes/09-jdbc-dao-capas.md#preparedstatement-la-forma-correcta-de-pasar-datos) · [Conexión Singleton](apuntes/09-jdbc-dao-capas.md#la-conexión-como-singleton)

**⭐ Fundamental (no saltear)**
- `ConexionDB` como **Singleton**, con `Connection conectar()`.
- Creá la tabla `PERSONAJE (ID INT PRIMARY KEY, NOMBRE VARCHAR(50), CLASE VARCHAR(20), NIVEL INT, HP INT, ORO INT)`.
- Insertá 3 personajes con **`PreparedStatement`**.
- Consultalos y **reconstruí** una `List<Personaje>` recorriendo el `ResultSet`.
- 📜 **Pregunta corta**: ¿cuáles son los 4 pasos para hablar con la base, y por qué se usa `PreparedStatement` en lugar de `Statement`?

**➕ Extras (para reforzar)**
- 🎲 ¿Qué devuelve `executeUpdate` en un `INSERT` y en un `UPDATE` de todos?
- 💀 `"org.h2.Drivr"`: ¿qué excepción sale y cuándo?
- 💀 Dos personajes con el mismo `ID`: imprimí `getErrorCode()` y `getSQLState()`.
- 💀 `D'Artagnan` insertado con `Statement`. 📜 ¿Qué es la inyección SQL?
- 🎲 `jdbc:h2:mem:...` contra `jdbc:h2:./datos/...`: ¿en cuál persisten los datos?

### Ejercicio 50: El DAO de los aventureros 🎯
📖 [El patrón DAO](apuntes/09-jdbc-dao-capas.md#el-patrón-dao-data-access-object) · [Reglas de un buen DAO](apuntes/09-jdbc-dao-capas.md#reglas-de-un-buen-dao)

**⭐ Fundamental (no saltear)**
- La interfaz `PersonajeDAO` con el **CRUD**: `crear`, `actualizar`, `borrar(int id)`, `buscar(int id)` y `listar()`.
- `DAOException`: **chequeada** y con causa.
- `PersonajeDAOH2`: con `PreparedStatement`, cerrando en el `finally`, traduciendo `SQLException` a `DAOException`.
- 📜 **Pregunta corta**: ¿qué problema resuelve el DAO, y por qué nunca devuelve un `ResultSet` ni tira `SQLException`?

**➕ Extras (para reforzar)**
- `PersonajeDAOMemoria` con un `Map<Integer, Personaje>`, y un solo `main` que funcione igual con las dos implementaciones.
- Un mensaje claro para el error 23505.
- `PersonajeDAOArchivo`, usando la serialización del Ejercicio 47.

### Ejercicio 51: La transacción del mercado
📖 [Transacciones](apuntes/09-jdbc-dao-capas.md#transacciones)

El mercader vende un item: hay que restarle el oro al comprador, sumárselo al vendedor y cambiarle el dueño al item (tabla `ITEM (ID, NOMBRE, PRECIO, DUENIO_ID)`). **Todo o nada.**

**⭐ Fundamental (no saltear)**
- `void vender(int idItem, int idComprador, int idVendedor)` con `setAutoCommit(false)`, `commit()` y `rollback()`.
- Agregá `CHECK (ORO >= 0)` y hacé que un aventurero sin oro intente comprar. Comprobá con un `SELECT` que **nada** cambió.
- 📜 **Pregunta corta**: ¿qué es una transacción y qué hacen `commit` y `rollback`?

**➕ Extras (para reforzar)**
- 💀 Repetí la prueba con `autoCommit` en `true`. ¿Qué quedó inconsistente?

### Ejercicio 52: Las tres capas del gremio 🎯
📖 [Diseño en capas](apuntes/09-jdbc-dao-capas.md#diseño-en-capas) · [Arquitectura en 3 capas](apuntes/09-jdbc-dao-capas.md#arquitectura-en-3-capas) · [Excepciones entre capas](apuntes/09-jdbc-dao-capas.md#el-rol-de-las-excepciones-entre-capas) · [Paquetes](apuntes/09-jdbc-dao-capas.md#cómo-queda-en-paquetes)

**⭐ Fundamental (no saltear)**
- Los paquetes `dnd.entidades`, `dnd.dao`, `dnd.servicio` y `dnd.ui`.
- `PersonajeService` recibe el `PersonajeDAO` **por constructor** y tiene las reglas de negocio: nombre obligatorio y solo con letras (con tu `Validador`), nivel de 1 a `NIVEL_MAXIMO` y sin nombres repetidos.
- `ServiceException` envuelve a `DAOException` y a `ValidacionException`.
- 💀 **Auditoría**: ¿hay algún `java.sql` fuera de `dao`? ¿Algún `System.out` o `JOptionPane` en `dao` o en `servicio`?
- 📜 **Pregunta corta**: ¿qué va en cada capa, y cómo viajan las excepciones de una a otra?

**➕ Extras (para reforzar)**
- La regla "no se puede borrar a un aventurero con oro".
- La interfaz de consola del Ejercicio 44, hablando solo con el servicio.
- 📜 Para cada regla, explicá por qué va en el servicio y no en el DAO ni en la pantalla.

### Ejercicio 53: El conjuro del archivista (ACTIVIDAD OFICIAL de la carpeta 09) 🎯
📖 [Consigna de la Actividad](apuntes/09-jdbc-dao-capas.md#la-actividad-de-la-materia-librería-de-utilidades-de-base-de-datos) · [Template Method](apuntes/05-patrones-de-diseno.md#template-method) · [Strategy](apuntes/05-patrones-de-diseno.md#strategy)

Tu `PersonajeDAOH2` repite en cada método: conectar, ejecutar, confirmar o deshacer, y cerrar.

**⭐ Fundamental (no saltear)**
- Una librería que maneje **conexión**, **transacción** y **ejecución**, sin repetir código. Elegí **un** enfoque:
  - **Template Method**: `OperacionDB<T>` abstracta, con `public final T ejecutar()` y un paso abstracto `protected abstract T hacer(Connection conexion) throws SQLException`.
  - **Strategy**: un `EjecutorDB` con `<T> T ejecutar(OperacionDB<T> operacion)`, donde `OperacionDB<T>` es una interfaz.
- Una jerarquía: `BaseDeDatosException` (chequeada) con `ConexionException` y `ConsultaException`. **No solo `RuntimeException`.**
- Refactorizá `PersonajeDAOH2` para usarla.
- 📜 **Pregunta corta**: ¿por qué elegiste ese patrón? ¿Qué parte del ritual queda fija y qué parte cambia?

**➕ Extras (para reforzar)**
- Rehacé la venta del Ejercicio 51 con tu librería.
- 📜 ¿Cuántas líneas te ahorraste? ¿Qué ventaja tiene el otro enfoque?

> **Checkpoint Acto XII**: JDBC como conjunto de interfaces (polimorfismo) · driver y `Class.forName` · `execute`, `executeUpdate` y `executeQuery` · recorrer un `ResultSet` · `PreparedStatement` e inyección SQL · `getErrorCode` · transacciones y autocommit · DAO (interfaz + implementaciones intercambiables) · un DAO no devuelve `ResultSet` ni tira `SQLException` · 3 capas · excepciones por capa · dónde van las reglas de negocio.

---

## ACTO XIII: La taberna se ilumina 🎯
*Swing: ventanas, componentes, layouts, menús, diálogos, JTable y la Actividad oficial de la grilla.*
📖 **Apunte**: [`apuntes/10-swing.md`](apuntes/10-swing.md)

> 🎯 **Las pantallas de tu TP salen de acá.** Los ejercicios 55, 57, 58 y 59 los podés hacer directo con una entidad de tu TP.

### Ejercicio 54: La puerta de la taberna (la primera ventana)
📖 [Una ventana básica](apuntes/10-swing.md#una-ventana-básica) · [Componentes y contenedores](apuntes/10-swing.md#componentes-y-contenedores) · [Las partes de una ventana](apuntes/10-swing.md#las-partes-de-una-ventana)

**⭐ Fundamental (no saltear)**
- Una ventana "La Taberna del Dragón" con un `JLabel`, un `JTextField` y un `JButton`, usando `pack()` y `EXIT_ON_CLOSE`.
- 📜 **Pregunta corta**: ¿qué es un componente y qué es un contenedor? ¿Por qué un `JPanel` puede ir dentro de otro?

**➕ Extras (para reforzar)**
- 🎲 Sin `setDefaultCloseOperation`, cerrá con la X: ¿terminó el programa?
- 🎲 `setVisible(true)` antes de agregar los componentes: ¿se ven?
- 📜 ¿Por qué la cátedra prefiere `pack()` a `setSize`? ¿Cuáles son los 4 contenedores de primer nivel?

### Ejercicio 55: Los planos del arquitecto (layouts) 🎯
📖 [Layout managers](apuntes/10-swing.md#layout-managers-cómo-se-acomodan-los-componentes) · [BorderLayout](apuntes/10-swing.md#borderlayout-los-5-puntos-cardinales) · [GridLayout](apuntes/10-swing.md#gridlayout-una-grilla-de-celdas-iguales) · [Combinar layouts](apuntes/10-swing.md#combinar-layouts) · [Componentes más usados](apuntes/10-swing.md#componentes-más-usados)

**⭐ Fundamental (no saltear)**
- **Dibujá el wireframe** primero. Después, la "Ficha de aventurero":
  - **NORTH**: el título.
  - **CENTER**: un formulario con `GridLayout` (nombre, clase en un `JComboBox`, nivel y HP).
  - **SOUTH**: Guardar y Cancelar, con `FlowLayout(FlowLayout.RIGHT)`.
- 📜 **Pregunta corta**: ¿qué hace un layout manager? ¿Cuáles estiran los componentes y cuáles respetan su tamaño?

**➕ Extras (para reforzar)**
- **EAST**: habilidades con `JCheckBox` en un `BoxLayout` vertical, y el alineamiento con `JRadioButton` y `ButtonGroup`.
- 🎲 Dos componentes en `CENTER`; un `JButton` directo en `SOUTH` (con el truco del panel auxiliar); 7 componentes en un `GridLayout(3, 2)`.
- 📜 ¿Por qué un layout manager es un Strategy?

### Ejercicio 56: El menú de la taberna
📖 [Barras de menú](apuntes/10-swing.md#barras-de-menú)

**⭐ Fundamental (no saltear)**
- Una `JMenuBar` con **Partida** (Nueva, Guardar y Salir) y **Aventureros** (Nuevo y Listar). Cada opción muestra un `JOptionPane`, y "Salir" cierra el programa.
- 📜 **Pregunta corta**: ¿cómo se arma un menú (barra, menú, ítem) y por qué se puede meter un menú dentro de otro?

**➕ Extras (para reforzar)**
- Un submenú Ayuda > Reglas, separadores, mnemónicos (Alt+P) y atajos (Ctrl+S y Ctrl+N).

### Ejercicio 57: Los mensajeros (JOptionPane) 🎯
📖 [Diálogos con JOptionPane](apuntes/10-swing.md#diálogos-con-joptionpane) · [El componente padre](apuntes/10-swing.md#el-componente-padre)

**⭐ Fundamental (no saltear)**
- En la ficha: **Guardar** con el nombre vacío valida con tu `Validador` y muestra un `ERROR_MESSAGE` con el mensaje de la excepción. **Cancelar** pregunta con `showConfirmDialog` antes de limpiar.
- 📜 **Pregunta corta**: ¿en qué capa van los `JOptionPane` y por qué?

**➕ Extras (para reforzar)**
- `showInputDialog` para el nombre: 🎲 ¿qué devuelve si cancelás?
- 🎲 Un mensaje con `this` y otro con `null` como padre: ¿dónde aparece cada uno?

### Ejercicio 58: El tablón de aventureros (JTable y TableModel) 🎯
📖 [JTable y TableModel](apuntes/10-swing.md#jtable-y-tablemodel-la-grilla) · [Armar tu TableModel](apuntes/10-swing.md#armar-tu-propio-tablemodel) · [Los fire...](apuntes/10-swing.md#los-fire-avisarle-a-la-tabla) · [Poner la tabla en pantalla](apuntes/10-swing.md#poner-la-tabla-en-pantalla)

**⭐ Fundamental (no saltear)**
- `PersonajeTableModel extends AbstractTableModel` sobre una `List<Personaje>`, con `setPersonajes`, `agregar` (con su `fire...`), `limpiar` y `getPersonajeEn(int fila)`.
- La `JTable` dentro de un **`JScrollPane`**.
- Un botón "Ver ficha" que use `getSelectedRow()` y maneje el -1.
- 📜 **Pregunta corta**: ¿por qué la `JTable` no guarda los datos? ¿Para qué sirven los `fire...`?

**➕ Extras (para reforzar)**
- 💀 La tabla sin `JScrollPane`. 💀 `agregar()` sin `fire...`.
- `setAutoCreateRowSorter(true)` y `getColumnClass()`.

### Ejercicio 59: El tablón del gremio (ACTIVIDAD OFICIAL de la carpeta 10) 🎯
📖 [Consigna de la Actividad](apuntes/10-swing.md#la-actividad-de-la-materia-llenar-una-grilla) · [La regla de oro](apuntes/10-swing.md#la-regla-de-oro-el-modelo-no-conoce-de-dónde-vienen-los-datos) · [Ojo con el código de referencia](apuntes/10-swing.md#-ojo-con-el-código-de-referencia)

**⭐ Fundamental (no saltear)**
- El tablón **carga los datos al mostrarse**, a través de tu `PersonajeService`.
- "Reclutar" agrega un aventurero autogenerado, guardándolo a través del servicio. "Limpiar" vacía la grilla.
- El `TableModel` **no conoce ningún DAO** ni ningún servicio. Los errores (`ServiceException`) se muestran con `JOptionPane`.
- 📜 **Pregunta corta**: ¿por qué el `TableModel` no debe conocer el DAO? ¿Qué pasa si cambiás H2 por memoria?

**➕ Extras (para reforzar)**
- Hacé el cambio de DAO en una línea y comprobá que la pantalla no se entera.
- 📜 ¿Qué regla de la Actividad no cumple el `UsuarioTableModel` de `TP10`?

> **Checkpoint Acto XIII**: AWT contra Swing · componente contra contenedor (anidar) · heavyweight contra lightweight · `pack()`, `setVisible()` y `setDefaultCloseOperation()` · Flow, Border, Grid y Box (cuáles estiran) · `JMenuBar`, `JMenu`, `JMenuItem` y submenús · tipos de `JOptionPane` y el padre (`this` o `null`) · `TableModel` y los `fire...` · `JScrollPane` · el modelo no conoce el almacenamiento.

---

## ACTO XIV: El orden de la taberna 🎯
*Eventos, listeners, Adapters, el controlador de pantallas, la reutilización de formularios y el CRUD completo.*
📖 **Apunte**: [`apuntes/11-eventos-y-arquitectura-swing.md`](apuntes/11-eventos-y-arquitectura-swing.md)

> 🎯 **Este acto es el esqueleto de tu TP**, y el Ejercicio 65 tiene la misma consigna que el 2º parcial.

### Ejercicio 60: Tres formas de escuchar
📖 [Eventos y Delegation Event Model](apuntes/11-eventos-y-arquitectura-swing.md#eventos) · [Listener regular](apuntes/11-eventos-y-arquitectura-swing.md#forma-1-el-panel-es-el-listener-listener-regular) · [Listener anónimo](apuntes/11-eventos-y-arquitectura-swing.md#forma-2-listener-anónimo) · [Lambda](apuntes/11-eventos-y-arquitectura-swing.md#forma-3-lambda-java-8)

Un panel de combate con los botones **Atacar**, **Defender** y **Huir**, y un `JLabel` con el resultado.

**⭐ Fundamental (no saltear)**
- Hacelo dos veces: **regular** (el panel `implements ActionListener`, con `e.getSource() == ...`) y **anónimo o lambda** (un listener por botón).
- 📜 **Pregunta corta**: ¿qué es el Delegation Event Model y qué es un listener? ¿Por qué `getSource()` se compara con `==`?

**➕ Extras (para reforzar)**
- La tercera versión, `getActionCommand()` y `getWhen()`.
- 💀 Sin `addActionListener`. 💀 `this` dentro de la anónima en un `JOptionPane` (arreglalo con `Panel.this`).
- 📜 Agregá un cuarto botón en las tres versiones: ¿en cuál tocaste más?
- 📜 ¿Qué pasa en compilación y qué en ejecución al hacer clic?

### Ejercicio 61: El mismo conjuro en el menú y en el botón
📖 [Reutilizar el mismo evento](apuntes/11-eventos-y-arquitectura-swing.md#reutilizar-el-mismo-evento-en-el-menú-y-en-el-botón)

**⭐ Fundamental (no saltear)**
- Un botón "Guardar" y el ítem de menú Partida > Guardar comparten **un solo** `ActionListener`.
- 📜 **Pregunta corta**: ¿qué ganás respecto de copiar el código? (Varios TPs lo piden como adicional.)

**➕ Extras (para reforzar)**
- Que el listener use tu `GuardadoDePartida` del Ejercicio 47, más el atajo Ctrl+S.

### Ejercicio 62: El ojo del contemplador (otros listeners y Adapters)
📖 [Otros listeners y los Adapters](apuntes/11-eventos-y-arquitectura-swing.md#otros-listeners-y-los-adapters)

**⭐ Fundamental (no saltear)**
- Con un **`WindowAdapter`** y `DO_NOTHING_ON_CLOSE`: al cerrar la ventana, preguntá "¿Abandonar la partida?".
- 📜 **Pregunta corta**: ¿qué es una clase Adapter y qué tiene que ver con las clases abstractas que implementan una interfaz?

**➕ Extras (para reforzar)**
- El botón que se pone rojo con el mouse encima: con `MouseListener` completo y después con `MouseAdapter`.
- Doble clic en una fila del tablón para ver la ficha (`getClickCount() == 2`).
- Un `ListSelectionListener` que muestre el seleccionado.

### Ejercicio 63: El mapa de la taberna (controlador de pantallas) 🎯
📖 [El controlador de pantallas](apuntes/11-eventos-y-arquitectura-swing.md#arquitectura-de-una-aplicación-swing-el-controlador-de-pantallas) · [El código](apuntes/11-eventos-y-arquitectura-swing.md#el-código) · [validate y repaint](apuntes/11-eventos-y-arquitectura-swing.md#reemplazar-el-contenido-remove-add-validate-y-repaint) · [Pasar datos](apuntes/11-eventos-y-arquitectura-swing.md#pasar-datos-entre-pantallas)

**⭐ Fundamental (no saltear)**
- Una sola ventana con un `PanelManager` y tres pantallas (`JPanel`): `PanelInicio`, `PanelListaAventureros` (el tablón del 59) y `PanelFormularioAventurero`.
- **Ninguna pantalla conoce a otra**: todas hablan con el manager.
- "Editar" lleva al formulario **precargado**: `manager.mostrarEdicion(personaje)`.
- 📜 **Pregunta corta**: ¿qué problema resuelve el controlador de pantallas? ¿Para qué sirven `validate()` y `repaint()`?

**➕ Extras (para reforzar)**
- 💀 Sin `validate()` ni `repaint()`: ¿qué ves al navegar?
- 📜 Contá las referencias entre pantallas con manager y sin manager.
- 📜 ¿Por qué el manager **tiene un** `JFrame` en vez de **ser** uno? (Mirá el `Controlador` de `TP11`.)

### Ejercicio 64: El molde de los formularios (reutilización) 🎯
📖 [Reutilización de código en pantallas](apuntes/11-eventos-y-arquitectura-swing.md#reutilización-de-código-en-pantallas) · [La técnica del apunte](apuntes/11-eventos-y-arquitectura-swing.md#la-técnica-del-apunte) · [Métodos abstractos en el constructor](apuntes/11-eventos-y-arquitectura-swing.md#-cuidado-llamar-métodos-abstractos-desde-el-constructor-del-padre) · [Bugs del apunte](apuntes/11-eventos-y-arquitectura-swing.md#-ojo-con-el-código-de-los-apuntes-tiene-bugs)

**⭐ Fundamental (no saltear)**
- Hacé el **wireframe** primero.
- `BotoneraPanel` reutilizable, `CamposPanel` abstracta y `AbstractPantallaAltaPanel` abstracta (arma la pantalla y registra los eventos), con dos pantallas concretas: **`PantallaAltaAventurero`** y **`PantallaAltaItem`**.
- 📜 **Pregunta corta**: ¿qué patrón es `AbstractPantallaAltaPanel`? ¿Cuál es el esqueleto y cuáles son los pasos que completan las hijas?

**➕ Extras (para reforzar)**
- 💀 Reproducí el bug del apunte (`armarPantallaPanel()` llamado dos veces): 🎲 ¿cuántas filas se guardan?
- 💀 `private JTextField nombreTxt = null;` en la hija: 🎲 ¿qué pasa? Explicalo con el orden de los constructores.
- 📜 ¿Cuántas líneas tiene `PantallaAltaItem`, y cuántas tendría sin la clase abstracta?

### Ejercicio 65: El ensayo general (CRUD completo, como en el 2º parcial) 🎯
📖 [Cómo encaja todo](apuntes/11-eventos-y-arquitectura-swing.md#cómo-encaja-todo-la-forma-del-tp) · [Excepciones entre capas](apuntes/09-jdbc-dao-capas.md#el-rol-de-las-excepciones-entre-capas)

> **Esta es la consigna del 2º parcial**: *"tomando una única entidad, un CRUD completo, incluyendo manejo de excepciones y pantallas en Swing"*. Si tu TP ya tiene esto, **usá este ejercicio como checklist de tu TP**.

**⭐ Fundamental (no saltear)**
- **Listar**, **crear**, **editar** (precargado) y **borrar** (con confirmación), con las validaciones mostradas en pantalla.
- Arquitectura: `PanelManager` → pantallas → servicio → DAO → H2.
- **Checklist de la cátedra**:
  - [ ] Ningún `System.out` en servicio ni en DAO.
  - [ ] Ningún `JOptionPane` fuera de las pantallas.
  - [ ] Ningún `java.sql` fuera del DAO.
  - [ ] Nombres que se documentan solos (nada de `x`, `nom` o `aux2`).
  - [ ] Las excepciones viajan con su causa y se traducen en cada capa.
  - [ ] Las pantallas no se conocen entre sí.
  - [ ] El `TableModel` no conoce el DAO.
- 📜 **Pregunta corta**: explicá en voz alta, como en el oral, el recorrido de un clic en "Guardar": del listener a la base y de vuelta, con un error de validación.

**➕ Extras (para reforzar)**
- Repetí el CRUD para `Item`, reutilizando todo lo que puedas.

> **Checkpoint Acto XIV**: evento (primer y segundo plano) · Delegation Event Model · listener y callback · regular, anónimo y lambda · `getSource()` con `==` · `this` en la anónima · Adapters · controlador de pantallas (Mediator) · `validate()` y `repaint()` · pasar datos por el manager · formularios reutilizables (Template Method) · wireframing · CRUD por capas.

---

## ACTO XV: La mazmorra despierta
*Threads: crear y lanzar, interferencia, sincronización, deadlock, `wait` y `notify`, Singleton seguro y Swing.*
📖 **Apunte**: [`apuntes/12-threads.md`](apuntes/12-threads.md)

### Ejercicio 66: Los goblins patrulleros
📖 [Qué es un thread](apuntes/12-threads.md#la-base-qué-es-un-thread) · [Crear un thread](apuntes/12-threads.md#crear-un-thread-dos-formas) · [start y no run](apuntes/12-threads.md#-start-y-no-run) · [Métodos útiles](apuntes/12-threads.md#métodos-útiles)

**⭐ Fundamental (no saltear)**
- `Patrulla implements Runnable`: 5 rondas con `Thread.sleep(200)`, imprimiendo el nombre del thread. Lanzá 3 y esperalas con `join()`.
- 💀 Cambiá `start()` por `run()`. ¿Qué cambia?
- 📜 **Pregunta corta**: ¿qué diferencia hay entre `start()` y `run()`? ¿Por qué se prefiere `Runnable` a `extends Thread`?

**➕ Extras (para reforzar)**
- 🎲 Corrélo 3 veces: ¿el orden es siempre el mismo?
- 💀 `start()` dos veces sobre el mismo `Thread`.
- La versión con `extends Thread`.

### Ejercicio 67: La tesorería del gremio (interferencia y sincronización)
📖 [Interferencia entre threads](apuntes/12-threads.md#problema-1-interferencia-entre-threads) · [Métodos sincronizados](apuntes/12-threads.md#métodos-sincronizados) · [Bloques sincronizados](apuntes/12-threads.md#bloques-sincronizados) · [Atómicas y volatile](apuntes/12-threads.md#operaciones-atómicas-y-volatile)

**⭐ Fundamental (no saltear)**
- Una `Tesoreria` con `int oro`: un thread deposita 100.000 veces (`oro++`) y otro retira 100.000 veces. 🎲 ¿Cuánto queda? Corrélo varias veces.
- Arreglalo con `synchronized`.
- 📜 **Pregunta corta**: ¿por qué `oro++` no es seguro entre threads, y qué hace `synchronized`?

**➕ Extras (para reforzar)**
- 💀 Probá arreglarlo solo con `volatile`.
- Agregá `gemas`, con dos objetos lock distintos.
- Rehacelo con `AtomicInteger`.

### Ejercicio 68: El intercambio maldito (deadlock)
📖 [Deadlock](apuntes/12-threads.md#deadlock-bloqueo-mutuo) · [Locks](apuntes/12-threads.md#locks-cerrojos) · [Starvation](apuntes/12-threads.md#starvation-inanición) · [Livelock](apuntes/12-threads.md#livelock)

**⭐ Fundamental (no saltear)**
- Leé el ejemplo de [deadlock](apuntes/12-threads.md#deadlock-bloqueo-mutuo) del apunte.
- 📜 **Pregunta corta**: ¿qué es un deadlock y cómo se evita? ¿En qué se diferencia de la starvation y del livelock?

**➕ Extras (para reforzar)**
- Dos aventureros con `synchronized intercambiarCon(otro)` en dos threads: 🎲 ¿termina el programa?
- Arreglalo tomando los locks siempre en el mismo orden.

### Ejercicio 69: El yunque del herrero (wait y notify)
📖 [Comunicación entre threads](apuntes/12-threads.md#comunicación-entre-threads-wait-notify-y-notifyall) · [Reglas](apuntes/12-threads.md#las-reglas-preguntas-seguras-de-final) · [Productor-consumidor](apuntes/12-threads.md#productor-consumidor)

**⭐ Fundamental (no saltear)**
- El `Yunque` del apunte, un `Herrero` que forja 6 armas y un `Aventurero` que las retira, con `wait()` y `notifyAll()`.
- 📜 **Pregunta corta**: ¿por qué `wait()` va dentro de `synchronized` y dentro de un `while`? ¿Qué diferencia hay entre `wait()` y `sleep()`?

**➕ Extras (para reforzar)**
- La versión con busy loop, contando las vueltas.
- 💀 `wait()` fuera de `synchronized`. 💀 `if` en vez de `while` con dos aventureros.
- 📜 `notify()` contra `notifyAll()`.

### Ejercicio 70: El DM es único, incluso entre threads
📖 [Apunte 05: Singleton, conclusiones](apuntes/05-patrones-de-diseno.md#conclusiones-y-problemas) · [Métodos sincronizados](apuntes/12-threads.md#métodos-sincronizados) · [Atómicas y volatile](apuntes/12-threads.md#operaciones-atómicas-y-volatile)

**⭐ Fundamental (no saltear)**
- 📜 **Pregunta corta**: ¿por qué un Singleton lazy puede crear dos instancias con threads, y cuáles son las tres soluciones del apunte?

**➕ Extras (para reforzar)**
- Con un contador de instancias y un `sleep` en el constructor, lanzá 10 threads contra `getInstance()`: 🎲 ¿cuántas se crean?
- Arreglalo con `synchronized`, con eager y con double-checked locking + `volatile`.

### Ejercicio 71: La taberna no se congela (threads y Swing) 🎯
📖 [Threads y Swing](apuntes/12-threads.md#threads-y-swing)

**⭐ Fundamental (no saltear)**
- Un botón que hace `Thread.sleep(5000)` en el `actionPerformed`: 💀 ¿qué le pasa a la ventana?
- Arreglalo: el trabajo en otro thread, y la actualización del `JLabel` con `SwingUtilities.invokeLater(...)`.
- 📜 **Pregunta corta**: ¿por qué se congela la ventana y por qué no se toca un componente desde otro thread?

**➕ Extras (para reforzar)**
- Rehacelo con `SwingWorker` y una `JProgressBar`.

> **Checkpoint Acto XV**: thread, main-thread y current-thread · `Runnable` contra `extends Thread` · `start()` contra `run()` · `sleep` y `join` · no determinismo · interferencia y condición de carrera · ocurre-antes-de · `synchronized` y locks (de quién es el lock) · bloques sincronizados · reentrancia · `volatile` no alcanza para `c++` · deadlock, starvation y livelock · bloque protegido, `wait`, `notify` y `notifyAll` (en un `while` y dentro de `synchronized`) · Singleton seguro · EDT.

---

## 🐉 JEFE FINAL: La Crónica del Dragón

> **La construcción es ➕ extra; la defensa es ⭐ fundamental.**
> - Para el final, **tu TP reemplaza al Jefe Final**: no hace falta construir esta aplicación.
> - Lo que **no** te podés saltear es la [defensa oral](#-la-defensa-oral-fundamental-aplicada-a-tu-tp), aplicada a **tu TP**.
> - Si te sobra tiempo después del final, construir la Crónica del Dragón es la mejor práctica de toda la materia.

### ➕ La aplicación (extra)

Una aplicación de escritorio para el Dungeon Master: **gestiona la campaña** (aventureros, items, misiones y el bestiario) y **resuelve combates por turnos**. Tiene 5 entidades: `Personaje` (con su jerarquía), `Monstruo` (con la suya), `Item`, `Mision` y `Combate` (el registro de cada combate resuelto).

**Etapa 1: el modelo (Actos I a X).** 📖 [Tu resumen](Otras%20notas,%20comparar.md) · [Apunte 00](apuntes/00-igualdad-y-composicion.md) · [Apunte 05](apuntes/05-patrones-de-diseno.md) · [Apunte 07](apuntes/07-colecciones.md)
1. **Jerarquías**: `Personaje` (abstracta) → `Guerrero`, `Picaro` y `Lanzador` (abstracta) → `Mago` y `Clerigo`. `Monstruo` (abstracta) → `Goblin`, `Dragon` y `Dracolich`.
2. **`Combatiente`**: la interfaz de todo lo que pelea, con `getNombre()`, `getHp()`, `estaVivo()`, `recibirDanio(int)` y `Accion elegirAccion(Grupo<? extends Combatiente> enemigos)`.
3. **Strategy**: `FormaDeAtacar` y `EstrategiaDeTirada`, intercambiables durante el combate.
4. **State**: los estados del `Picaro`, y `Aturdido` y `Envenenado` para cualquier combatiente (sin repetir código).
5. **Template Method**: el turno de cualquier combatiente con un esqueleto `final` y hooks.
6. **Igualdad**: `equals()` y `hashCode()` en `Item` y en `Personaje` (por `id`).
7. **Colecciones**: `Grupo<T extends Combatiente>`, el bestiario en un `Map`, el inventario en un `Map<Item, Integer>` y un ranking con `Comparable` y dos `Comparator`.
8. **Regla de oro**: el combate **no usa `instanceof` ni casteos**.
9. **Encapsulamiento**: nada público salvo constantes, y nada de setters de HP.

**Etapa 2: la persistencia (Actos XI y XII).** 📖 [Apunte 08](apuntes/08-entrada-salida.md) · [Apunte 09](apuntes/09-jdbc-dao-capas.md)

10. DAOs de `Personaje`, `Item` y `Mision` sobre H2, usando tu librería del Ejercicio 53.
11. Un `PersonajeDAO` alternativo (en memoria o en archivo), intercambiable en una línea.
12. Transacciones: la compra al mercader y el reparto de la recompensa de una misión.
13. La crónica de cada combate en texto, exportable con tu librería de E/S, y guardar y cargar el combate con serialización.
14. Capas y excepciones (`DAOException` → `ServiceException` → `JOptionPane`), con las reglas de negocio en los servicios.
15. Todo dato del usuario pasa por tu `Validador`.

**Etapa 3: la interfaz (Actos XIII y XIV).** 📖 [Apunte 10](apuntes/10-swing.md) · [Apunte 11](apuntes/11-eventos-y-arquitectura-swing.md)

16. Una sola ventana con `PanelManager`.
17. CRUD de aventureros y de items con formularios reutilizables, y el tablón desacoplado del almacenamiento.
18. Una pantalla de misiones.
19. Una pantalla de combate: dos tablas, los botones de acción y la crónica en vivo.
20. Menú y botones con el mismo listener, mnemónicos y atajos.
21. Diálogos para errores, confirmaciones y resultados.

**Etapa 4: la mazmorra despierta (Acto XV).** 📖 [Apunte 12](apuntes/12-threads.md)

22. Los monstruos juegan su turno en otro thread, y la ventana nunca se congela.
23. `DungeonMaster` y `ConexionDB` como Singletons seguros para threads.
24. Un autoguardado periódico, sincronizado sin deadlocks.

### ⭐ La defensa oral (fundamental, aplicada a TU TP)

Respondé en voz alta, con **el código de tu TP** abierto, como el día del final:
1. ¿Dónde usaste **herencia**, dónde **interfaces** y dónde **composición**? Justificá cada una.
2. ¿Dónde hay **agregación** y dónde **composición**?
3. ¿Qué **patrones** aparecen en tu TP? ¿Qué problema resuelve cada uno?
4. ¿Usás `instanceof` o casteos en tu lógica? Si es así, ¿qué método le falta al contrato para no necesitarlos?
5. **La prueba de la entidad nueva**: si mañana te piden una entidad o un tipo nuevo, ¿cuántas clases **creás** y cuántas **modificás**?
6. Si cambiaras H2 por archivos, ¿qué clases tocarías?
7. Seguí el recorrido completo de un clic en "Guardar": del listener a la base, y de vuelta, con una excepción.
8. ¿Qué acoplamiento evitaste en el `TableModel`? ¿Y en las pantallas?
9. ¿Qué excepciones son chequeadas y cuáles no? ¿Por qué?
10. ¿Dónde están tus reglas de negocio y por qué ahí?
11. ¿Cómo se evalúan el **acoplamiento** y la **cohesión** en tu diseño? Mostrá un ejemplo de cada uno.
12. ¿Qué mejorarías si tuvieras una semana más?

---

## ⚠️ Correcciones a tus notas

Al leer tu resumen encontré algunas cosas que conviene corregir antes del final:

1. **La sobrecarga se resuelve en compilación, no "en runtime"** (sección de constructores). El compilador elige qué constructor o método sobrecargado usar según los tipos *declarados* de los argumentos. Lo que se decide en ejecución es qué **sobreescritura** corre (dynamic binding).
2. **"Existen casos donde Java no pasa objetos por valor de referencia"**: no. Los primitivos se copian, y en los objetos siempre se copia la referencia. No hay excepciones; el ejercicio 7 lo demuestra.
3. **`CustomCodeException extends Throwable`**: debería ser `extends Exception` (checked) o `extends RuntimeException` (unchecked). Extender `Throwable` directamente no se hace. Ese constructor además asigna `this.code = code` sin recibir `code`.
4. **`throws new CustomCodeException(...)`** dentro de un `catch`: es `throw` (la acción). `throws` va en la firma del método.
5. **En el ejemplo de `Elegante`, `System.out.println(e)`** no imprime "abrigo...". Llama a `toString()`. Debería ser `System.out.println(e.vestir())`.
6. **`Perro.ladrar()` que hace `return super.ladrar();`** en una clase sin padre explícito no compila, porque `Object` no tiene `ladrar()`.
7. **Dynamic binding**: no es "lo que se observa cuando falla un casteo". Es que en ejecución se elige el método según el **objeto real** y no según el tipo de la referencia. La `ClassCastException` es otra cosa: un casteo que el compilador permitió pero que el objeto real no cumple.
8. **Constantes**: un `static final` con un valor literal se fija en compilación, pero un `static final` también puede inicializarse en ejecución (por ejemplo, en un bloque `static`). Lo esencial es que no se puede reasignar.
9. **Garbage collection** quedó como "TO_DO". Repasá al menos qué hace que un objeto sea elegible para el recolector: que no quede ninguna referencia que llegue a él. Podés probarlo en el ejercicio 6: ¿qué pasa con la primera `Arma` si no queda ninguna variable apuntándole?
