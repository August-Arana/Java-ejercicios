# Patrones de diseño: Strategy, Template Method, State y Singleton

> **De dónde sale esto**: Materia 05/04, *Patrones de diseño comunes*.
> **Antes leé**: `00-igualdad-y-composicion.md` (la parte de composición sobre herencia). Este apunte arranca justo donde termina ese.
> Ejercicios: **Acto IX** de la guía de D&D.

---

## ¿Qué es un patrón de diseño?

Es una **solución probada para un problema de diseño que aparece una y otra vez**. No es código para copiar y pegar: es una "receta" de cómo organizar clases e interfaces, con nombre propio, para que cuando digas "acá usé un Strategy" cualquier programador entienda qué hiciste.

La materia ve cuatro patrones. Para cada uno, lo importante para el final es:
1. **Qué problema resuelve** (el "antes").
2. **El enunciado** (la definición formal, casi textual).
3. **Cómo se arma** (qué clases, interfaces y relaciones tiene).
4. **Cómo se diferencia de los otros**, sobre todo Strategy contra State.

Los tres principios de diseño del apunte anterior son la base de todo esto:
1. Encapsular lo que varía.
2. Programar contra una interfaz, no contra una implementación.
3. Favorecer la composición por sobre la herencia.

---

## Strategy

### El problema

Es exactamente la Batalla del futuro: tengo distintas **formas de** hacer algo (atacar, volar...), quiero poder **intercambiarlas**, incluso en runtime, y no quiero que esa decisión quede atrapada en una jerarquía de clases.

### La solución

Lo que ya hicimos en el apunte anterior **es** el patrón Strategy:
- Cada "forma de" es un **algoritmo**. Todas las formas de atacar son una **familia de algoritmos**.
- La familia se define con una **interfaz** (`FormaDeAtacar`).
- Cada algoritmo concreto es una **clase** que la implementa (`AtacarConRayos`, `AtacarConMisiles`).
- La clase que usa el algoritmo (el **contexto**, `SistemaDeArmas`) **tiene una** referencia a la interfaz y le **delega** el trabajo.

```java
// La estrategia: define la familia de algoritmos
public interface FormaDeAtacar {
    void atacar();
}

// Estrategias concretas: cada algoritmo de la familia
public class AtacarConRayos implements FormaDeAtacar {
    public void atacar() { System.out.println("Lanzo rayos"); }
}

public class AtacarConMisiles implements FormaDeAtacar {
    public void atacar() { System.out.println("Lanzo misiles"); }
}

// El contexto: usa una estrategia sin saber cual es
public class SistemaDeArmas {
    private FormaDeAtacar formaDeAtacar;

    public SistemaDeArmas(FormaDeAtacar formaDeAtacar) {
        this.formaDeAtacar = formaDeAtacar;
    }

    public void ejecutarAtaque() {
        formaDeAtacar.atacar();      // delega
    }

    public void setFormaDeAtacar(FormaDeAtacar formaDeAtacar) {
        this.formaDeAtacar = formaDeAtacar;  // se puede cambiar en runtime
    }
}
```

```java
SistemaDeArmas robot = new SistemaDeArmas(new AtacarConRayos());  // el CLIENTE elige la estrategia
robot.ejecutarAtaque();                                // Lanzo rayos
robot.setFormaDeAtacar(new AtacarConMisiles());
robot.ejecutarAtaque();                                // Lanzo misiles
```

### Enunciado (para el final)

> **Strategy define una familia de algoritmos encapsulados de forma tal que puedan intercambiarse. El patrón Strategy permite variar entre diferentes algoritmos sin afectar a los clientes que los usan.**

### Partes del patrón (el UML estándar)

```
 Contexto  ───tiene una───▶  <<interface>> Estrategia
 (SistemaDeArmas)                 + algoritmo()
                                       ▲
                          ┌────────────┼────────────┐
                   EstrategiaA    EstrategiaB    EstrategiaC
```

- **Contexto**: la clase que necesita el comportamiento. Tiene una referencia a la estrategia.
- **Estrategia**: la interfaz común a todos los algoritmos.
- **Estrategias concretas**: cada implementación.

