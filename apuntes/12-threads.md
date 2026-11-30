# Threads: hilos de ejecución, sincronización, wait y notify

> **De dónde sale esto**
> - Materia 12 (la carpeta se llama "Fundamentos y arquitectura para acceso a base de datos", pero adentro es threads): *Relaciones entre threads, sincronización de threads. Compartir datos entre threads, uso de wait y notify*.
> - El apunte **da por sabido** cómo crear y lanzar un thread: eso está en los videos *Introducción a threads* y *Ejercicios básicos de hilos*. La primera parte de este apunte ("La base") cubre eso con Java estándar, para que no tengas que ver los videos.
> - (El PDF de Eckel que está en la carpeta 11 **no es de threads**: es el capítulo de Swing de *Piensa en Java*.)
>
> **Antes leé**: `05-patrones-de-diseno.md` (el Singleton y los threads).
> Ejercicios: **Acto XV** de la guía de D&D.

---

## La base: qué es un thread

Hasta ahora, tus programas hacían **una cosa por vez**: una instrucción detrás de la otra, desde el `main` hasta el final. Eso es **un solo hilo de ejecución**.

Un **thread** (hilo) es **una secuencia de ejecución independiente dentro de un programa**. Con varios threads, tu programa puede hacer **varias cosas "al mismo tiempo"**: en una partida, mientras el jugador elige qué hacer, los monstruos se mueven, la música suena y la partida se autoguarda.

- Todo programa arranca con **un thread**: el **main-thread** (thread principal), que es el que ejecuta el `main`.
- El **current-thread** (thread actual) es **el que está ejecutando cierta porción de código en este momento**. `Thread.currentThread()` te lo devuelve, y `.getName()` te da su nombre (`"main"`, `"Thread-0"`, `"Thread-1"`...).
- **Todos los threads de un programa comparten la misma memoria**: los mismos objetos, los mismos atributos. Esa es su ventaja (se comunican fácil) y también su gran problema, como vas a ver.

> **Concurrencia**: si la computadora tiene varios núcleos, los threads pueden correr **realmente en paralelo**. Si no, el sistema operativo los **intercala** muy rápido (un poco de uno, un poco de otro). En los dos casos, **vos no controlás el orden**: lo decide el sistema (el *scheduler*). **El comportamiento de los threads no es determinístico.**

### Crear un thread: dos formas

**Forma 1: implementar `Runnable`** (la recomendada)

`Runnable` es una interfaz con **un solo método**: `void run()`. Ahí va **lo que el thread tiene que hacer**.

```java
public class Patrulla implements Runnable {
    private String guardia;

    public Patrulla(String guardia) {
        this.guardia = guardia;
    }

    @Override
    public void run() {                       // el "trabajo" del thread
        for (int ronda = 1; ronda <= 3; ronda++) {
            System.out.println(guardia + " hace la ronda " + ronda
                    + " [" + Thread.currentThread().getName() + "]");
        }
    }
}

// En el main:
Thread t1 = new Thread(new Patrulla("Goblin A"));   // el Thread RECIBE el Runnable
Thread t2 = new Thread(new Patrulla("Goblin B"));
t1.start();
t2.start();
System.out.println("El main sigue de largo");
```

Las rondas de los dos goblins y el mensaje del main salen **mezclados, en un orden distinto en cada ejecución**.

**Forma 2: heredar de `Thread`**

```java
public class Patrulla extends Thread {
    @Override
    public void run() { ... }
}

new Patrulla().start();
```

**¿Por qué se prefiere `Runnable`?** Por lo de siempre:
- Java tiene **herencia simple**. Si heredás de `Thread`, gastaste tu única herencia. Con `Runnable`, tu clase puede heredar de otra cosa (`Monstruo`, por ejemplo).
- Separa **el trabajo** (el `Runnable`) del **mecanismo que lo ejecuta** (el `Thread`). Es **composición sobre herencia** otra vez: el `Thread` **tiene un** `Runnable`.

