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
- `Cofre<Arma> armero`, `Cofre<PocionDeVuelo> botiquin`, `Cofre<Integer> tesoro` (monedas de oro).
- 💀 Intentá `armero.guardar(new PocionDeVuelo())`. ¿En qué momento se detecta el error, en compilación o en ejecución?
- Mostrá que `armero.abrir().getDanio()` funciona **sin casteo**.
- **Versión sin genéricos**: hacé `CofreViejo` con `Object`. Mostrá que tenés que castear y que podés recibir una `ClassCastException` en ejecución. 📜 ¿Qué problema resuelven los genéricos?
- **Extra**: `Cofre<T extends Comerciable>`, con un método `int valor()` que llame a `getPrecio()` sobre el contenido.

> **Checkpoint Acto VII**: clase abstracta vs concreta · método abstracto · clases abstractas intermedias · interfaz como contrato · `implements` múltiple · polimorfismo con parámetros y arreglos · genéricos.

---

## ACTO VIII: El espejo y el arsenal
*Igualdad e identidad, `equals` y `hashCode`, el caso Zoo virtual y composición sobre herencia.*
📖 **Apunte**: [`apuntes/00-igualdad-y-composicion.md`](apuntes/00-igualdad-y-composicion.md)

Hacé los mains de este acto en `Main8`, `Main9`, etc.