> Un detalle que vas a ver más adelante: cuando ordenamos una lista con un `Comparator` (apunte de colecciones), estamos usando un Strategy. El `Comparator` es "la forma de comparar", y la lista la usa sin saber cuál es.

---

## Template Method

### El problema

Strategy encapsula algoritmos **enteros**. Pero a veces tengo un algoritmo que **siempre tiene los mismos pasos**, y lo único que cambia son **algunos** de esos pasos.

En el juego, cada vehículo ejecuta una misión:
- Un **avión**: sale del hangar y despega, va al objetivo, cumple la orden, vuelve volando y aterriza.
- Un **tanque**: sale de la base, va al objetivo, cumple la orden, se desplaza a la base.

```java
public class Avion {
    public void ejecutarMision() {
        despegar();
        irAlObjetivo();
        cumplirOrden();
        aterrizar();
    }
    private void despegar()     { System.out.println("Salgo del hangar y despego"); }
    private void irAlObjetivo() { System.out.println("Voy al objetivo"); }   // IGUAL al tanque
    private void cumplirOrden() { System.out.println("Cumplo la orden"); }   // IGUAL al tanque
    private void aterrizar()    { System.out.println("Vuelvo volando y aterrizo"); }
}

public class Tanque {
    public void ejecutarMision() {
        salir();
        irAlObjetivo();
        cumplirOrden();
        regresar();
    }
    private void salir()        { System.out.println("Salgo de la base"); }
    private void irAlObjetivo() { System.out.println("Voy al objetivo"); }   // repetido
    private void cumplirOrden() { System.out.println("Cumplo la orden"); }   // repetido
    private void regresar()     { System.out.println("Me desplazo a la base"); }
}
```

Puesto lado a lado, **se duplica código**. Y si mirás bien, "despegar" y "salir" son el mismo paso conceptual (**comenzar la misión**), igual que "aterrizar" y "regresar" (**volver a la base**). El **mecanismo** de ejecutar una misión es siempre igual:

1. Comenzar la misión.
2. Ir al objetivo.
3. Cumplir la orden.
4. Volver a la base.

### La solución

Llevamos ese algoritmo a una **clase abstracta padre**, en **un solo método**: el **template method**, el método plantilla. Los pasos que son iguales para todos se implementan ahí mismo. Los pasos que cambian quedan **abstractos** para que los implemente cada hija.

```java
public abstract class VehiculoArmado {

    // EL TEMPLATE METHOD: la plantilla del algoritmo.
    // Es final: las hijas NO pueden cambiar la estructura del algoritmo.
    public final void ejecutarMision() {
        comenzarMision();
        irAlObjetivo();
        cumplirOrden();
        volverABase();
    }

    // Pasos que varian: abstractos, los implementa cada hija
    protected abstract void comenzarMision();
    protected abstract void volverABase();

    // Pasos que son iguales para todos: implementados una sola vez
    private void irAlObjetivo() { System.out.println("Voy al objetivo"); }
    private void cumplirOrden() { System.out.println("Cumplo la orden"); }
}

public class Avion extends VehiculoArmado {
    protected void comenzarMision() { System.out.println("Salgo del hangar y despego"); }
    protected void volverABase()    { System.out.println("Vuelvo volando y aterrizo"); }
}

public class Tanque extends VehiculoArmado {
    protected void comenzarMision() { System.out.println("Salgo de la base"); }
    protected void volverABase()    { System.out.println("Me desplazo a la base"); }
}
```

```java
VehiculoArmado v = new Avion();
v.ejecutarMision();   // la plantilla del padre, con los pasos del avion
v = new Tanque();
v.ejecutarMision();   // misma plantilla, pasos del tanque
```

### Las dos palabras clave de este patrón

- **`abstract` en los pasos que varían**: **obliga** a cada hija a implementarlos (el contrato que ya conocés).
- **`final` en el template method**: **impide** que una hija lo sobreescriba. ¿Por qué? Si una hija pudiera redefinir el método plantilla entero, estaría reemplazando todo el algoritmo, y eso ya sería un Strategy, no un Template Method. La plantilla **no se toca**: solo se completan sus huecos.