Como `Runnable` tiene un solo método, también se escribe como **clase anónima** (como en el apunte) o como **lambda**:

```java
Thread t = new Thread(new Runnable() {        // anonima (asi lo escribe el apunte)
    public void run() {
        System.out.println("trabajando");
    }
});

Thread t = new Thread(() -> System.out.println("trabajando"));   // lambda, lo mismo
```

### 💀 `start()` y no `run()`

```java
t.start();   // CREA un thread nuevo y ESE thread ejecuta run()
t.run();     // NO crea nada: ejecuta run() en el thread ACTUAL, como un metodo cualquiera
```

Si llamás a `run()` directamente, todo corre en el `main`, en orden, **sin concurrencia**. Es el error más típico. Y un mismo `Thread` **no se puede arrancar dos veces**: un segundo `start()` tira `IllegalThreadStateException`.

### Métodos útiles

| Método | Qué hace |
|---|---|
| `Thread.sleep(milisegundos)` | **El thread actual se duerme** ese tiempo. Es estático. Tira `InterruptedException` (chequeada). |
| `t.join()` | **El thread actual espera a que `t` termine.** También tira `InterruptedException`. |
| `t.interrupt()` | Le "avisa" a `t` que pare: si `t` estaba en `sleep`, `wait` o `join`, recibe una `InterruptedException`. |
| `t.isAlive()` | ¿Sigue corriendo? |
| `t.setName("...")` / `getName()` | El nombre del thread. |
| `Thread.currentThread()` | El thread que está ejecutando esta línea. |

```java
Thread t1 = new Thread(new Patrulla("Goblin A"));
t1.start();
try {
    t1.join();                 // el main se queda esperando a que t1 termine
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();   // buena practica: restaurar el aviso
}
System.out.println("La patrulla termino");   // seguro se imprime DESPUES
```

### Estados de un thread

```
 NEW ──start()──▶ RUNNABLE ◀──────────────┐
 (creado)         (listo o corriendo)     │
                     │                    │ se cumple la espera / lo notifican /
                     │ sleep, wait,       │ se libera el lock
                     │ join, lock ocupado │
                     ▼                    │
                  BLOCKED / WAITING ──────┘
                     │
                     ▼ termina run()
                 TERMINATED
```

---

## El ejemplo del apunte: main-thread contra current-thread

Sin threads extra, **el main-thread y el current-thread coinciden** siempre:

```java
public class PruebaSingle {
    int resultado = 0;

    public void calcular() {
        resultado = 3 + 6;
        System.out.println(Thread.currentThread().getName() + " Rdo: " + resultado);  // main Rdo: 9
        resultado = resultado * 2;
        System.out.println(Thread.currentThread().getName() + " Rdo: " + resultado);  // main Rdo: 18
    }
}
```

Si la multiplicación se hace en **otro thread**:

```java
public void calcular() {
    Thread t = new Thread(new Runnable() {
        public void run() {
            resultado = resultado * 2;
            System.out.println(Thread.currentThread().getName() + " Rdo: " + resultado);
        }
    });
    resultado = 3 + 6;
    System.out.println(Thread.currentThread().getName() + " Rdo: " + resultado);   // main Rdo: 9
    t.start();                                                                       // Thread-0 Rdo: 18
}
```

Ahora el current-thread **no siempre** es el main: dentro del `run()`, es `Thread-0`. Y fijate que **los dos threads tocan el mismo atributo `resultado`**: así se comunican los threads, **compartiendo recursos**.

---

## El problema: compartir recursos

Compartir variables y objetos es **la forma más eficiente** que tienen los threads de comunicarse. Pero trae **dos problemas**:
1. **Interferencia entre threads.**
2. **Errores de consistencia de memoria.**

La solución a los dos es la **sincronización**. Pero si se sincroniza mal, aparece un tercer problema: la **contención** (*contention*), cuando muchos threads quieren el mismo recurso a la vez y se frenan unos a otros.

### Problema 1: interferencia entre threads

```java
class Contador {
    private int c = 0;
    public void incrementar() { c++; }
    public void decrementar() { c--; }
    public int valor() { return c; }
}
```