### Ejercicio 26: Los gemelos de la armería 🎲
📖 [Igualdad e identidad](apuntes/00-igualdad-y-composicion.md#igualdad-e-identidad) · [Receta de equals](apuntes/00-igualdad-y-composicion.md#la-versión-bien-hecha-de-equals-la-que-genera-el-ide) · [Dónde aparece equals](apuntes/00-igualdad-y-composicion.md#dónde-aparece-equals-sin-que-lo-llames)
Antes de tocar nada, en un `main` nuevo:
```java
Item antorcha1 = new Item("Antorcha", 1, 0.5f);
Item antorcha2 = new Item("Antorcha", 1, 0.5f);
Item antorcha3 = antorcha1;
```
- 🎲 Predecí `true` o `false` para `antorcha1 == antorcha2`, `antorcha1 == antorcha3`, `antorcha1.equals(antorcha2)` y `antorcha1.equals(antorcha3)`. ¿Cuántos objetos `Item` hay en memoria?
- 🎲 Tu `Mochila.removeItem()` usa `items.indexOf(item)`. Guardá `antorcha1` en una mochila y después hacé `mochila.removeItem(new Item("Antorcha", 1, 0.5f))`. ¿Se saca la antorcha? Predecí, ejecutá `listarItems()` y explicá qué método llama `indexOf()` por dentro.
- 📜 **Decisión de negocio**: en tu juego, ¿cuándo son iguales dos `Item`? ¿Dos antorchas con distinto `valor` son la misma? ¿Y una "Antorcha" de peso 1 y otra de peso 2? Elegí un criterio y justificalo en un comentario arriba del `equals()`.
- Implementá `equals()` en `Item` **a mano**, siguiendo los 4 pasos de la receta del apunte (identidad, `null` y clase, casteo y atributos). Volvé a correr las predicciones y la mochila.
- 🎲 Strings:
  ```java
  String a = "Excalibur";
  String b = "Excalibur";
  String c = new String("Excalibur");
  ```
  Predecí `a == b`, `a == c` y `a.equals(c)`.
- 💀 Cambiá a propósito tu `equals()` para que compare `nombre` con `==`. Encontrá un caso en el que dos items con el mismo nombre den `false`. (Pista: usá `new String(...)` para armar el nombre.) Después dejalo bien.

### Ejercicio 27: El impostor de la forja 💀
📖 [La trampa de la firma](apuntes/00-igualdad-y-composicion.md#-la-trampa-de-la-firma-equalscaja-otra) · [Sobrecarga (tus notas)](Otras%20notas,%20comparar.md#sobrecarga--overloading)
En `Arma`, escribí este equals **sin** `@Override`:
```java
public boolean equals(Arma otra) {
    return this.tipo.equals(otra.tipo) && this.danio == otra.danio;
}
```
- 🎲 Con `Arma a1 = new Arma("Hacha", 8)`, `Arma a2 = new Arma("Hacha", 8)` y `Object o = a2`, predecí `a1.equals(a2)` y `a1.equals(o)`. Son el mismo objeto: ¿por qué dan distinto?
- 🎲 Armá un `List<Arma> armero` con `a1` adentro. Predecí `armero.contains(new Arma("Hacha", 8))`.
- Agregale `@Override` arriba del método y leé el error del compilador.
- 📜 Explicá lo que pasó con las palabras **firma**, **sobrecarga** y **sobreescritura**. ¿En qué momento se elige cuál de los dos `equals` se ejecuta? (Conectalo con el Ejercicio 13 y con la corrección 1 de tus notas.)
- Arreglalo: `equals(Object)` con la receta completa y `@Override`.

### Ejercicio 28: El registro del botín
📖 [hashCode](apuntes/00-igualdad-y-composicion.md#hashcode-el-compañero-obligatorio) · [Las reglas](apuntes/00-igualdad-y-composicion.md#las-reglas-el-contrato-de-equals-y-hashcode) · [Sin hashCode](apuntes/00-igualdad-y-composicion.md#qué-pasa-si-hago-equals-y-me-olvido-del-hashcode)
El DM lleva un registro de botín **sin repetidos**: `Set<Item> botin = new HashSet<>();`
- 🎲 Con `equals()` hecho pero **sin** `hashCode()`, agregá dos antorchas iguales. Predecí `botin.size()`.
- Implementá `hashCode()` **a mano** con el 31, usando exactamente los mismos atributos que tu `equals()`. (Ojo: `valor` es `float`; podés usar `Float.hashCode(valor)`.) Volvé a medir el `size()`.
- 💀 **Regla rota**: hacé que tu `hashCode()` use un atributo que el `equals()` **no** usa. Encontrá dos items iguales según `equals()` con distinto hash. ¿Qué regla se rompió? ¿Qué hace el `HashSet`? Después dejalo bien.
- 💀 **La llave que cambia**: agregale a `Item` un `setNombre()` ("el herrero le graba un nombre nuevo"). Guardá un item en el `HashSet`, cambiale el nombre y preguntá `botin.contains(eseMismoItem)`. 🎲 Predecí. Explicalo con los cajones del apunte. 📜 ¿Qué conclusión sacás sobre los atributos que conviene usar en `equals()` y `hashCode()`?
- Escribí `static void verificarContrato(Object a, Object b, Object c)`, que imprima si se cumplen la reflexividad, la simetría, la transitividad, `a.equals(null) == false` y "si `a.equals(b)`, entonces tienen el mismo hash". Probalo con tus items.
- **Extra**: reescribí `equals()` y `hashCode()` con `Objects.equals(...)` y `Objects.hash(...)`. Comparalo con tu versión a mano.
- **Extra 💀 (simetría)**: hacé `ArmaMagica extends Arma` con un `int bonus`. En `Arma`, cambiá el chequeo de `getClass()` por `if (!(o instanceof Arma)) return false;`. En `ArmaMagica`, sobreescribí `equals()` para que también compare el `bonus`. Con `espada = new Arma("Espada", 8)` y `espadaMagica = new ArmaMagica("Espada", 8, 2)`, compará `espada.equals(espadaMagica)` con `espadaMagica.equals(espada)`. ¿Qué regla se rompió? 📜 ¿Por qué la receta del IDE usa `getClass()`?

### Ejercicio 29: El Dracolich (el ornitorrinco de la mazmorra)
📖 [Caso Zoo virtual](apuntes/00-igualdad-y-composicion.md#caso-zoo-virtual-cuando-la-jerarquía-no-alcanza) · [Intento 3: interfaces](apuntes/00-igualdad-y-composicion.md#intento-3-interfaces)
El bestiario crece. Hay **bestias**: `Lobo`, y tu `Dragon` y tu `Grifo`. Comen, cazan y tienen crías. Y hay **no-muertos**: `Esqueleto` y `Zombi`. Vuelven a levantarse con `resucitar()` y el sol los daña con `quemarseAlSol()`, que devuelve el daño recibido.

Entonces aparece el **Dracolich**, un dragón no-muerto: vuela, lanza aliento de fuego y caza como un dragón, pero también resucita y se quema al sol.

1. **Intento 1, subir el método**: poné `resucitar()` y `quemarseAlSol()` en `Monstruo`. ¿Cuántas implementaciones vacías (o que tiran excepción) tuviste que escribir? 📜 Citá la frase del apunte sobre las operaciones que no hacen nada.
2. **Intento 2, instanceof por especie**: volvé atrás. Escribí `static int amanecer(Monstruo[] horda)`, que devuelva el daño total que causa el sol, preguntando `instanceof Esqueleto`, `instanceof Zombi` e `instanceof Dracolich`. Ahora agregá un `Vampiro`. ¿Cuántos lugares del código tuviste que tocar?
3. **Intento 3, interfaces**: creá la interfaz `NoMuerto` con `resucitar()` y `quemarseAlSol()`. Implementala así:
   - `Esqueleto` y `Zombi` extienden `Monstruo` e implementan `NoMuerto`.
   - `Dracolich extends Dragon implements NoMuerto`. Fijate todo lo que hereda gratis de `Dragon`, incluidos `Volador` y `Lanzahechizos`.
   - Reescribí `amanecer()` con un solo `instanceof NoMuerto`. Agregá el `Vampiro`: ¿tocaste `amanecer()`?
- 🎲 `Monstruo m = new Dracolich();` ¿Compila `m.volar(10)`? ¿Y `((Volador) m).volar(10)`? ¿Y `((NoMuerto) m).resucitar()`?
- 📜 El apunte dice que esta solución "no es la ideal". ¿Qué le sigue faltando? Leé el requisito 9 del Jefe Final: ¿cómo se resolvería `amanecer()` sin `instanceof`?
- 📜 **Debate**: alguien propone poner en `Monstruo` un método concreto `int reaccionarAlSol()` que devuelve 0, y que solo lo sobreescriban los no-muertos. ¿Eso es una "implementación vacía" de las que critica el apunte, o es un comportamiento legítimo ("al lobo el sol no le hace nada")? Argumentá las dos posturas y elegí una.

### Ejercicio 30: El arsenal intercambiable (composición sobre herencia)
📖 [Batalla del futuro](apuntes/00-igualdad-y-composicion.md#caso-batalla-del-futuro-composición-sobre-herencia) · [Composición sobre herencia](apuntes/00-igualdad-y-composicion.md#principio-de-diseño-3-favorecer-la-composición-por-sobre-la-herencia)
Es la "Batalla del futuro" del apunte, en versión mazmorra.

**Parte A: la familia de formas de atacar**
- Creá la interfaz `FormaDeAtacar` con `int atacar()`, que devuelve el daño.
- Implementala en:
  - `AtaqueConArma`: **tiene** un `Arma` (recibida por constructor) y un `Dado`. El daño es `arma.getDanio()` más una tirada.
  - `AtaqueDesarmado`: una tirada de dado chica.
  - `AtaqueConHechizo`: un daño alto fijo más una tirada.
- Refactor de `Personaje`:
  - Agregá `private FormaDeAtacar formaDeAtacar` y `setFormaDeAtacar(...)`.
  - `atacar()` deja de ser abstracto: pasa a ser **concreto** y **delega** en `formaDeAtacar.atacar()`.
  - `Guerrero` ya no sobreescribe `atacar()`: en su constructor elige su forma por defecto (`AtaqueConArma` con un hacha).
- 📜 En el Acto VII hiciste `atacar()` abstracto a propósito. ¿Qué se gana y qué se pierde con este cambio? ¿Sigue teniendo sentido que `Personaje` sea abstracta?
- 📜 El `Picaro` duplica el daño si está escondido. ¿Ese ataque furtivo es una **forma de atacar** distinta o un **estado** del pícaro? Dejá tu respuesta escrita: la vamos a retomar con el patrón State en el Acto IX.

**Parte B: cambiar el comportamiento en runtime**

En un `main`, Thorin pelea varios turnos:
- Turno 1: ataca con su hacha.
- Turno 2: se le rompe el hacha, así que pasa a `AtaqueDesarmado` (**sin** crear un `Guerrero` nuevo).
- Turno 3: levanta una varita del suelo y pasa a `AtaqueConHechizo`. Un guerrero que lanza hechizos, sin ninguna subclase nueva.
- 📜 ¿Cuántas subclases de `Guerrero` hubieras necesitado para cubrir esas 3 formas con herencia? ¿Y si además pudiera moverse caminando o volando?

**Parte C: la segunda familia de comportamientos**
- Creá la interfaz `FormaDeMoverse` con `int moverse(int metros)`, e implementala en `Caminar` y en `VolarConPocion`.
- Hacé que `PocionDeVuelo` tenga un método `beber(Personaje p)` que le cambie la forma de moverse a `VolarConPocion`.
- 📜 En el Ejercicio 24 hiciste la interfaz `Volador`, y acá hiciste una forma de moverse que se puede cambiar. ¿Qué dice cada diseño? ¿Un `Guerrero` que toma la poción puede pasar a ser `Volador`? ¿Cuándo usarías cada uno?

**Parte D: estrategias compartidas** 🎲
- Creá **un solo** `AtaqueConArma` con una espada y asignáselo a dos personajes. Después, el herrero mejora la espada con `setDanio(15)`. Predecí el daño de cada personaje en el siguiente ataque.
- 📜 La relación entre `Personaje` y su `FormaDeAtacar`, ¿es agregación o composición? ¿Depende de quién crea la estrategia? (Repasá los Ejercicios 8 y 9.)

**Extra**: creá `AtaqueFurioso implements FormaDeAtacar`, que **recibe otra `FormaDeAtacar`** en el constructor y duplica su daño. Así, una "poción de furia" puede envolver la forma actual del personaje, sea cual sea.

### Ejercicio 31: Auditoría del DM (revisá tu propio código) 📜
📖 [Herencia o composición](apuntes/00-igualdad-y-composicion.md#entonces-la-herencia-es-mala) · [Principio 1](apuntes/00-igualdad-y-composicion.md#principio-de-diseño-1-encapsular-lo-que-varía)
Antes de seguir, el DM audita la campaña con lo que aprendiste en este acto:
- 🎲 **Atributos duplicados**: `Mago` declara `name`, `hp` y `mana`, pero `Lanzador` y `Personaje` también tienen atributos con esos nombres o parecidos. Si un método de `Mago` hace `this.mana = 50`, ¿qué `mana` lee `Lanzador.atacar()`? Predecí, comprobalo y arreglalo. 📜 ¿Por qué esto es un problema de diseño y no solo de prolijidad?
- **El instanceof que quedó**: tu `Personaje.ordenarDefensa()` pregunta `instanceof Guerrero`. Proponé **dos** diseños que lo eliminen (por ejemplo, una interfaz o un método en el contrato de `Personaje`), elegí uno, justificalo e implementalo.
- **Herencia o composición**: completá esta tabla con tu código actual.

  | Relación | ¿Herencia, interfaz o composición? | ¿Es la correcta? ¿Por qué? |
  |---|---|---|
  | `Mago` y `Familiar` | | |
  | `Personaje` y `Dado` | | |
  | `Personaje` y `FormaDeAtacar` | | |
  | `Dragon` y `Monstruo` | | |
  | `Dracolich` y `Dragon` | | |
  | `PocionDeVuelo` e `Item` | | |
  | `Mochila` e `Item` | | |

- **La prueba del Paladín**: un `Paladin` ataca con espada y además puede curar aliados. Con tu diseño actual, listá qué clases tenés que **crear** y cuáles tenés que **modificar**. Si tenés que modificar más de una, revisá qué principio de diseño no se está cumpliendo.

> **Checkpoint Acto VIII**: igualdad vs identidad · `==` vs `equals()` · qué hace el `equals` de `Object` · receta de `equals` · por qué `equals(MiClase)` es una trampa · reglas de `equals` y `hashCode` · qué se rompe en un `HashSet` sin `hashCode` · caso Zoo virtual (ornitorrinco) · desventajas de la herencia · los 3 principios de diseño · composición sobre herencia y cambio de comportamiento en runtime.

---

## 🐲 MINI-JEFE: El combate por turnos (Actos I a VIII)

> Este desafío integra **los fundamentos** (Actos I a VIII) en un juego de consola. Hacelo antes de arrancar el Acto IX: es la base sobre la que se construye el **Jefe Final** del final de la guía.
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

### Ejercicio 32: La tirada con ventaja (Strategy)
📖 [Strategy](apuntes/05-patrones-de-diseno.md#strategy) · [Partes del patrón](apuntes/05-patrones-de-diseno.md#partes-del-patrón-el-uml-estándar)

En D&D, cuando tenés **ventaja** tirás dos dados y te quedás con el mayor; con **desventaja**, con el menor.
- Creá la interfaz `EstrategiaDeTirada` con `int tirar(Dado dado)` e implementala en `TiradaNormal`, `TiradaConVentaja` y `TiradaConDesventaja`.
- `Personaje` **tiene una** `EstrategiaDeTirada` (por defecto, `TiradaNormal`), con su setter, y un método `int tirarParaAtacar()` que delega.
- En un `main`: el clérigo bendice a Thorin (`setEstrategiaDeTirada(new TiradaConVentaja())`), después un hechizo lo maldice (desventaja) y al final se le pasa (normal). **Ni un `if`** en `Personaje`.
- 🎲 Hacé 1000 tiradas con cada estrategia y calculá el promedio. Antes de correrlo, predecí cuál va a dar el promedio más alto.
- 📜 En tu código del Ejercicio 30 y en este, señalá **quién es el contexto, quién es la estrategia y quiénes son las estrategias concretas**. Dibujá el UML.
- 📜 Escribí de memoria el **enunciado** del patrón Strategy.

### Ejercicio 33: El ritual de la misión (Template Method)
📖 [Template Method](apuntes/05-patrones-de-diseno.md#template-method) · [`abstract` y `final`](apuntes/05-patrones-de-diseno.md#las-dos-palabras-clave-de-este-patrón) · [Hooks](apuntes/05-patrones-de-diseno.md#hooks-ganchos)

Toda misión del gremio sigue el mismo ritual: **partir de la taberna, viajar, cumplir el objetivo, regresar y cobrar**.
- Creá la clase abstracta `MisionDelGremio` con el template method `public final String emprender()`, que ejecuta los pasos en orden y devuelve una crónica (un `String`) de lo que pasó.
  - `partir()` y `viajar()` son **iguales para todas**: implementalos en el padre.
  - `cumplirObjetivo()` y `regresar()` son **abstractos**.
  - `boolean cobraRecompensa()` es un **hook**: devuelve `true` por defecto.
- Hijas: `MisionDeCaza`, `MisionDeRescate` y `MisionDeEscolta`. Además, `MisionBenefica` sobreescribe el hook y **no cobra**.
- 💀 En una hija, intentá sobreescribir `emprender()`. Leé el error.
- 💀 Creá una hija que no implemente `regresar()`. Leé el error.
- 📜 ¿Qué pasaría si `emprender()` no fuera `final`? ¿En qué se convertiría el diseño?
- 📜 Completá la tabla "Strategy contra Template Method" del apunte usando tu Ejercicio 32 y este.

### Ejercicio 34: Las sombras del pícaro (State)
📖 [State](apuntes/05-patrones-de-diseno.md#state) · [El approach ingenuo](apuntes/05-patrones-de-diseno.md#el-approach-ingenuo-un-atributo-y-muchos-if) · [Transiciones](apuntes/05-patrones-de-diseno.md#quién-maneja-las-transiciones) · [Strategy contra State](apuntes/05-patrones-de-diseno.md#strategy-contra-state-iguales-en-forma-distintos-en-intención)

En el Ejercicio 30 te pregunté si el ataque furtivo del pícaro era una forma de atacar o un estado. Ahora lo resolvemos. El pícaro tiene 3 estados:

| Estado | `esconderse()` | `atacar()` | `recibirGolpe(int)` |
|---|---|---|---|
| **Visible** | pasa a Escondido | daño normal | recibe el daño |
| **Escondido** | "ya estoy escondido" | daño **x2** y pasa a **Visible** | lo encontraron: recibe el daño **x2** y pasa a Visible |
| **Aturdido** | no puede | no puede (daño 0); al siguiente turno pasa a Visible | recibe el daño |

1. **Versión ingenua**: implementalo con constantes `int` y cadenas de `if`/`else` en cada método.
2. Agregá un cuarto estado, **Envenenado** (pierde 2 HP cada vez que ataca). Contá **cuántos lugares del código** tuviste que tocar.
3. **Versión State**: la interfaz `EstadoPicaro` con las tres operaciones, una clase por estado y `Picaro` delegando sin un solo `if` sobre el estado. Volvé a agregar `Envenenado`: ¿cuántos lugares tocaste ahora?
- 🎲 Con la secuencia `esconderse()`, `atacar()`, `atacar()`, `recibirGolpe(5)`, `esconderse()` y `recibirGolpe(5)`, predecí el estado y el HP después de cada paso.
- 📜 ¿Quién maneja las transiciones en tu diseño: los estados o el pícaro? ¿Qué ganás y qué perdés?
- 📜 `FormaDeAtacar` (Ejercicio 30) y `EstadoPicaro` tienen el **mismo UML**. ¿Por qué uno es Strategy y el otro State? Respondé con la frase del apunte sobre **quién elige** la implementación.

### Ejercicio 35: El único Dungeon Master (Singleton)
📖 [Singleton](apuntes/05-patrones-de-diseno.md#singleton) · [¿Por qué no `public static`?](apuntes/05-patrones-de-diseno.md#por-qué-no-una-variable-public-static) · [Lazy contra eager](apuntes/05-patrones-de-diseno.md#lazy-contra-eager)

Toda la campaña comparte **un solo** `DungeonMaster`, que lleva la bitácora de lo que pasa.
- Implementalo como Singleton **lazy**, con una `List<String> bitacora`, `void anotar(String evento)` y `List<String> getBitacora()`. Poné un `System.out.println` en el constructor para ver cuándo se crea.
- Desde `Personaje.ganarExperiencia()` y desde `MisionDelGremio.emprender()` anotá eventos en la bitácora.
- 🎲 `DungeonMaster a = DungeonMaster.getInstance(); DungeonMaster b = DungeonMaster.getInstance();` ¿Cuántas veces se imprime el mensaje del constructor? ¿`a == b`?
- 💀 Intentá `new DungeonMaster()` desde el `main`. Leé el error.
- 💀 Hacé una versión "mala" con `public static DungeonMaster DM = new DungeonMaster();` en otra clase y, desde cualquier lado, hacé `Otra.DM = null;`. 📜 ¿Qué principio rompe?
- Convertilo a **eager**. 📜 ¿Qué cambia respecto de cuándo se crea?
- 📜 ¿Por qué `getInstance()` tiene que ser `static`? (Pensá en el ambiente estático del Acto VI.)
- (En el Ejercicio 70 lo vas a romper con threads.)

### Ejercicio 36: El detective de patrones 📜
📖 [Resumen de los patrones](apuntes/05-patrones-de-diseno.md#resumen-de-una-línea-por-patrón)

Para cada caso, decí qué patrón aplicarías (o si no aplica ninguno) y justificalo en 2 o 3 líneas:
1. Cada arma calcula el daño a su manera, y el jugador puede cambiar de arma en medio del combate.
2. Una puerta de la mazmorra puede estar **abierta**, **cerrada**, **cerrada con llave** o **rota**, y `abrir()`, `cerrar()` y `patear()` hacen cosas distintas en cada caso.
3. Todos los monstruos juegan su turno igual (moverse, actuar, terminar el turno), pero cada uno se mueve y actúa distinto.
4. Hay un único generador de ids de personajes para toda la aplicación.
5. `Collections.sort(lista, new ComparadorPorNivel())`.
6. `panel.setLayout(new BorderLayout())`.
7. Este código:
   ```java
   if (clima == SOLEADO) { ... } else if (clima == LLUVIA) { ... } else if (clima == TORMENTA) { ... }
   ```
   aparece repetido en `viajar()`, `acampar()` y `combatir()`, y el clima cambia solo a medida que pasan los días.

> **Checkpoint Acto IX**: enunciado de los 4 patrones · Strategy contra State (misma forma, distinta intención) · Strategy contra Template Method (composición contra herencia) · por qué `final` en el template method · hooks · constructor privado y `getInstance()` estático · lazy contra eager · por qué no alcanza con `public static`.

---

## ACTO X: El tesoro del dragón
*Colecciones, genéricos aplicados, `Comparable` y `Comparator`, búsqueda y ordenamiento.*
📖 **Apunte**: [`apuntes/07-colecciones.md`](apuntes/07-colecciones.md)

Antes de empezar, asegurate de que `Personaje` y `Monstruo` tengan getters para nombre, HP y nivel, y un método `boolean estaVivo()`.

### Ejercicio 37: Del arreglo a la lista
📖 [El problema de los arreglos](apuntes/07-colecciones.md#repaso-el-problema-de-los-arreglos) · [List](apuntes/07-colecciones.md#list-elementos-en-fila-con-posición) · [Programar contra la interfaz](apuntes/07-colecciones.md#programar-contra-la-interfaz) · [Wrappers](apuntes/07-colecciones.md#colecciones-y-primitivos-las-clases-wrapper)

- Tu `Personaje[] grupo` del Ejercicio 22 tiene lugar para 4. 🎲 ¿Qué pasa si intentás agregar un quinto en `grupo[4]`? Antes de agregar, ¿qué hay en cada posición de un `new Personaje[4]`?
- Pasalo a `List<Personaje> grupo = new ArrayList<>()`. Agregá 6 personajes, sacá el tercero por posición e insertá uno nuevo en la posición 0.
- Cambiá **una sola palabra** para que sea `LinkedList`. ¿Compiló todo igual? 📜 ¿Por qué? ¿Qué hubiera pasado si declarabas `ArrayList<Personaje> grupo`?
- 💀 **Raw type**: `List botin = new ArrayList();` (sin `<>`). Agregá un `Item` y un `Dragon`. Recorrelo casteando todo a `Item`. 🎲 ¿Compila? ¿Cuándo falla? ¿Con qué excepción?
- 💀 **Wrappers**: `List<Integer> tiradas` con `[5, 1, 20, 1]`. 🎲 Predecí qué queda después de `tiradas.remove(1)`, y después de `tiradas.remove(Integer.valueOf(1))`.
- 🎲 `Integer a = 127, b = 127; Integer c = 128, d = 128;` Predecí `a == b` y `c == d`. Ejecutalo. 📜 ¿Qué aprendés sobre comparar wrappers? (Pista: Java reutiliza los `Integer` chicos, como el pool de Strings.)

### Ejercicio 38: El bestiario y las arcas (Map y Set)
📖 [Map](apuntes/07-colecciones.md#map-pares-clave--valor) · [Set](apuntes/07-colecciones.md#set-el-conjunto) · [¿Cuál uso?](apuntes/07-colecciones.md#cuál-uso) · [Apunte 00: hashCode](apuntes/00-igualdad-y-composicion.md#hashcode-el-compañero-obligatorio)

- **El bestiario**: `Map<String, Monstruo> bestiario`, con el nombre de la especie como clave. Agregá 5 monstruos.
  - 🎲 Hacé `put` dos veces con la clave `"Goblin"` (dos goblins distintos). Predecí el `size()` y cuál queda.
  - 💀 `bestiario.get("Beholder").atacar()` con una especie que no está. ¿Qué pasa? Arreglalo con `containsKey`.
  - Recorrelo de tres formas: `keySet()`, `values()` y `entrySet()`.
- **Las arcas**: `Map<String, Integer> oroPorAventurero`. Escribí `void repartirBotin(int oroTotal, List<Personaje> grupo)`, que reparta en partes iguales y **sume** a lo que cada uno ya tenía.
- **El inventario con cantidades**: `Map<Item, Integer>` (cuántas antorchas, cuántas pociones). Usá tu `Item` con `equals()` y `hashCode()` del Acto VIII. 💀 Comentá el `hashCode()`, agregá "2 antorchas" y después "3 antorchas" (con otro objeto `Item` igual). 🎲 ¿Cuántas entradas tiene el mapa?
- Escribí `Map<String, Integer> contarPorTipo(List<Monstruo> horda)`, que cuente cuántos monstruos hay de cada clase (pista: `getClass().getSimpleName()`).
- **Idiomas**: guardá los idiomas que conoce el mago (`"Comun"`, `"Elfico"`, `"Draconico"`, `"Abisal"`, repitiendo alguno) en un `HashSet`, en un `TreeSet` y en un `LinkedHashSet`. 🎲 Predecí el orden en que imprime cada uno y cuántos elementos tiene.

### Ejercicio 39: Limpiar el campo de batalla 💀
📖 [Recorrer colecciones](apuntes/07-colecciones.md#recorrer-colecciones) · [No modifiques mientras recorrés](apuntes/07-colecciones.md#-no-modifiques-la-colección-mientras-la-recorrés-con-for-each) · [Iterator](apuntes/07-colecciones.md#con-iterator-cualquier-collection)

Tenés una `List<Monstruo> horda` de 6 monstruos, y algunos tienen 0 HP.
- 💀 Sacá los muertos con un for-each y `horda.remove(m)`. ¿Qué excepción sale?
- 💀 Probalo con un `for (int i = 0; i < horda.size(); i++)` que hace `remove(i)`. 🎲 Con dos muertos **seguidos** en la lista, ¿se borran los dos? Explicá por qué.
- Hacelo bien con un `Iterator` y su `remove()`.
- Hacelo también recorriendo con índice **de atrás para adelante**. 📜 ¿Por qué así sí funciona?
- 📜 ¿Por qué `Iterator` es un patrón de diseño? ¿Qué te permite ignorar?

### Ejercicio 40: El cofre del rey (genéricos aplicados)
📖 [Tipos acotados](apuntes/07-colecciones.md#tipos-acotados-t-extends-algo) · [Métodos genéricos](apuntes/07-colecciones.md#métodos-genéricos) · [List&lt;Agua&gt; no es List&lt;Bebible&gt;](apuntes/07-colecciones.md#-una-listagua-no-es-una-listbebible) · [Comodín](apuntes/07-colecciones.md#el-comodín-) · [Type erasure](apuntes/07-colecciones.md#type-erasure) · [Errores del apunte](apuntes/07-colecciones.md#-ojo-con-los-apuntes-tienen-errores)

- Terminá el **extra del Ejercicio 25**: `Cofre<T extends Comerciable>` con `int valor()`. 💀 Intentá `Cofre<Arma>`.
- Creá la interfaz **`Combatiente`** (`String getNombre()`, `int getHp()`, `boolean estaVivo()`) e implementala en `Personaje` y en `Monstruo`. (Es la base del Jefe Final.)
- Creá **`Grupo<T extends Combatiente>`**, con una `List<T>` adentro y estos métodos: `agregar(T)`, `List<T> vivos()`, `boolean estaDerrotado()` y `T elMasFuerte()` (el de más HP). Usalo como `Grupo<Personaje>` y como `Grupo<Monstruo>`.
- Escribí el método genérico `static <T> T elegirAlAzar(List<T> lista)`, y usalo con una lista de items y con una de monstruos.
- 💀 `List<Guerrero> guerreros = ...; List<Personaje> personajes = guerreros;` ¿Compila? 📜 Explicá con el ejemplo del agua y el jugo por qué Java no lo permite.
- Escribí `static int hpTotal(List<? extends Combatiente> grupo)` y llamalo con una `List<Guerrero>` y con una `List<Monstruo>`. 💀 Adentro del método, intentá `grupo.add(...)`. ¿Compila?
- 🔍 **Verificá el error del apunte de la cátedra**: escribí la clase `Balde<T>` del apunte, con `Bebible`, `Agua` y `Jugo`. Comprobá compilando que `Balde<Bebible>` **acepta** agua y jugo, y que `Balde<? extends Bebible>` **no acepta** nada en el setter. Dejá el resultado como comentario.
- 💀 Intentá `if (lista instanceof List<Guerrero>)`. 📜 Explicá el error con *type erasure*.

### Ejercicio 41: El ranking de la taberna (Comparable y Comparator)
📖 [Comparable](apuntes/07-colecciones.md#comparable-el-orden-natural) · [Comparator](apuntes/07-colecciones.md#comparator-un-criterio-externo) · [Clase anónima](apuntes/07-colecciones.md#clase-interna-anónima) · [TreeSet y compareTo](apuntes/07-colecciones.md#-treeset-treemap-y-compareto)

- `Personaje implements Comparable<Personaje>`: el **orden natural** es por nivel (de menor a mayor). Ordená el grupo con `Collections.sort(grupo)`.
- Hacé los comparadores `ComparadorPorHp` y `ComparadorPorNombre`, y ordená con cada uno.
- Con una **clase interna anónima**, ordená "del más débil al más fuerte según HP + nivel". Después, escribí lo mismo con una **lambda**.
- Usá `Collections.max(grupo, new ComparadorPorHp())` para encontrar al tanque del grupo.
- 💀 Armá un `TreeSet<Personaje>` y agregá dos personajes distintos **del mismo nivel**. 🎲 Predecí el `size()`. Arreglalo desempatando por nombre en el `compareTo`. 📜 ¿Qué significa que el orden natural sea "consistente con equals"?
- 💀 Implementá un `compareTo` por resta (`this.oro - otro.oro`) y probalo con un personaje con `Integer.MIN_VALUE` de oro (está en deuda con el gremio) contra uno con 1 de oro. 🎲 ¿Quién queda primero? Arreglalo con `Integer.compare`.
- 📜 ¿Por qué un `Comparator` es un Strategy? Señalá el contexto y la estrategia.

### Ejercicio 42: El archivista del gremio (búsqueda y ordenamiento)
📖 [Notación O](apuntes/07-colecciones.md#notación-o-orden-de-complejidad) · [Búsqueda lineal](apuntes/07-colecciones.md#búsqueda-lineal-on) · [Búsqueda binaria](apuntes/07-colecciones.md#búsqueda-binaria-olog-n) · [Burbuja](apuntes/07-colecciones.md#ordenamiento-burbuja-bubble-sort-on²) · [Inserción](apuntes/07-colecciones.md#ordenamiento-por-inserción-insertion-sort-on²) · [Estabilidad](apuntes/07-colecciones.md#terminología)

- `static int buscarPorNombre(Personaje[] registro, String nombre)`: búsqueda **lineal**, usando `equals()`. Devuelve la posición o -1.
- `static int buscarExperiencia(int[] xpOrdenada, int buscada)`: búsqueda **binaria**. Agregale un contador de comparaciones.
- 🎲 Con arreglos de 1.000 y de 1.000.000 de elementos, predecí cuántas comparaciones hace cada búsqueda en el peor caso. Después medilo.
- 💀 Usá la búsqueda binaria sobre un arreglo **desordenado**. ¿Encuentra siempre el valor?
- Implementá el burbujeo **genérico**: `static <T> void burbuja(T[] arreglo, Comparator<T> criterio)`. Ordená personajes por nivel con él.
- **Estabilidad**: ordená un arreglo de personajes por nombre y después, con **tu** burbuja, por clase. 🎲 ¿Los guerreros siguen ordenados por nombre entre ellos? 📜 ¿Qué significa que un ordenamiento sea estable?
- Implementá también el ordenamiento por inserción.
- **Extra** (lo propone el curso): medí con `System.currentTimeMillis()` cuánto tardan 50.000 llamados a `get(i)` en un `ArrayList` y en un `LinkedList`. 🎲 Predecí cuál gana y por cuánto. 📜 Explicalo con cómo están hechas por dentro.

> **Checkpoint Acto X**: jerarquía del Collections Framework (`Map` no es `Collection`) · List, Set y Map, y sus implementaciones · programar contra la interfaz · raw types contra genéricos · wrappers y autoboxing · Iterator y `ConcurrentModificationException` · `<T extends X>` · `? extends` (para leer) · type erasure · Comparable contra Comparator · TreeSet usa `compareTo` · búsqueda lineal contra binaria · estabilidad · O(n), O(n²) y O(log n).

---

## ACTO XI: Los pergaminos de la biblioteca
*Flujos, archivos, consola, buffers, serialización, `RandomAccessFile` y las Actividades oficiales de E/S y de validación.*
📖 **Apunte**: [`apuntes/08-entrada-salida.md`](apuntes/08-entrada-salida.md)

Recordá las reglas de las Actividades: **nada de `System.out` dentro de los métodos de una librería** (salvo justificado con un comentario), **nombres que se documenten solos** y **excepciones propias**.

### Ejercicio 43: La crónica de la campaña (archivos de texto)
📖 [Reader y Writer](apuntes/08-entrada-salida.md#los-flujos-de-texto) · [Componer flujos](apuntes/08-entrada-salida.md#componer-flujos-los-flujos-se-enchufan-entre-sí) · [Abrir, usar y cerrar](apuntes/08-entrada-salida.md#abrir-usar-y-cerrar) · [try-with-resources](apuntes/08-entrada-salida.md#try-with-resources-java-7)

Creá la clase `CronicaDeCampania`, que guarda los eventos de la partida en `cronica.txt`:
- `void registrar(String evento) throws CronicaException`: **agrega** una línea al final (`FileWriter` en modo *append* + `BufferedWriter`), cerrando en el `finally` como hace la cátedra.
- `List<String> leer() throws CronicaException`: devuelve todas las líneas (`BufferedReader` + `readLine()`).
- `CronicaException` es **chequeada** y **siempre lleva la causa** original. (Repasá tu apunte del Ejercicio 20.)
- 💀 Escribí tres eventos **sin** cerrar ni hacer `flush()` el `BufferedWriter`, y después leé el archivo. 🎲 ¿Qué hay en el archivo?
- 💀 Poné `catch (IOException e)` **antes** de `catch (FileNotFoundException e)`. Leé el error.
- 🎲 Llamá a `leer()` cuando `cronica.txt` no existe. ¿Qué excepción te llega? ¿Cuál es su causa?
- Reescribí `leer()` con **try-with-resources**. 📜 ¿Qué ganás?

### Ejercicio 44: El escriba de la taberna (consola)
📖 [Entrada y salida por consola](apuntes/08-entrada-salida.md#entrada-y-salida-por-consola) · [Leer de la consola](apuntes/08-entrada-salida.md#leer-de-la-consola)

Un menú de consola para crear aventureros:
- Leé con `new BufferedReader(new InputStreamReader(System.in))`. 📜 Explicá qué hace cada flujo de esa composición.
- El menú tiene tres opciones: 1) Crear aventurero (pide nombre, clase y nivel), 2) Listar y 0) Salir.
- 💀 Ingresá `"tres"` como nivel. Atrapá la `NumberFormatException` y **volvé a pedir el dato** hasta que sea válido.
- Mostrá la ficha con `printf`, alineada: `"%-12s nivel %2d  HP %3d%n"`.
- Mandá los mensajes de error por `System.err`. 🎲 ¿De qué color salen en tu IDE?
- (En el Ejercicio 46 vas a reemplazar las validaciones a mano por tu librería.)

### Ejercicio 45: La biblioteca del escriba (ACTIVIDAD OFICIAL de la carpeta 08)
📖 [Consigna de la Actividad](apuntes/08-entrada-salida.md#la-actividad-de-la-materia-librería-de-entradasalida) · [Recetas básicas](apuntes/08-entrada-salida.md#recetas-básicas) · [La clase File](apuntes/08-entrada-salida.md#la-clase-file) · [Buffers](apuntes/08-entrada-salida.md#buffers-leer-de-a-lotes)

En el paquete `dnd.io`, armá una **librería de utilidades de archivos** que haga:
1. **Copiar** archivos binarios y de texto (probala con una imagen del mapa de la mazmorra y con `cronica.txt`).
2. **Moverlos**.
3. **Borrarlos**.
4. **Leer su contenido**: el texto si es de texto, o el `byte[]` si es binario.
5. **Agregar texto** al final de un archivo.

Requisitos de diseño (son los de la cátedra):
- Usá **herencia, sobrecarga, sobreescritura y polimorfismo** donde tengan sentido. Algunas ideas: sobrecargar `copiar(String, String)` y `copiar(File, File)`; o una clase abstracta `GestorDeArchivo` con `GestorDeTexto` y `GestorBinario`. **Justificá tus decisiones en comentarios.**
- Una **jerarquía de excepciones propias**: por ejemplo, `ArchivoException` (chequeada) con hijas `ArchivoInexistenteException` y `OperacionDeArchivoException`. Recordá que `delete()` y `renameTo()` **no tiran excepción** (devuelven `false`): convertí ese `false` en una excepción tuya.
- Leé y escribí **con buffer**.
- **Ningún** `System.out` dentro de la librería. Un `main` aparte demuestra cada operación.
- 💀 Escribí el copiado binario con `salida.write(buffer)` en lugar de `salida.write(buffer, 0, leidos)`. Copiá una imagen y compará los tamaños del original y de la copia. 🎲 ¿Coinciden? Explicá por qué.
- 📜 ¿"Mover" es `renameTo()` o "copiar y después borrar"? ¿Qué pasa si el destino está en otro disco?

### Ejercicio 46: Las runas de validación (ACTIVIDAD OFICIAL de la carpeta 06)
📖 [Consigna de la Actividad](apuntes/08-entrada-salida.md#la-otra-actividad-que-entra-en-este-acto-librería-de-validación-carpeta-06) · [Tus notas de excepciones](Otras%20notas,%20comparar.md#exceptions-in-java)

Creá la clase `Validador` en `dnd.validacion`. Cada método **tira una excepción** si el valor no es válido:
- `String validarTextoNoVacio(String texto, String nombreDelCampo)`
- `String validarSoloLetras(String texto, String nombreDelCampo)` (para los nombres de los aventureros)
- `int validarRango(int valor, int minimo, int maximo, String nombreDelCampo)` (por ejemplo, el nivel entre 1 y `NIVEL_MAXIMO`)
- `int validarPositivo(int valor, String nombreDelCampo)`
- `int convertirAEntero(String texto, String nombreDelCampo)`: atrapa la `NumberFormatException` y la **traduce** a una excepción tuya, con causa.
- `String validarAlfanumerico(String texto, String nombreDelCampo)`: tiene que tener letras **y** números (para los códigos de las misiones).

Requisitos:
- Una **jerarquía**: `ValidacionException` (chequeada) como padre, con `CampoVacioException`, `FueraDeRangoException` y `FormatoInvalidoException` como hijas. El mensaje dice **qué campo** falló y **por qué**.
- 📜 ¿Elegiste excepciones chequeadas o no chequeadas? Justificalo pensando en las pantallas del TP, donde **cada** campo se valida.
- Reemplazá las validaciones a mano del Ejercicio 44 por tu `Validador`.
- Un `main` que pruebe cada validación, con valores válidos e inválidos.

### Ejercicio 47: Guardar la partida (serialización)
📖 [Serialización](apuntes/08-entrada-salida.md#serialización-guardar-objetos-enteros) · [Serializable](apuntes/08-entrada-salida.md#1-la-clase-tiene-que-implementar-serializable) · [transient](apuntes/08-entrada-salida.md#transient-lo-que-no-se-guarda) · [Apunte 00: igualdad e identidad](apuntes/00-igualdad-y-composicion.md#igualdad-e-identidad)

Creá la clase `Partida`, con `List<Personaje> grupo`, `int turnoActual` y `Mochila mochilaDelGrupo`, y la clase `GuardadoDePartida`, con `void guardar(Partida p, String ruta)` y `Partida cargar(String ruta)`, que tiran una excepción propia.
- 💀 Hacé que `Partida` y `Personaje` sean `Serializable`, pero **no** `Item`. Guardá. ¿Qué excepción sale? ¿Qué clase nombra el mensaje?
- Arreglalo. Guardá una partida, cerrá el programa y cargala en otra ejecución.
- 🎲 Comparando la partida cargada con la original (en la misma ejecución), predecí `original == cargada` y `original.getGrupo().get(0).equals(cargada.getGrupo().get(0))`.
- Marcá el `Dado` de los personajes como **`transient`**. 🎲 Después de cargar, ¿qué pasa al atacar? Arreglalo sin sacar el `transient` (pista: crear el dado cuando haga falta, si es `null`).
- 🎲 `Personaje.multiplicadorExperiencia` es `static`. Ponelo en 2.0, guardá la partida, reiniciá el programa y cargala. ¿Cuánto vale?
- 💀 Guardá una partida, agregale un atributo nuevo a `Personaje` y cargá el archivo viejo. ¿Qué pasa? Repetí el experimento con `serialVersionUID` declarado desde el principio.

### Ejercicio 48: El registro de héroes (RandomAccessFile)
📖 [RandomAccessFile](apuntes/08-entrada-salida.md#randomaccessfile-archivos-de-acceso-aleatorio)

Un archivo `heroes.dat` con **registros de tamaño fijo**: nombre (20 caracteres, completados con espacios = 40 bytes), nivel (`int`) y oro (`int`).
- 📜 Calculá cuántos bytes ocupa cada registro y en qué byte empieza el héroe número 7.
- `void escribir(int numeroDeRegistro, String nombre, int nivel, int oro)`
- `String leerNombre(int numeroDeRegistro)` y `int leerOro(int numeroDeRegistro)`
- `void actualizarOro(int numeroDeRegistro, int oroNuevo)`: con `seek()`, **sin reescribir** el resto del archivo.
- 💀 Escribí un nombre de 25 caracteres sin recortarlo. 🎲 ¿Qué le pasa al registro siguiente?
- 📜 ¿Por qué los registros tienen que tener tamaño fijo?

> **Checkpoint Acto XI**: entrada contra salida (desde el programa) · binario contra texto · por qué `read()` devuelve `int` · `File` no lee contenido · componer flujos · cerrar en `finally` y `flush()` · buffers (pros y contras) · `System.in`, `out` y `err` · `RandomAccessFile` y `seek()` · `Serializable`, `transient` y `serialVersionUID` · librerías sin consola y con excepciones propias.

---

## ACTO XII: Los archivos del gremio
*JDBC con H2, `PreparedStatement`, transacciones, DAO, diseño en capas y la Actividad oficial de base de datos.*
📖 **Apunte**: [`apuntes/09-jdbc-dao-capas.md`](apuntes/09-jdbc-dao-capas.md)

Antes de empezar, agregá la dependencia de H2 al `pom.xml`, como dice [el apunte](apuntes/09-jdbc-dao-capas.md#h2-la-base-que-usa-la-cátedra), y dale a `Personaje` un atributo `int id`.

### Ejercicio 49: Primeros pasos en los archivos del gremio
📖 [Los 4 pasos](apuntes/09-jdbc-dao-capas.md#los-4-pasos-de-siempre) · [ResultSet](apuntes/09-jdbc-dao-capas.md#resultset-leer-los-resultados) · [SQLException](apuntes/09-jdbc-dao-capas.md#sqlexception) · [PreparedStatement](apuntes/09-jdbc-dao-capas.md#preparedstatement-la-forma-correcta-de-pasar-datos) · [Conexión Singleton](apuntes/09-jdbc-dao-capas.md#la-conexión-como-singleton)

- Creá `ConexionDB` como **Singleton** (reutilizá lo del Ejercicio 35), con `Connection conectar()`.
- Creá la tabla: `PERSONAJE (ID INT PRIMARY KEY, NOMBRE VARCHAR(50), CLASE VARCHAR(20), NIVEL INT, HP INT, ORO INT)`.
- Insertá 3 personajes con `Statement`. 🎲 ¿Qué devuelve cada `executeUpdate`? ¿Y un `UPDATE` que sube de nivel a **todos**?
- Consultalos con `executeQuery` y **reconstruí** una `List<Personaje>` recorriendo el `ResultSet`.
- 💀 Escribí mal el nombre del driver: `"org.h2.Drivr"`. ¿Qué excepción sale y **en qué momento**: al compilar o al ejecutar? 📜 ¿Por qué?
- 💀 Insertá dos personajes con el mismo `ID`. Imprimí `getErrorCode()` y `getSQLState()`.
- 💀 Insertá con `Statement` un personaje llamado `D'Artagnan`. ¿Qué pasa? Pasalo a `PreparedStatement`. 📜 ¿Qué es la inyección SQL?
- 🎲 Con la URL `jdbc:h2:mem:gremio` y con `jdbc:h2:./datos/gremio`, ejecutá el programa dos veces. ¿En cuál siguen estando los datos?

### Ejercicio 50: El DAO de los aventureros
📖 [El patrón DAO](apuntes/09-jdbc-dao-capas.md#el-patrón-dao-data-access-object) · [Reglas de un buen DAO](apuntes/09-jdbc-dao-capas.md#reglas-de-un-buen-dao)

- Interfaz `PersonajeDAO` con el **CRUD**: `crear`, `actualizar`, `borrar(int id)`, `buscar(int id)` y `listar()`.
- `DAOException`: **chequeada**, y **siempre con la causa**.
- `PersonajeDAOH2`: la implementación con `PreparedStatement`, cerrando todo en el `finally`. Traducí `SQLException` a `DAOException` y, para el error 23505, usá un mensaje claro ("ya existe un aventurero con ese id").
- `PersonajeDAOMemoria`: otra implementación, con un `Map<Integer, Personaje>`.
- Escribí **un solo `main`** que reciba un `PersonajeDAO` y haga todo el CRUD. Corrélo con las dos implementaciones **sin cambiar nada más**. 📜 ¿Qué concepto de la materia acabás de usar?
- 📜 Revisá las reglas del apunte: ¿tu DAO devuelve algún `ResultSet`? ¿Deja escapar alguna `SQLException`? ¿Tiene algún `System.out`?
- **Extra**: `PersonajeDAOArchivo`, que use tu `GuardadoDePartida` del Ejercicio 47 o un archivo de texto.

### Ejercicio 51: La transacción del mercado
📖 [Transacciones](apuntes/09-jdbc-dao-capas.md#transacciones)

El mercader le vende un item a un aventurero. Hay que hacer **tres** cambios, y tienen que salir **todos o ninguno**:
1. Restarle el oro al comprador.
2. Sumarle el oro al vendedor.
3. Cambiarle el dueño al item (tabla `ITEM (ID, NOMBRE, PRECIO, DUENIO_ID)`).

- Implementá `void vender(int idItem, int idComprador, int idVendedor)` con `setAutoCommit(false)`, `commit()` y `rollback()`.
- Agregale a la tabla la restricción `CHECK (ORO >= 0)`. Hacé que un aventurero sin oro suficiente intente comprar. 🎲 Antes de correrlo, predecí el oro de los dos y el dueño del item. Comprobalo con un `SELECT`.
- 💀 Repetí la prueba con `autoCommit` en `true`. ¿Qué quedó inconsistente?
- 📜 Explicá con este ejemplo qué significa que una transacción sea **atómica**.

### Ejercicio 52: Las tres capas del gremio
📖 [Diseño en capas](apuntes/09-jdbc-dao-capas.md#diseño-en-capas) · [Arquitectura en 3 capas](apuntes/09-jdbc-dao-capas.md#arquitectura-en-3-capas) · [Excepciones entre capas](apuntes/09-jdbc-dao-capas.md#el-rol-de-las-excepciones-entre-capas) · [Paquetes](apuntes/09-jdbc-dao-capas.md#cómo-queda-en-paquetes)

Reorganizá el código en `dnd.entidades`, `dnd.dao`, `dnd.servicio` y `dnd.ui`.
- `PersonajeService` recibe el `PersonajeDAO` **por constructor** y tiene las **reglas de negocio**:
  - El nombre es obligatorio y solo tiene letras (usá tu `Validador` del Ejercicio 46).
  - El nivel va de 1 a `Personaje.NIVEL_MAXIMO`.
  - No puede haber dos aventureros con el mismo nombre.
  - No se puede borrar a un aventurero que tenga oro (primero tiene que repartirlo).
- `ServiceException` envuelve a `DAOException` y a `ValidacionException`.
- La interfaz de usuario es el menú de consola del Ejercicio 44, que ahora **solo** habla con el servicio y **solo** atrapa `ServiceException`.
- 💀 **Auditoría**: buscá en todo el proyecto. ¿Hay algún `import java.sql` fuera de `dnd.dao`? ¿Algún `System.out` o `JOptionPane` en `dao` o en `servicio`? ¿Alguna regla de negocio en el DAO?
- 📜 Para cada regla de negocio, explicá por qué va en el servicio y no en el DAO ni en la pantalla.

### Ejercicio 53: El conjuro del archivista (ACTIVIDAD OFICIAL de la carpeta 09)
📖 [Consigna de la Actividad](apuntes/09-jdbc-dao-capas.md#la-actividad-de-la-materia-librería-de-utilidades-de-base-de-datos) · [Template Method](apuntes/05-patrones-de-diseno.md#template-method) · [Strategy](apuntes/05-patrones-de-diseno.md#strategy)

Tu `PersonajeDAOH2` repite en **cada** método: conectar, preparar, ejecutar, confirmar o deshacer, y cerrar, cada paso con su try-catch. Armá una **librería de utilidades de base de datos** que:
- Maneje la **apertura y el cierre** de las conexiones.
- Maneje las **transacciones** (commit y rollback).
- **Ejecute consultas** y actualizaciones.
- **Evite repetir código**: lo único que cambia entre operaciones es "qué se hace con la conexión".
- Tenga una **jerarquía de excepciones** propia: por ejemplo, `BaseDeDatosException` (chequeada) con `ConexionException` y `ConsultaException`. **No vale usar solo `RuntimeException`.**

Diseño: elegí **uno** de estos dos enfoques y justificalo.
- **Template Method**: una clase abstracta `OperacionDB<T>` con un `public final T ejecutar()` que hace todo el ritual y un paso abstracto `protected abstract T hacer(Connection conexion) throws SQLException`.
- **Strategy**: un `EjecutorDB` con `<T> T ejecutar(OperacionDB<T> operacion)`, donde `OperacionDB<T>` es una interfaz con `T hacer(Connection conexion) throws SQLException`, que se puede pasar como clase anónima o lambda.

Después:
- Refactorizá `PersonajeDAOH2` para que use tu librería. 📜 ¿Cuántas líneas te ahorraste?
- Rehacé la venta del Ejercicio 51 con tu librería.
- 📜 ¿Por qué elegiste ese patrón? ¿Qué ventaja tiene el otro?

> **Checkpoint Acto XII**: JDBC como conjunto de interfaces (polimorfismo) · driver y `Class.forName` · `execute`, `executeUpdate` y `executeQuery` · recorrer un `ResultSet` · `PreparedStatement` e inyección SQL · `getErrorCode` · transacciones y autocommit · DAO (interfaz + implementaciones intercambiables) · un DAO no devuelve `ResultSet` ni tira `SQLException` · 3 capas · excepciones por capa · dónde van las reglas de negocio.

---

## ACTO XIII: La taberna se ilumina
*Swing: ventanas, componentes, layouts, menús, diálogos, JTable y la Actividad oficial de la grilla.*
📖 **Apunte**: [`apuntes/10-swing.md`](apuntes/10-swing.md)

### Ejercicio 54: La puerta de la taberna (la primera ventana)
📖 [Una ventana básica](apuntes/10-swing.md#una-ventana-básica) · [Componentes y contenedores](apuntes/10-swing.md#componentes-y-contenedores) · [Las partes de una ventana](apuntes/10-swing.md#las-partes-de-una-ventana)

- Una ventana "La Taberna del Dragón", con un `JLabel` de bienvenida, un `JTextField` para el nombre y un `JButton` "Entrar".
- 🎲 Sacá el `setDefaultCloseOperation`, cerrá la ventana con la X y mirá la consola del IDE. ¿Terminó el programa?
- 🎲 Poné el `setVisible(true)` **antes** de agregar los componentes. ¿Se ven?
- Compará `pack()` con `setSize(800, 600)`. 📜 ¿Por qué la cátedra prefiere `pack()`?
- 📜 Dibujá el árbol de contenedores y componentes de tu ventana. ¿Por qué un `JPanel` puede ir dentro de otro `JPanel`?
- 📜 ¿Cuáles son los 4 contenedores de primer nivel? ¿Por qué un `JFrame` no se puede meter dentro de un `JPanel`?

### Ejercicio 55: Los planos del arquitecto (layouts)
📖 [Layout managers](apuntes/10-swing.md#layout-managers-cómo-se-acomodan-los-componentes) · [BorderLayout](apuntes/10-swing.md#borderlayout-los-5-puntos-cardinales) · [GridLayout](apuntes/10-swing.md#gridlayout-una-grilla-de-celdas-iguales) · [Combinar layouts](apuntes/10-swing.md#combinar-layouts) · [Componentes más usados](apuntes/10-swing.md#componentes-más-usados)

Antes de codear, **dibujá en papel el wireframe** de la "Ficha de aventurero", marcando cada panel y su layout:
- **NORTH**: el título.
- **CENTER**: un formulario con `GridLayout` (nombre con `JTextField`, clase con `JComboBox`, nivel, HP y alineamiento con `JRadioButton` en un `ButtonGroup`).
- **EAST**: habilidades con `JCheckBox`, en un `BoxLayout` vertical.
- **SOUTH**: los botones Guardar y Cancelar, alineados a la derecha con `FlowLayout(FlowLayout.RIGHT)`.
- Ponele un borde de color a cada panel mientras la armás.
- 🎲 Agregá dos componentes en `BorderLayout.CENTER`. ¿Cuál se ve?
- 🎲 Poné un `JButton` directo en `BorderLayout.SOUTH`. ¿Qué tamaño tiene? Usá el truco del panel auxiliar.
- 🎲 En un `GridLayout(3, 2)`, agregá 7 componentes. ¿Qué pasa?
- 📜 ¿Qué layouts estiran los componentes y cuáles respetan su tamaño? ¿Por qué un layout manager es un Strategy?

### Ejercicio 56: El menú de la taberna
📖 [Barras de menú](apuntes/10-swing.md#barras-de-menú)

- Una `JMenuBar` con estos menús:
  - **Partida**: Nueva, Guardar, Cargar, un separador y Salir.
  - **Aventureros**: Nuevo y Listar.
  - **Ayuda**, con un **submenú** Reglas que tenga Combate y Magia.
- Mnemónicos: Alt+P y Alt+A. Atajos: Ctrl+S para guardar y Ctrl+N para un aventurero nuevo.
- Por ahora, cada opción muestra un `JOptionPane` con su nombre. "Salir" cierra el programa.
- 📜 ¿Por qué la barra se agrega con `setJMenuBar()` y no con `add()`? ¿Cómo hiciste el submenú, y por qué se puede?

### Ejercicio 57: Los mensajeros (JOptionPane)
📖 [Diálogos con JOptionPane](apuntes/10-swing.md#diálogos-con-joptionpane) · [El componente padre](apuntes/10-swing.md#el-componente-padre)

En la ficha del Ejercicio 55:
- **Guardar** con el nombre vacío: valida con tu `Validador` y muestra un `ERROR_MESSAGE` con el mensaje de la excepción.
- **Guardar** con todo bien: muestra un `INFORMATION_MESSAGE`.
- **Cancelar**: pregunta con `showConfirmDialog(..., YES_NO_OPTION)` antes de limpiar los campos.
- Un botón "Bautizar" pide el nombre con `showInputDialog`. 🎲 ¿Qué devuelve si el usuario cancela?
- 🎲 Mostrá el mismo mensaje con `this` y con `null` como padre, y mové la ventana a una esquina. ¿Dónde aparece cada uno?
- 📜 ¿En qué capa van los `JOptionPane`? ¿Qué pasaría si `PersonajeService` mostrara uno?

### Ejercicio 58: El tablón de aventureros (JTable y TableModel)
📖 [JTable y TableModel](apuntes/10-swing.md#jtable-y-tablemodel-la-grilla) · [Armar tu TableModel](apuntes/10-swing.md#armar-tu-propio-tablemodel) · [Los fire...](apuntes/10-swing.md#los-fire-avisarle-a-la-tabla) · [Poner la tabla en pantalla](apuntes/10-swing.md#poner-la-tabla-en-pantalla)

- `PersonajeTableModel extends AbstractTableModel`, con las columnas ID, Nombre, Clase, Nivel y HP, que trabaja sobre una `List<Personaje>`.
- Métodos propios: `setPersonajes(List<Personaje>)`, `agregar(Personaje)`, `limpiar()` y `getPersonajeEn(int fila)`.
- 💀 Agregá la `JTable` directo al panel, **sin** `JScrollPane`. ¿Qué falta?
- 💀 En `agregar()`, sacá el `fireTableRowsInserted`. Agregá un aventurero. 🎲 ¿Aparece? ¿Y si redimensionás la ventana?
- Un botón "Ver ficha" muestra los datos del aventurero seleccionado. 💀 Apretalo sin seleccionar nada: manejá el -1 de `getSelectedRow()`.
- **Extra**: `tabla.setAutoCreateRowSorter(true)` para ordenar haciendo clic en los encabezados, más `getColumnClass()` para que los números se ordenen como números. 🎲 Sin `getColumnClass()`, ¿cómo ordena el nivel 10 respecto del 9?
- 📜 Explicá con este ejercicio la separación entre **modelo** y **vista**.

### Ejercicio 59: El tablón del gremio (ACTIVIDAD OFICIAL de la carpeta 10)
📖 [Consigna de la Actividad](apuntes/10-swing.md#la-actividad-de-la-materia-llenar-una-grilla) · [La regla de oro](apuntes/10-swing.md#la-regla-de-oro-el-modelo-no-conoce-de-dónde-vienen-los-datos) · [Ojo con el código de referencia](apuntes/10-swing.md#-ojo-con-el-código-de-referencia)

Combiná el tablón del Ejercicio 58 con tu `PersonajeService` del Ejercicio 52:
- La pantalla **carga los datos al mostrarse**, a través del servicio.
- Un botón **"Reclutar"** agrega un aventurero **autogenerado** (con nombre y clase al azar) y lo guarda a través del servicio.
- Un botón **"Limpiar"** vacía la grilla.
- El `PersonajeTableModel` **no conoce ningún DAO** ni ningún servicio: solo recibe una lista.
- Los errores llegan como `ServiceException` y se muestran con `JOptionPane`.
- Cambiá `PersonajeDAOH2` por `PersonajeDAOMemoria` en **una sola línea** del `main`. 📜 ¿Tuviste que tocar la pantalla o el modelo? ¿Qué demuestra eso?
- 📜 Mirá el `UsuarioTableModel` de `TP10` (carpeta 10 de la materia). ¿Qué regla de la Actividad no cumple?

> **Checkpoint Acto XIII**: AWT contra Swing · componente contra contenedor (anidar) · heavyweight contra lightweight · `pack()`, `setVisible()` y `setDefaultCloseOperation()` · Flow, Border, Grid y Box (cuáles estiran) · `JMenuBar`, `JMenu`, `JMenuItem` y submenús · tipos de `JOptionPane` y el padre (`this` o `null`) · `TableModel` y los `fire...` · `JScrollPane` · el modelo no conoce el almacenamiento.

---

## ACTO XIV: El orden de la taberna
*Eventos, listeners, Adapters, el controlador de pantallas, la reutilización de formularios y el CRUD completo.*
📖 **Apunte**: [`apuntes/11-eventos-y-arquitectura-swing.md`](apuntes/11-eventos-y-arquitectura-swing.md)

### Ejercicio 60: Tres formas de escuchar
📖 [Eventos y Delegation Event Model](apuntes/11-eventos-y-arquitectura-swing.md#eventos) · [Listener regular](apuntes/11-eventos-y-arquitectura-swing.md#forma-1-el-panel-es-el-listener-listener-regular) · [Listener anónimo](apuntes/11-eventos-y-arquitectura-swing.md#forma-2-listener-anónimo) · [Lambda](apuntes/11-eventos-y-arquitectura-swing.md#forma-3-lambda-java-8)

Un panel de combate con tres botones (**Atacar**, **Defender** y **Huir**) y un `JLabel` que muestra lo que pasó. Hacelo **tres veces**:
1. **Regular**: el panel `implements ActionListener`, con un solo `actionPerformed` y `e.getSource() == ...`.
2. **Anónimo**: un `new ActionListener() { ... }` por botón.
3. **Lambda**: una lambda por botón, que llama a un método privado del panel.
- Imprimí `getActionCommand()` y `getWhen()` en alguno.
- 💀 Sacá un `addActionListener`. ¿Qué pasa al hacer clic?
- 💀 En la versión anónima, intentá `JOptionPane.showMessageDialog(this, "...")`. Leé el error y arreglalo con `NombreDelPanel.this`. 📜 ¿Qué es `this` ahí adentro?
- 📜 ¿Por qué se compara `getSource()` con `==` y no con `equals()`? (Apunte 00.)
- 📜 Agregá un cuarto botón, "Lanzar hechizo", en las tres versiones. ¿En cuál tocaste más código?
- 📜 Describí qué pasa **en compilación** y qué pasa **en ejecución** cuando hacés clic en "Atacar".

### Ejercicio 61: El mismo conjuro en el menú y en el botón
📖 [Reutilizar el mismo evento](apuntes/11-eventos-y-arquitectura-swing.md#reutilizar-el-mismo-evento-en-el-menú-y-en-el-botón)

- En la ventana del Ejercicio 56, agregá un botón "Guardar partida" que haga **lo mismo** que el ítem de menú Partida > Guardar (y que Ctrl+S): **un solo** `ActionListener` registrado en los dos. Por dentro, usa tu `GuardadoDePartida` del Ejercicio 47.
- 📜 Varios TPs piden esto como "adicional". ¿Qué ganás respecto de copiar el código?

### Ejercicio 62: El ojo del contemplador (otros listeners y Adapters)
📖 [Otros listeners y los Adapters](apuntes/11-eventos-y-arquitectura-swing.md#otros-listeners-y-los-adapters)

- Hacé que el botón "Atacar" se ponga rojo cuando el mouse pasa por encima y vuelva a su color al salir, implementando **`MouseListener` completo**. Contá los métodos vacíos.
- Rehacelo con **`MouseAdapter`**. 📜 Relacionalo con lo que dicen tus notas sobre clases abstractas que implementan una interfaz.
- Con un **`WindowAdapter`** y `DO_NOTHING_ON_CLOSE`: al cerrar la ventana, preguntá "¿Abandonar la partida?".
- En el tablón del Ejercicio 59: un **doble clic** en una fila muestra la ficha del aventurero (`MouseAdapter` + `e.getClickCount() == 2`).
- **Extra**: con un `ListSelectionListener`, un `JLabel` debajo del tablón muestra el nombre del aventurero seleccionado a medida que cambia la selección.

### Ejercicio 63: El mapa de la taberna (controlador de pantallas)
📖 [El controlador de pantallas](apuntes/11-eventos-y-arquitectura-swing.md#arquitectura-de-una-aplicación-swing-el-controlador-de-pantallas) · [El código](apuntes/11-eventos-y-arquitectura-swing.md#el-código) · [validate y repaint](apuntes/11-eventos-y-arquitectura-swing.md#reemplazar-el-contenido-remove-add-validate-y-repaint) · [Pasar datos](apuntes/11-eventos-y-arquitectura-swing.md#pasar-datos-entre-pantallas)

Una sola ventana con un `PanelManager` y tres pantallas (todas `JPanel`):
- **`PanelInicio`**: los botones "Aventureros" e "Items".
- **`PanelListaAventureros`**: el tablón del Ejercicio 59, más los botones "Nuevo", "Editar" y "Volver".
- **`PanelFormularioAventurero`**: los campos y los botones "Guardar" y "Cancelar".
- **Ninguna pantalla tiene referencias a otra**: todas hablan solo con el manager.
- "Editar" lleva el aventurero seleccionado al formulario **precargado**: `manager.mostrarEdicion(personaje)`.
- 💀 Comentá el `validate()` y el `repaint()` en uno de los `mostrar...()`. ¿Qué ves al navegar? ¿Y si minimizás y restaurás la ventana?
- 📜 Contá las referencias entre pantallas con manager y sin manager (si cada pantalla conociera a las que navega). ¿Qué pasa al agregar una cuarta pantalla en cada caso?
- 📜 ¿Por qué el manager **tiene un** `JFrame` en vez de **ser** un `JFrame`? (Mirá el `Controlador` de `TP11`.)

### Ejercicio 64: El molde de los formularios (reutilización)
📖 [Reutilización de código en pantallas](apuntes/11-eventos-y-arquitectura-swing.md#reutilización-de-código-en-pantallas) · [La técnica del apunte](apuntes/11-eventos-y-arquitectura-swing.md#la-técnica-del-apunte) · [Métodos abstractos en el constructor](apuntes/11-eventos-y-arquitectura-swing.md#-cuidado-llamar-métodos-abstractos-desde-el-constructor-del-padre) · [Bugs del apunte](apuntes/11-eventos-y-arquitectura-swing.md#-ojo-con-el-código-de-los-apuntes-tiene-bugs)

Hacé el **wireframe** primero. Después:
- Un `BotoneraPanel` reutilizable (Aceptar, Cancelar y Volver; "Volver" siempre va al inicio).
- `CamposPanel`, abstracta, con `armarFormulario()`.
- `AbstractPantallaAltaPanel`, abstracta, que arma la pantalla y registra los eventos, y deja abstractos `setCamposPanel()`, `ejecutarAccionOk()` y `ejecutarAccionCancel()`.
- **Dos** pantallas concretas: **`PantallaAltaAventurero`** y **`PantallaAltaItem`** (para que se note la reutilización, necesitás una segunda entidad).
- 💀 **Reproducí el bug del apunte**: llamá a `armarPantallaPanel()` también desde el constructor de la hija. Guardá un aventurero. 🎲 ¿Cuántas filas nuevas aparecen en la tabla? Explicá por qué.
- 💀 En `CamposAventureroPanel`, declará `private JTextField nombreTxt = null;` (con el `= null` explícito). Llená el campo y apretá "Aceptar". 🎲 ¿Qué pasa? Explicalo con el **orden de ejecución de los constructores** (Acto III).
- 📜 ¿Qué patrón es `AbstractPantallaAltaPanel`? Señalá el esqueleto y los pasos.
- 📜 ¿Cuántas líneas tiene `PantallaAltaItem`? ¿Cuántas tendría sin la clase abstracta?

### Ejercicio 65: El ensayo general (CRUD completo, como en el 2º parcial)
📖 [Cómo encaja todo](apuntes/11-eventos-y-arquitectura-swing.md#cómo-encaja-todo-la-forma-del-tp) · [Excepciones entre capas](apuntes/09-jdbc-dao-capas.md#el-rol-de-las-excepciones-entre-capas)

Esta es **exactamente la consigna del segundo parcial**: *"tomando una única entidad, un CRUD completo, incluyendo manejo de excepciones y pantallas en Swing"*. Con todo lo de los Ejercicios 59 a 64:
- **Listar** (la tabla), **crear** (el formulario), **editar** (el formulario precargado) y **borrar** (con confirmación) aventureros.
- Las validaciones del `Validador` se muestran en la pantalla con el mensaje de qué campo falló.
- Arquitectura: `PanelManager` → pantallas → `PersonajeService` → `PersonajeDAO` → H2.
- **Checklist de la cátedra** (revisalo vos mismo antes de dar el ejercicio por terminado):
  - [ ] Ningún `System.out` en servicio ni en DAO.
  - [ ] Ningún `JOptionPane` fuera de las pantallas.
  - [ ] Ningún `java.sql` fuera del DAO.
  - [ ] Nombres que se documentan solos (nada de `x`, `nom` o `aux2`).
  - [ ] Las excepciones viajan con su causa y se traducen en cada capa.
  - [ ] Las pantallas no se conocen entre sí.
  - [ ] El `TableModel` no conoce el DAO.
- 📜 Preparate para **defenderlo**: explicá en voz alta, como en el oral, cada capa y por qué está separada.

> **Checkpoint Acto XIV**: evento (primer y segundo plano) · Delegation Event Model · listener y callback · regular, anónimo y lambda · `getSource()` con `==` · `this` en la anónima · Adapters · controlador de pantallas (Mediator) · `validate()` y `repaint()` · pasar datos por el manager · formularios reutilizables (Template Method) · wireframing · CRUD por capas.

---

## ACTO XV: La mazmorra despierta
*Threads: crear y lanzar, interferencia, sincronización, deadlock, `wait` y `notify`, Singleton seguro y Swing.*
📖 **Apunte**: [`apuntes/12-threads.md`](apuntes/12-threads.md)

### Ejercicio 66: Los goblins patrulleros
📖 [Qué es un thread](apuntes/12-threads.md#la-base-qué-es-un-thread) · [Crear un thread](apuntes/12-threads.md#crear-un-thread-dos-formas) · [start y no run](apuntes/12-threads.md#-start-y-no-run) · [Métodos útiles](apuntes/12-threads.md#métodos-útiles)

- `Patrulla implements Runnable`: un goblin hace 5 rondas, imprimiendo su nombre, el número de ronda y `Thread.currentThread().getName()`, con un `Thread.sleep(200)` entre ronda y ronda.
- Lanzá 3 patrullas. 🎲 Antes de correrlo, ¿podés predecir el orden de las líneas? Corrélo 3 veces y comparalo.
- 💀 Cambiá los `start()` por `run()`. ¿Qué cambia en el orden y en los nombres de los threads?
- 💀 Llamá a `start()` dos veces sobre el mismo `Thread`.
- Hacé que el `main` imprima "La patrulla terminó" **después** de que terminen las 3 (con `join()`).
- Rehacé una patrulla con `extends Thread`. 📜 ¿Por qué se prefiere `Runnable`? (Pensá en `Monstruo`.)

### Ejercicio 67: La tesorería del gremio (interferencia y sincronización) 💀
📖 [Interferencia entre threads](apuntes/12-threads.md#problema-1-interferencia-entre-threads) · [Métodos sincronizados](apuntes/12-threads.md#métodos-sincronizados) · [Bloques sincronizados](apuntes/12-threads.md#bloques-sincronizados) · [Atómicas y volatile](apuntes/12-threads.md#operaciones-atómicas-y-volatile)

Una `Tesoreria` con `int oro`, `depositar()` (`oro++`) y `retirar()` (`oro--`).
- Dos threads: uno deposita 100.000 veces y el otro retira 100.000 veces. 🎲 ¿Cuánto oro debería quedar? Corrélo 5 veces e imprimí el resultado de cada una.
- 📜 Explicá el resultado con la tabla de pasos de `c++` del apunte. ¿Qué es una condición de carrera?
- Arreglalo con `synchronized`.
- 💀 Probá arreglarlo **solo** con `volatile`. ¿Alcanza? ¿Por qué?
- Agregá `int gemas`, con sus propios métodos. Usá **dos objetos lock** distintos (`lockOro` y `lockGemas`). 📜 ¿Qué ganás respecto de sincronizar todos los métodos?
- **Extra**: rehacelo con `AtomicInteger`.

### Ejercicio 68: El intercambio maldito (deadlock)
📖 [Deadlock](apuntes/12-threads.md#deadlock-bloqueo-mutuo) · [Locks](apuntes/12-threads.md#locks-cerrojos) · [Starvation](apuntes/12-threads.md#starvation-inanición) · [Livelock](apuntes/12-threads.md#livelock)

Dos aventureros intercambian items: `public synchronized void intercambiarCon(Aventurero otro)`, que toma un item propio y llama a `otro.recibir(item)`, también `synchronized`.
- Lanzá `thorin.intercambiarCon(raistlin)` y `raistlin.intercambiarCon(thorin)` en dos threads, con un `Thread.sleep(100)` dentro de `intercambiarCon` antes de llamar al otro. 🎲 ¿Termina el programa?
- 📜 Explicá exactamente qué lock tiene cada thread y cuál está esperando.
- Arreglalo **tomando los locks siempre en el mismo orden** (por ejemplo, primero el del aventurero de menor `id`), con bloques `synchronized`.
- 📜 Inventá un ejemplo de **starvation** y uno de **livelock** en la taberna.

### Ejercicio 69: El yunque del herrero (wait y notify)
📖 [Comunicación entre threads](apuntes/12-threads.md#comunicación-entre-threads-wait-notify-y-notifyall) · [Reglas](apuntes/12-threads.md#las-reglas-preguntas-seguras-de-final) · [Productor-consumidor](apuntes/12-threads.md#productor-consumidor)

- Implementá el `Yunque` del apunte (entra un arma por vez).
- Un thread `Herrero` forja 6 armas, con un `sleep` al azar entre cada una. Dos threads `Aventurero` retiran 3 armas cada uno.
- 💀 Primero hacelo con un **busy loop** (`while (arma == null) {}`) y contá cuántas vueltas da el loop en total. Después pasalo a `wait()` y `notifyAll()`.
- 💀 Llamá a `wait()` desde un método que **no** es `synchronized`. ¿Qué excepción sale?
- 💀 Cambiá el `while (arma == null)` por un `if`. Con dos aventureros esperando y `notifyAll()`, 🎲 ¿puede alguno retirar un arma `null`? Explicá el escenario.
- 📜 ¿Qué diferencia hay entre `wait()` y `Thread.sleep()` respecto del lock? ¿Y entre `notify()` y `notifyAll()`?

### Ejercicio 70: El DM es único, incluso entre threads
📖 [Apunte 05: Singleton, conclusiones](apuntes/05-patrones-de-diseno.md#conclusiones-y-problemas) · [Métodos sincronizados](apuntes/12-threads.md#métodos-sincronizados) · [Atómicas y volatile](apuntes/12-threads.md#operaciones-atómicas-y-volatile)

- A tu `DungeonMaster` lazy del Ejercicio 35, agregale un contador estático de instancias creadas y un `Thread.sleep(50)` dentro del constructor (para agrandar la ventana del problema).
- Lanzá 10 threads que llamen a `getInstance()` al mismo tiempo. 🎲 ¿Cuántas instancias se crean? Corrélo varias veces.
- Arreglalo de las tres formas del apunte: `synchronized` en `getInstance()`, **eager** y **double-checked locking** con `volatile`.
- 📜 ¿Cuál elegirías para el TP y por qué? ¿Por qué el double-checked necesita `volatile`?

### Ejercicio 71: La taberna no se congela (threads y Swing)
📖 [Threads y Swing](apuntes/12-threads.md#threads-y-swing)

- En la ventana del Acto XIII, un botón "Explorar la mazmorra" hace `Thread.sleep(5000)` adentro del `actionPerformed` y después cambia un `JLabel` a "¡Volviste con oro!". 💀 Mientras espera, intentá mover la ventana o apretar otro botón. ¿Qué pasa?
- Arreglalo: la exploración corre en **otro thread**, y la actualización del `JLabel` vuelve al EDT con `SwingUtilities.invokeLater(...)`.
- 📜 ¿Por qué se congelaba? ¿Por qué no se debería tocar el `JLabel` directamente desde el otro thread?
- **Extra**: rehacelo con `SwingWorker` y una `JProgressBar` que avance durante la exploración.

> **Checkpoint Acto XV**: thread, main-thread y current-thread · `Runnable` contra `extends Thread` · `start()` contra `run()` · `sleep` y `join` · no determinismo · interferencia y condición de carrera · ocurre-antes-de · `synchronized` y locks (de quién es el lock) · bloques sincronizados · reentrancia · `volatile` no alcanza para `c++` · deadlock, starvation y livelock · bloque protegido, `wait`, `notify` y `notifyAll` (en un `while` y dentro de `synchronized`) · Singleton seguro · EDT.

---

## 🐉 JEFE FINAL: La Crónica del Dragón

> El desafío que integra **toda la materia**. Tiene la forma de un TP integrador: entre **4 y 6 entidades**, **diseño orientado a objetos** como lo que se evalúa, una aplicación de escritorio con **Swing**, **capas**, **DAO** y **excepciones**, y una **defensa oral**.
>
> Construilo **por etapas** (cada una cierra con algo que funciona) y **reutilizá** todo lo que hiciste en los actos: la idea es ensamblar, no empezar de cero.

### La aplicación

Una aplicación de escritorio para el Dungeon Master: **gestiona la campaña** (aventureros, items, misiones y el bestiario) y **resuelve combates por turnos**.

**Entidades** (5): `Personaje` (con su jerarquía), `Monstruo` (con la suya), `Item`, `Mision` y `Combate` (el registro de cada combate resuelto).

### Etapa 1: el modelo (Actos I a X)
📖 [Tu resumen](Otras%20notas,%20comparar.md) · [Apunte 00](apuntes/00-igualdad-y-composicion.md) · [Apunte 05](apuntes/05-patrones-de-diseno.md) · [Apunte 07](apuntes/07-colecciones.md)

1. **Jerarquías**: `Personaje` (abstracta) → `Guerrero`, `Picaro` y `Lanzador` (abstracta) → `Mago` y `Clerigo`. `Monstruo` (abstracta) → `Goblin`, `Dragon` y `Dracolich`.
2. **`Combatiente`**: la interfaz de **todo** lo que pelea, con `getNombre()`, `getHp()`, `estaVivo()`, `recibirDanio(int)` y `Accion elegirAccion(Grupo<? extends Combatiente> enemigos)`. La implementan personajes y monstruos.
3. **Strategy**: cada combatiente **tiene una** `FormaDeAtacar` y una `EstrategiaDeTirada` (Ejercicios 30 y 32), intercambiables durante el combate (pociones, bendiciones, maldiciones).
4. **State**: el `Picaro` con sus estados (Ejercicio 34). **Además**, todo `Combatiente` puede quedar `Aturdido` o `Envenenado` (pensá dónde va ese estado para no repetir código).
5. **Template Method**: el **turno** de cualquier combatiente sigue siempre el mismo esqueleto (`final`): inicio del turno (hook: efectos de estado), elegir la acción, ejecutarla y fin del turno (hook).
6. **Igualdad**: `equals()` y `hashCode()` en `Item` y en `Personaje` (por `id`).
7. **Colecciones**: `Grupo<T extends Combatiente>` (Ejercicio 40); el bestiario como `Map<String, Monstruo>`; el inventario como `Map<Item, Integer>`; y el ranking de aventureros con un `Comparable` (por nivel) y al menos dos `Comparator`.
8. **Regla de oro del combate**: la clase que resuelve el combate **no usa `instanceof` ni casteos**. Si sentís que los necesitás, falta un método en el contrato de `Combatiente`.
9. **Encapsulamiento**: ningún atributo público salvo las constantes, y nada de setters de HP (se cambia con `recibirDanio` y `curar`).

✅ Hito: un `main` de consola que arma dos grupos y resuelve un combate completo.

### Etapa 2: la persistencia (Actos XI y XII)
📖 [Apunte 08](apuntes/08-entrada-salida.md) · [Apunte 09](apuntes/09-jdbc-dao-capas.md)

10. **DAOs** de `Personaje`, `Item` y `Mision` sobre **H2**, usando tu librería de base de datos del Ejercicio 53.
11. **Implementaciones alternativas**: al menos el `PersonajeDAO` también en memoria o en archivo, intercambiable **en una línea**.
12. **Transacción**: comprarle un item al mercader (Ejercicio 51), y repartir la recompensa de una misión entre todo el grupo (todo o nada).
13. **Archivos**: la **crónica** de cada combate en un archivo de texto (Ejercicio 43), con **exportar la crónica** usando tu librería de E/S (Ejercicio 45), y **guardar y cargar el combate en curso** con serialización (Ejercicio 47).
14. **Capas y excepciones**: `dnd.entidades`, `dnd.dao`, `dnd.servicio` y `dnd.ui`, con `DAOException` → `ServiceException` → `JOptionPane`. Las reglas de negocio van **en los servicios**: nivel máximo, nombres únicos, no aceptar una misión sin aventureros vivos, no comprar sin oro suficiente.
15. **Validación**: todo dato que ingresa el usuario pasa por tu `Validador` (Ejercicio 46).

✅ Hito: el mismo combate de la etapa 1, pero cargando los grupos desde la base y guardando la crónica.

### Etapa 3: la interfaz (Actos XIII y XIV)
📖 [Apunte 10](apuntes/10-swing.md) · [Apunte 11](apuntes/11-eventos-y-arquitectura-swing.md)

16. **Una sola ventana** con un **`PanelManager`**. Las pantallas no se conocen entre sí.
17. **CRUD completo** de aventureros y de items, con **formularios reutilizables** (Ejercicio 64): tablón (`JTable` con su `TableModel`, desacoplado del almacenamiento), alta, edición precargada y baja con confirmación.
18. **Pantalla de misiones**: elegir los aventureros desde una lista y la misión desde un `JComboBox`.
19. **Pantalla de combate**: los dos grupos en dos tablas, los botones de acción para el aventurero que tiene el turno y un `JTextArea` con la crónica en vivo.
20. **Menú y botones** con el **mismo listener** para Guardar y Cargar, con mnemónicos y atajos.
21. **Diálogos** para errores, confirmaciones y el resultado del combate.

✅ Hito: se puede jugar un combate completo desde la ventana, sin tocar la consola.

### Etapa 4: la mazmorra despierta (Acto XV)
📖 [Apunte 12](apuntes/12-threads.md)

22. **Los monstruos piensan en otro thread**: el turno de los monstruos se resuelve fuera del EDT, con una pausa entre acción y acción para que se vea en la crónica, y actualizando la pantalla con `invokeLater` (o `SwingWorker`). **La ventana nunca se congela.**
23. El `DungeonMaster` (la bitácora) y la `ConexionDB` son **Singletons seguros para threads**.
24. **Autoguardado**: un thread guarda la partida cada 60 segundos. Pensá qué recurso comparte con el combate y **sincronizalo** sin provocar un deadlock.

✅ Hito: la versión final.

### La defensa oral

Respondé en voz alta, con tu código abierto, como el día del final:
1. ¿Dónde usaste **herencia**, dónde **interfaces** y dónde **composición**? Justificá cada una.
2. ¿Dónde hay **agregación** y dónde **composición**?
3. Mostrá cada **patrón**: ¿qué problema resuelve **en tu código**? ¿Por qué `FormaDeAtacar` es Strategy y el estado del pícaro es State?
4. ¿Por qué la regla 8 (sin `instanceof` en el combate) es una buena señal de diseño? ¿Qué método agregaste al contrato para cumplirla?
5. **La prueba del Paladín**: agregá en vivo un `Paladin` que ataca con espada y cura aliados. ¿Cuántas clases **creaste** y cuántas **modificaste**?
6. Cambiá en vivo el DAO de H2 por el de memoria. ¿Qué tocaste?
7. Seguí el recorrido completo de un clic en "Guardar aventurero": del listener a la base, y de vuelta, con una excepción.
8. ¿Qué acoplamiento evitaste en el `TableModel`? ¿Y en las pantallas?
9. ¿Qué pasaría si quitaras el `synchronized` del autoguardado?
10. ¿Qué pasa si un aventurero cargado de la base y uno que está en memoria tienen el mismo `id`? ¿`==` o `equals()`?
11. ¿Qué excepciones son chequeadas y cuáles no? ¿Por qué?
12. ¿Qué cambiarías si en vez de H2 tuvieras que usar archivos? ¿Y si mañana fuera una aplicación web?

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