> Repaso de `final` en métodos: un método `final` no se puede sobreescribir. (En atributos, `final` significa que no se puede reasignar. En clases, que no se puede heredar.)

### "Hooks" (ganchos)

El apunte habla de proveer **hooks** sobre los pasos del algoritmo. Un hook es un paso que la plantilla llama y que las hijas **pueden** redefinir, pero **no están obligadas** a hacerlo, porque tiene una implementación por defecto en el padre:

```java
public final void ejecutarMision() {
    comenzarMision();
    irAlObjetivo();
    cumplirOrden();
    if (debeReportar()) {        // hook: por defecto si
        enviarReporte();
    }
    volverABase();
}

protected boolean debeReportar() {
    return true;                 // implementacion por defecto
}
```

Un `Senuelo` podría sobreescribir `debeReportar()` para devolver `false`, y nadie más tiene que tocar nada.

### Qué se logra

- El algoritmo queda **encapsulado en un solo lugar**. Cualquier cambio a la estructura se hace una vez.
- La clase con el template method **concentra el conocimiento del algoritmo**. Las hijas solo saben hacer **sus** pasos.
- La plantilla funciona como un pequeño **framework**: cualquier vehículo nuevo se enchufa implementando **algunos** pasos, no todos.

### Enunciado (para el final)

> **Template Method define el esqueleto (la plantilla) de un algoritmo en un solo método, cediendo a las subclases la implementación de algunos pasos. Permite a las subclases redefinir algunos pasos de un algoritmo sin alterar su estructura.**

### Strategy contra Template Method

| | Strategy | Template Method |
|---|---|---|
| Qué varía | El algoritmo **entero** | **Algunos pasos** del algoritmo |
| Mecanismo | **Composición** (el contexto tiene una estrategia) | **Herencia** (las hijas completan pasos abstractos) |
| ¿Se cambia en runtime? | Sí, con un setter | No, queda fijo según la subclase |

---

## State

### El problema

Un tanque tiene un sistema de tiro: se carga el arma, se dispara y vuelve a empezar. Pero el sistema pasa por distintas **situaciones**: puede estar **desarmado** (apagado), **armado sin munición**, o **listo para disparar**. Cada vez que alguien interactúa con él, **cambia de situación**: si le queda una sola bala y dispara, queda sin munición.

Esto es un **diagrama de estados**: estados y transiciones.

```
              armar()                  cargar()
 DESARMADO ───────────▶ SIN MUNICION ───────────▶ LISTO
     ▲                        ▲                     │
     │ desarmar()             └──── disparar() ─────┘  (cuando se acaba la municion)
     └────────────────────────────────────────────────
```

### El approach ingenuo: un atributo y muchos if

```java
public class SistemaDeTiro {
    public static final int DESARMADO = 0;
    public static final int SIN_MUNICION = 1;
    public static final int LISTO = 2;

    private int estado = DESARMADO;
    private int balas = 0;

    public void disparar() {
        if (estado == DESARMADO) {
            System.out.println("No puedo disparar, estoy desarmado");
        } else if (estado == SIN_MUNICION) {
            System.out.println("Click... no hay balas");
        } else if (estado == LISTO) {
            System.out.println("BOOM");
            balas--;
            if (balas == 0) {
                estado = SIN_MUNICION;
            }
        }
    }

    public void cargar(int cantidad) {
        if (estado == DESARMADO) { ... } else if (estado == SIN_MUNICION) { ... } else if ...
    }

    public void armar() { /* otra cadena de if */ }
    public void desarmar() { /* y otra mas */ }
}
```

No tiene nada de *malo*: funciona. El problema aparece cuando **agregás o sacás un estado** (por ejemplo "recalentado"): hay que tocar **todos** los if-else de **todos** los métodos. La lógica de cada estado está **desparramada**, y un cambio de estado se confunde con una simple asignación de una variable.

### La solución

Encapsular **cada estado en su propia clase**:

1. Definir una **interfaz** con **cada operación que puede provocar un cambio de estado** (cada transición).
2. Implementar **cada estado posible en una clase**. Cada una sabe cómo actuar en ese estado y **a qué estado pasar**.
3. **Eliminar todo el código condicional.** El contexto delega en su estado actual.