Parece inofensivo, pero **`c++` no es una sola operación: son tres**:
1. Leer el valor de `c`.
2. Sumarle 1.
3. Guardar el resultado en `c`.

Si dos threads usan el mismo contador, los pasos se pueden **entremezclar**:

| Thread A (incrementar) | Thread B (decrementar) | c |
|---|---|---|
| lee c (0) | | 0 |
| | lee c (0) | 0 |
| calcula 0 + 1 = 1 | | 0 |
| | calcula 0 - 1 = -1 | 0 |
| guarda 1 | | **1** |
| | guarda -1 | **-1** |

Después de un `++` y un `--`, `c` debería valer 0... y vale -1. **El resultado de A se perdió: lo pisó B.** Otras veces puede dar 1, y otras puede salir bien. Esto se llama **condición de carrera** (*race condition*): el resultado depende de quién "llega primero". Y es **el peor tipo de bug**, porque **no se reproduce siempre**.

### Problema 2: inconsistencia de memoria

Aunque no haya entremezclado, **nada garantiza que un thread vea los cambios que hizo otro**. Si el thread A hace `c++` y el thread B hace `System.out.println(c)`, B puede ver el valor **viejo**: por optimizaciones, cada thread puede tener una "copia" del valor que todavía no se actualizó.

Para garantizarlo hace falta una relación **"ocurre-antes-de"** (*happens-before*): una garantía de que **lo que escribe una sentencia es visible para otra**. Esas relaciones se establecen con:
- **La sincronización** (lo que sigue).
- **`start()`**: el thread nuevo ve todo lo que pasó **antes** de que lo lanzaran.
- **`join()`**: cuando un thread termina y otro le hizo `join()`, el que esperaba ve todos los efectos del que terminó.

---

## La solución: sincronización

### Métodos sincronizados

```java
public class ContadorSincronizado {
    private int c = 0;

    public synchronized void incrementar() { c++; }
    public synchronized void decrementar() { c--; }
    public synchronized int valor() { return c; }
}
```

**`synchronized`** garantiza dos cosas:
1. **Las llamadas no se entremezclan.** Si un thread está ejecutando un método `synchronized` de **un objeto**, cualquier otro thread que quiera ejecutar un método `synchronized` **del mismo objeto** se queda **esperando** (suspendido) hasta que el primero termine. Se acabó la interferencia.
2. **Visibilidad**: al salir de un método sincronizado, se establece la relación "ocurre-antes-de". Los demás threads ven el valor actualizado. Se acabó la inconsistencia.

> **Sincronizar un constructor no tiene sentido** (y Java no lo permite): mientras se construye un objeto, solo el thread que lo está creando lo conoce. Si varios threads llaman al constructor, se crean varios objetos distintos, y eso no es un problema. Si lo que querés es **una sola instancia**, eso es un **Singleton seguro para threads** (apunte 05).

### Locks (cerrojos)

¿Cómo funciona `synchronized` por dentro? **Todo objeto en Java tiene un lock** (cerrojo) **intrínseco** asociado, también llamado **monitor**.

- Para entrar a código sincronizado sobre un objeto, el thread tiene que **obtener el lock** de ese objeto. Mientras lo tiene, **es el dueño**.
- Ciclo: **(1) obtener el lock, (2) acceder a los valores, (3) soltar el lock.**
- **Mientras un thread tiene el lock, ningún otro lo puede tomar**: se quedan esperando.
- En un **método `synchronized`**, el lock que se toma es el **del objeto** (`this`), y se suelta al salir del método, **incluso si se sale por una excepción**.
- En un **método `static synchronized`**, el lock es el del **objeto `Class`** de la clase (`Contador.class`), porque no hay instancia.

> **Pensalo como el baño de la taberna**: hay una sola llave. El que la tiene entra; los demás hacen fila. Al salir, deja la llave y entra el siguiente.

### Bloques sincronizados