```java
// 1. La interfaz con todas las transiciones
public interface EstadoDeTiro {
    void armar(SistemaDeTiro sistema);
    void desarmar(SistemaDeTiro sistema);
    void cargar(SistemaDeTiro sistema, int cantidad);
    void disparar(SistemaDeTiro sistema);
}

// 2. Un estado por clase
public class Desarmado implements EstadoDeTiro {
    public void armar(SistemaDeTiro sistema) {
        System.out.println("Sistema armado");
        sistema.setEstado(new SinMunicion());   // la transicion la decide el estado
    }
    public void desarmar(SistemaDeTiro sistema) { System.out.println("Ya estoy desarmado"); }
    public void cargar(SistemaDeTiro sistema, int cantidad) { System.out.println("Primero hay que armar"); }
    public void disparar(SistemaDeTiro sistema) { System.out.println("No puedo disparar, estoy desarmado"); }
}

public class SinMunicion implements EstadoDeTiro {
    public void armar(SistemaDeTiro sistema) { System.out.println("Ya estoy armado"); }
    public void desarmar(SistemaDeTiro sistema) { sistema.setEstado(new Desarmado()); }
    public void cargar(SistemaDeTiro sistema, int cantidad) {
        sistema.agregarBalas(cantidad);
        sistema.setEstado(new Listo());
    }
    public void disparar(SistemaDeTiro sistema) { System.out.println("Click... no hay balas"); }
}

public class Listo implements EstadoDeTiro {
    public void armar(SistemaDeTiro sistema) { System.out.println("Ya estoy armado"); }
    public void desarmar(SistemaDeTiro sistema) { sistema.setEstado(new Desarmado()); }
    public void cargar(SistemaDeTiro sistema, int cantidad) { sistema.agregarBalas(cantidad); }
    public void disparar(SistemaDeTiro sistema) {
        System.out.println("BOOM");
        sistema.gastarBala();
        if (sistema.getBalas() == 0) {
            sistema.setEstado(new SinMunicion());
        }
    }
}

// 3. El contexto: ni un if sobre el estado, solo delega
public class SistemaDeTiro {
    private EstadoDeTiro estado = new Desarmado();
    private int balas = 0;

    public void armar()               { estado.armar(this); }
    public void desarmar()            { estado.desarmar(this); }
    public void cargar(int cantidad)  { estado.cargar(this, cantidad); }
    public void disparar()            { estado.disparar(this); }

    void setEstado(EstadoDeTiro estado) { this.estado = estado; }
    void agregarBalas(int cantidad)     { this.balas += cantidad; }
    void gastarBala()                   { this.balas--; }
    int getBalas()                      { return balas; }
}
```

(El `if (balas == 0)` que queda dentro de `Listo` no es un if sobre el estado: es lógica propia del estado "listo".)

```java
SistemaDeTiro tiro = new SistemaDeTiro();
tiro.disparar();   // No puedo disparar, estoy desarmado
tiro.armar();      // Sistema armado
tiro.disparar();   // Click... no hay balas
tiro.cargar(1);
tiro.disparar();   // BOOM (y pasa solo a SinMunicion)
tiro.disparar();   // Click... no hay balas
```

**Mismo objeto, mismo método `disparar()`, comportamiento distinto según el estado.** Para agregar el estado "Recalentado" creo **una clase nueva**, y solo toco los estados que transicionan hacia él.

### ¿Quién maneja las transiciones?

- **Los propios estados** (como en el ejemplo): cada estado sabe por qué cambia, cuándo y hacia dónde. Es más flexible, pero **acopla un poco**: un estado tiene que conocer a otros estados.
- **El contexto**: centraliza las transiciones. Los estados quedan más independientes, pero el contexto vuelve a tener lógica condicional.

El apunte dice que en algunos casos conviene que el propio sistema administre los cambios. No hay una única respuesta correcta: hay que justificar.

### Enunciado (para el final)

> **El patrón State permite a un objeto alterar su comportamiento de acuerdo con su estado interno.**

### Conclusiones (ventajas y desventajas)

**Ventajas:**
- Da una **visión clara de qué hace el objeto en cada estado**: está todo en una clase, no repartido entre if-else de varios métodos.
- Da una **visión clara de los cambios de estado**: un `setEstado(new Listo())` se lee como una transición. Con constantes, cambiar de estado parece una asignación más.
- Al estar encapsulados, se **reducen los errores** y la posibilidad de dejar al contexto en un estado **inconsistente**.
- **Agregar o sacar estados** es mucho más fácil.

**Desventaja:**
- **Más estados implican más clases**: hay que escribir más código y se crean más objetos, que consumen más memoria.

---

## Strategy contra State: iguales en forma, distintos en intención

Si dibujás el UML de los dos, **son iguales**: un contexto que tiene una referencia a una interfaz, con varias implementaciones. La diferencia es **para qué** se usa:

| | Strategy | State |
|---|---|---|
| Intención | Elegir **cómo** hacer algo (qué algoritmo) | Que el objeto **se comporte distinto según su situación** |
| ¿Quién elige la implementación? | El **cliente**, desde afuera (`setFormaDeAtacar(...)`) | El **propio objeto o sus estados**, solos, a medida que pasan cosas |
| ¿El cliente conoce las implementaciones? | Sí, él elige cuál | Casi no: el estado está encapsulado |
| ¿Cuánto cambia? | Normalmente hay **una estrategia adecuada** para cada problema y queda fija mientras dura | Cambia **seguido**, con cada interacción |
| Reemplaza a... | Una **herencia** (elegir una subclase) | Un montón de **condicionales** sobre un atributo "estado" |

La frase del apunte: **"Está bueno pensar al Strategy como una herencia"**. Una vez elegida la estrategia, queda fija hasta que termina el problema; para cambiarla, hay que componer el contexto con otro objeto. En cambio, el State existe para **reemplazar varios condicionales** que alteran el funcionamiento del contexto.

> **Para decidir**: si el cambio lo provoca alguien **de afuera** que elige una forma, es Strategy. Si el cambio **sucede solo** como consecuencia de lo que le pasa al objeto, es State.

---

## Singleton

### El problema

Hay objetos de los que necesitamos **una sola instancia** en toda la aplicación:
- Contenedores de **preferencias o configuración**.
- Diálogos, editores, el **historial de acciones**.
- Objetos que usan **recursos limitados** (por ejemplo, la conexión a una base de datos).
- Objetos **costosos de construir** que no cambian durante toda la ejecución.

Y además queremos **acceso global**: poder obtenerlo desde cualquier parte.

### ¿Por qué no una variable `public static`?

```java
public class Juego {
    public static Mapa mapa = new Mapa();   // "global"
}
```

- **Rompe el encapsulamiento y el ocultamiento de información**: cualquiera puede leerla **y reasignarla** sin control (`Juego.mapa = null;`).
- **No controlás cuándo se crea**. Si el objeto es costoso, queda creado desde que arranca el programa, aunque el usuario nunca lo use. Eso puede ser una espera inaceptable al iniciar.
- **No impide crear otras instancias**: nada me frena de hacer `new Mapa()` en otro lado.

### La solución

```java
public class Mapa {

    // 1. La unica instancia, guardada en un atributo de CLASE y privado
    private static Mapa instancia;

    // 2. Constructor PRIVADO: nadie de afuera puede hacer new Mapa()
    private Mapa() {
        System.out.println("Cargando el mapa (operacion costosa)...");
    }

    // 3. Punto de acceso global
    public static Mapa getInstance() {
        if (instancia == null) {       // la primera vez, la crea (lazy loading)
            instancia = new Mapa();
        }
        return instancia;              // las demas veces, devuelve la misma
    }

    // ...y despues es una clase normal: atributos, getters, setters, metodos
    public void mostrar() { ... }
}
```

```java
Mapa m1 = Mapa.getInstance();   // "Cargando el mapa..." (solo esta vez)
Mapa m2 = Mapa.getInstance();   // no imprime nada
m1 == m2;                       // true: es LA MISMA instancia (identidad!)

Mapa m3 = new Mapa();           // NO COMPILA: el constructor es privado
```