En vez de sincronizar el método entero, podés sincronizar **solo un pedazo**, eligiendo **qué objeto da el lock**:

```java
public void agregarNombre(String nombre) {
    synchronized (this) {            // solo esto necesita exclusividad
        ultimoNombre = nombre;
        cantidadNombres++;
    }
    listaNombres.add(nombre);        // esto queda afuera del lock
}
```

**Ventajas:**
- **Performance**: el lock se tiene el menor tiempo posible.
- Evitás llamar a **métodos de otros objetos** mientras tenés el lock (eso puede traer problemas como el deadlock).

Y podés usar **locks distintos para cosas independientes**:

```java
public class Tesoreria {
    private long oro = 0;
    private long gemas = 0;
    private final Object lockOro = new Object();      // un objeto cualquiera, solo para usar su lock
    private final Object lockGemas = new Object();

    public void sumarOro() {
        synchronized (lockOro) { oro++; }
    }

    public void sumarGemas() {
        synchronized (lockGemas) { gemas++; }
    }
}
```

Si los métodos fueran `synchronized`, **sumar gemas esperaría a que termine de sumarse el oro**, aunque no tengan nada que ver. Con locks separados, se pueden hacer a la vez. **Cuidado**: hay que estar **muy seguro** de que los valores son realmente independientes.

### Sincronización reentrante

Un thread **no puede** tomar un lock que tiene **otro** thread, pero **sí puede volver a tomar uno que ya tiene**. Pasa cuando un método sincronizado llama a otro método sincronizado del mismo objeto. Si no fuera así, **un thread se bloquearía a sí mismo**.

### Operaciones atómicas y volatile

Una operación **atómica** sucede **completa o no sucede**: no hay estados intermedios que otro thread pueda ver. `c++` **no** es atómica (son 3 pasos).

- **Leer o escribir** un atributo es atómico, **salvo** que sea `long` o `double` (que ocupan 64 bits y se pueden escribir "en dos mitades").
- **Leer o escribir una variable `volatile`** es atómico **siempre**, incluso con `long` y `double`. Además, `volatile` establece "ocurre-antes-de": **todo thread ve el último valor escrito**.

Pero **`volatile` no hace atómico a `c++`**: leer es atómico y escribir es atómico, pero "leer, sumar y escribir" siguen siendo tres pasos. Para eso hace falta sincronizar. **`volatile` reduce las inconsistencias, pero no las elimina: hay que combinarlo con sincronización.** (Por eso el Singleton con double-checked locking usa `volatile` **y** `synchronized`.)

> Fuera del apunte, pero útil: `java.util.concurrent.atomic.AtomicInteger` tiene `incrementAndGet()`, que es un `++` atómico sin `synchronized`.

---

## Liveness: cuando la sincronización sale mal

**Liveness** mide **qué tan bien avanza** un programa concurrente. Tres problemas la afectan:

### Deadlock (bloqueo mutuo)

**Dos threads se esperan mutuamente, para siempre.** A tiene el lock 1 y espera el lock 2; B tiene el lock 2 y espera el lock 1. Ninguno suelta el suyo, así que el programa **se congela**.

```java
public class Persona {
    private String nombre;

    public synchronized void saludar(Persona otra) {     // toma el lock de THIS
        System.out.println(nombre + " saluda a " + otra.getNombre());
        otra.responder(this);                            // necesita el lock de OTRA
    }

    public synchronized void responder(Persona otra) {
        System.out.println(nombre + " le responde a " + otra.getNombre());
    }
}

// main
Persona pepe = new Persona("Pepe");
Persona gaston = new Persona("Gaston");
new Thread(() -> pepe.saludar(gaston)).start();    // toma el lock de pepe, quiere el de gaston
new Thread(() -> gaston.saludar(pepe)).start();    // toma el lock de gaston, quiere el de pepe
```

Es muy probable que se cuelgue: cada uno está adentro de **su** `saludar()` (con **su** lock) esperando entrar al `responder()` del otro, cuyo lock **nunca se libera**.