Las tres piezas son: **constructor privado**, **atributo estático privado con la instancia** y **método estático `getInstance()`**. Fijate que es todo lo que viste en el apunte de ambientes estáticos: el `getInstance()` es un método de clase porque **todavía no existe** ninguna instancia a la cual llamarle un método.

### Lazy contra eager

- **Lazy loading** (sobre demanda), como en el ejemplo: se crea la primera vez que alguien la pide. Si nadie la pide, nunca se crea.
- **Eager initialization**: se crea apenas se carga la clase.
  ```java
  private static final Mapa instancia = new Mapa();
  public static Mapa getInstance() { return instancia; }
  ```
  Es más simple, y además es segura con threads, pero se crea aunque no se use.

### Enunciado (para el final)

> **Singleton provee la certeza de que haya siempre SOLO UNA INSTANCIA de una clase determinada y, a la vez, provee un punto de acceso global a ella.**

### Conclusiones y problemas

- **Solo la clase Singleton crea el Singleton**, gracias al constructor privado. Los clientes solo obtienen una referencia con `getInstance()`.
- El acceso es global como una variable, pero es **una clase con todos sus beneficios**: atributos privados, getters, setters y métodos.

**Problemas que menciona el apunte:**

1. **Threads**: si dos hilos llaman a `getInstance()` **al mismo tiempo** la primera vez, los dos pueden ver `instancia == null` y crear **dos** instancias. (Threads es el último tema de la materia; volvé a esto cuando lo veas.) Hay tres salidas:
   1. Poner **`synchronized`** en `getInstance()`. Es lo más simple, pero vuelve más lento **cada** llamado, cuando en realidad solo hacía falta la primera vez. Sirve si la performance no importa.
   2. Usar **eager initialization**: sin chequeo por `null`, no hay problema.
   3. Usar **double-checked locking**: sincronizar solo si todavía es `null`.
      ```java
      public class Singleton {
          private volatile static Singleton instancia;   // volatile: todos los threads ven el valor actualizado
          private Singleton() {}

          public static Singleton getInstance() {
              if (instancia == null) {                   // 1er chequeo, sin sincronizar
                  synchronized (Singleton.class) {
                      if (instancia == null) {           // 2do chequeo, ya sincronizado
                          instancia = new Singleton();
                      }
                  }
              }
              return instancia;
          }
      }
      ```
2. **Rompe el principio de "una clase, una responsabilidad"**: la clase hace lo suyo **y además** se gestiona a sí misma como instancia única. El apunte lo acepta como excepción: a veces es mucho más simple que otra solución.
3. **No se puede heredar**: el constructor es privado, así que una subclase no puede llamar a `super()`. Hacerlo público rompe el patrón, y además las hijas compartirían la misma variable estática.

> **Dónde lo vas a usar en la materia**: la **conexión a la base de datos** (apunte de JDBC) es el ejemplo típico de Singleton.

---

## Resumen de una línea por patrón

| Patrón | En una línea | Mecanismo |
|---|---|---|
| **Strategy** | Familia de algoritmos intercambiables | Composición + interfaz |
| **Template Method** | Esqueleto fijo de un algoritmo; las hijas completan algunos pasos | Herencia + `abstract` + `final` |
| **State** | El objeto cambia su comportamiento según su estado interno | Composición + interfaz, un estado por clase |
| **Singleton** | Una sola instancia con acceso global | Constructor privado + `static` |

## Lo que te pueden preguntar en el final

- Enunciá el patrón X. ¿Qué problema resuelve?
- ¿En qué se parecen y en qué se diferencian Strategy y State?
- En Template Method, ¿por qué el método plantilla es `final`? ¿Por qué algunos pasos son `abstract`?
- ¿Qué es un hook?
- Strategy contra Template Method: ¿composición o herencia? ¿Cuál permite cambiar en runtime?
- ¿Por qué Singleton tiene el constructor privado? ¿Por qué `getInstance()` es estático?
- ¿Qué problema tiene Singleton con los threads? ¿Cómo se soluciona?
- ¿Por qué no alcanza con una variable `public static`?
- Dado un código con muchos `if (estado == ...)`, ¿qué patrón aplicarías y cómo?