**Cómo evitarlo**: tomar los locks **siempre en el mismo orden**, no llamar a métodos de otros objetos mientras tenés un lock (otra ventaja de los bloques sincronizados chicos) y tener los locks el menor tiempo posible.

### Starvation (inanición)

Un thread **no consigue nunca el lock que necesita**, porque otro lo acapara mucho tiempo. Los demás quedan esperando y la aplicación **se "traba"**. Eventualmente sigue, pero la performance es pésima.

### Livelock

Los threads **no están bloqueados**: están activos, pero se pasan el tiempo **respondiéndose entre ellos** y no avanzan con su trabajo. Como dos personas en un pasillo que se corren para el mismo lado una y otra vez. (El apunte usa la imagen del piloto que no deja pasar al de atrás.)

---

## Comunicación entre threads: wait, notify y notifyAll

A veces un thread tiene que **esperar a que otro haga algo**. Por ejemplo: el herrero espera a que haya un pedido; el aventurero espera a que el arma esté lista.

### El bloque protegido

Un **bloque protegido** arranca preguntando por una **condición**, y solo sigue si es verdadera.

La forma ingenua es un **busy loop**:

```java
public void esperarArma() {
    while (!armaLista) { }          // NUNCA hagas esto: gira y gira gastando CPU
    System.out.println("¡Arma recibida!");
}
```

El thread **no hace nada útil** pero **consume CPU a lo loco** preguntando millones de veces.

### wait()

**`wait()`** (heredado de **`Object`**) **suspende el thread actual** hasta que **otro thread le avise** que puede seguir:

```java
public synchronized void esperarArma() {
    while (!armaLista) {             // un while, NO un if
        try {
            wait();                  // me duermo Y SUELTO EL LOCK
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
    }
    System.out.println("¡Arma recibida!");
}
```

### notifyAll() y notify()

Otro thread, cuando cambia la condición, **avisa**:

```java
public synchronized void entregarArma() {
    armaLista = true;
    notifyAll();                     // despierto a TODOS los que esperan en este objeto
}
```

- **`notifyAll()`**: despierta **a todos** los threads que estén en `wait()` sobre ese objeto.
- **`notify()`**: despierta **a uno solo, cualquiera**: no podés elegir cuál. Sirve cuando hay muchos threads haciendo lo mismo y no importa quién siga, sino que al menos uno lo haga.

### Las reglas (preguntas seguras de final)

1. **`wait()`, `notify()` y `notifyAll()` se llaman dentro de código `synchronized`** sobre el mismo objeto. Si no, tiran `IllegalMonitorStateException`. ¿Por qué? Porque `wait()` usa **el lock del objeto** para saber **sobre qué objeto esperar**.
2. **`wait()` SUELTA el lock** mientras espera, para que otro thread pueda entrar a cambiar la condición y llamar a `notify`. (`Thread.sleep()`, en cambio, **no suelta el lock**: duerme con la llave en el bolsillo.)
3. Al despertarse, el thread **vuelve a tomar el lock** antes de seguir.
4. **Siempre `wait()` dentro de un `while`, nunca de un `if`.** Un thread se puede despertar **por algo que no es la condición que esperaba** (otro `notifyAll`, una interrupción o un "despertar espurio"). El `while` **vuelve a preguntar** la condición antes de seguir. El `wait()` no elimina el bloque protegido: solo lo hace eficiente.

### Productor-consumidor

Es el ejemplo clásico de `wait` y `notify`: un thread **produce** cosas y otro las **consume**, con un lugar compartido en el medio.

```java
public class Yunque {                 // el lugar compartido: entra UN arma por vez
    private String arma;              // null = vacio

    public synchronized void dejar(String nueva) throws InterruptedException {
        while (arma != null) {        // si esta ocupado, el herrero espera
            wait();
        }
        arma = nueva;
        notifyAll();                  // aviso: hay un arma
    }

    public synchronized String retirar() throws InterruptedException {
        while (arma == null) {        // si esta vacio, el aventurero espera
            wait();
        }
        String retirada = arma;
        arma = null;
        notifyAll();                  // aviso: hay lugar
        return retirada;
    }
}
```

Un thread `Herrero` llama a `dejar(...)` en un ciclo y un thread `Aventurero` llama a `retirar()`. **Nunca se pisan, nunca se pierde un arma y nadie gasta CPU esperando.**

---

## Threads y Swing

Swing tiene **su propio thread**, el **Event Dispatch Thread (EDT)**: es el que dibuja la pantalla y ejecuta **todos los listeners** (`actionPerformed`, etc.).

- 💀 **Si hacés algo lento dentro de un `actionPerformed`** (una consulta pesada a la base, leer un archivo gigante, un `Thread.sleep`), **la ventana se congela**: el EDT está ocupado con tu código y no puede redibujar nada ni atender clics.
- Por eso, **las tareas largas se hacen en otro thread**. Pero ojo: **Swing no es thread-safe**. Los componentes **solo se deben tocar desde el EDT**. Desde otro thread, para actualizar la pantalla:
  ```java
  SwingUtilities.invokeLater(() -> etiqueta.setText("Listo"));   // "ejecutá esto en el EDT"
  ```
- Swing trae una clase para este patrón de "trabajo en segundo plano y después actualizar la pantalla": **`SwingWorker`**.
- Y por lo mismo, el `main` de una aplicación Swing "bien hecha" crea la ventana con `SwingUtilities.invokeLater(...)`.

Nada de esto está en el apunte de la materia, pero conecta los dos temas, y si en el TP algo tarda, lo vas a necesitar.

---

## Lo que te pueden preguntar en el final

- ¿Qué es un thread? ¿Qué es el main-thread y qué es el current-thread?
- ¿Cómo se crea un thread? ¿`Runnable` o heredar de `Thread`? ¿Por qué?
- ¿Qué diferencia hay entre `start()` y `run()`?
- ¿Cómo se comunican los threads? ¿Qué dos problemas trae compartir recursos?
- ¿Qué es la interferencia entre threads? ¿Por qué `c++` no es seguro?
- ¿Qué es la relación "ocurre-antes-de"?
- ¿Qué hace `synchronized`? ¿Qué es un lock? ¿De quién es el lock en un método de instancia y en uno estático?
- ¿Para qué sirve un bloque sincronizado? ¿Por qué usar dos objetos lock distintos?
- ¿Qué es la sincronización reentrante?
- ¿Qué es una operación atómica? ¿Qué hace `volatile`? ¿Alcanza con `volatile`?
- ¿Qué es la liveness? Explicá deadlock, starvation y livelock. Dá un ejemplo de deadlock.
- ¿Qué es un bloque protegido? ¿Por qué no un busy loop?
- ¿Qué hacen `wait()`, `notify()` y `notifyAll()`? ¿Por qué deben estar en código sincronizado? ¿Por qué el `wait()` va en un `while`?
- ¿Qué diferencia hay entre `wait()` y `sleep()` respecto del lock?
- ¿Por qué se congela una ventana Swing si hacés algo lento en un listener?

---

## ⚠️ Ojo con el apunte

1. **"Continencia de threads"**: el término es **contención** (*thread contention*), no "continencia".
2. **"Obtiene un lock sobre ese método del objeto"**: el lock es **del objeto** (de la instancia), **no del método**. Por eso, si un thread está en **cualquier** método `synchronized` de un objeto, los demás threads no pueden entrar a **ningún** método `synchronized` de **ese mismo objeto**.
3. En el ejemplo del deadlock, el texto que se imprime en `saludar()` dice "respondió" (es "saludó"), y el método se llama `reponder` (por "responder"). No cambia la lógica.
4. Al método `notifyProteccion()` del ejemplo le falta el tipo de retorno (`void`).
5. Cuando el apunte dice que al morir un thread "se causa un join() con el current-thread", quiere decir: **si otro thread hizo `join()`** sobre él, ese thread ve todos sus efectos. El `join()` no ocurre solo: alguien lo tiene que llamar.
