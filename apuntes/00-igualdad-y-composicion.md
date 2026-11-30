# Módulo 0: Igualdad e identidad · Composición sobre herencia

> **De dónde sale esto**
> - Curso objetos Java, M1/07: *Igualdad e identidad de objetos*
> - Curso objetos Java, M4/09: *Composición sobre herencia. Usos avanzados de las interfaces*
> - Materia 05: *Conceptos avanzados de herencia*, *Interfaces. Caso Zoo virtual*, *Uso avanzado de las interfaces*
>
> Va antes que colecciones porque **todas** las colecciones usan `equals()` y `hashCode()` por debajo. Y va antes que patrones porque "composición sobre herencia" es la puerta de entrada al patrón Strategy.
>
> Ejercicios: **Acto VIII** de la guía de D&D.

---

## Igualdad e identidad

Esto ya lo teníamos medio visto con las referencias, pero hay que separarlo bien porque es pregunta de final segura.

- **Iguales**: dos objetos que tienen los mismos valores en sus atributos.
- **Idénticos**: dos referencias que apuntan **al mismo objeto**, a la misma instancia.

Pensalo con la realidad: puedo tener dos Ford Focus rojos, iguales en todo. Pero no son el mismo auto, no pueden ocupar el mismo lugar físico. Si fueran idénticos, serían **uno solo**.

```java
Auto c = new Auto("Ford", "Focus", "Rojo");
Auto d = new Auto("Ford", "Focus", "Rojo");
Auto x = c;
```

- Hay **dos** instancias (hubo dos `new`).
- `c` y `d` son **iguales** (mismos valores), pero **no idénticos**.
- `c` y `x` son **idénticos**: `x` no es un auto nuevo, es otra flecha al mismo auto.

**Igual no implica idéntico. Idéntico sí implica igual** (un objeto siempre es igual a sí mismo).

### Comparar identidad: `==`

Con primitivos, `==` compara el valor:

```java
int x = 3;
int y = 3;
x == y; // true, compara los numeros
```

Con referencias, `==` **también compara el valor de la variable**... pero el valor de una variable de tipo objeto es una referencia (la dirección del objeto). O sea, compara **si apuntan al mismo lugar de memoria**.

```java
c == d; // false! son dos instancias distintas, aunque sean iguales
c == x; // true, apuntan al mismo objeto
```

`c == d` es preguntar: *"¿el objeto apuntado por c es el MISMO que el apuntado por d?"*

Es un error muy común comparar objetos con `==` esperando que compare los valores. **`==` entre objetos es identidad, nunca igualdad.**

### Comparar igualdad: `equals()`

Para preguntar si dos objetos son **iguales** usamos:

```java
public boolean equals(Object otro)
```

Este método se **hereda de `Object`**, la clase madre de todas las clases en Java. Por eso recibe un `Object` y no un `Auto`: `Object` no sabe que va a existir tu clase `Auto`.

**El detalle que hay que saber**: el `equals()` que viene de `Object`, por defecto, **compara identidad**. Hace exactamente lo mismo que `==`.

```java
// Lo que hace el equals de Object, mas o menos:
public boolean equals(Object otro) {
    return this == otro;
}
```

Entonces, si no lo sobreescribimos, `c.equals(d)` da `false` aunque sean dos Ford Focus rojos.

**¿Qué significa que dos autos sean iguales?** Depende del **negocio** (otra vez el contexto, como en el proceso de abstracción):
- Para una concesionaria, quizás dos autos son iguales si tienen la misma marca, modelo y color.
- Para el registro automotor, dos autos son iguales si tienen la misma patente, y no importa nada más.

El criterio lo decidimos nosotros, y lo plasmamos **sobreescribiendo `equals()`**.

```java
public class Caja {
    private int x;
    private int y;
    private int z;

    // constructor, getters...

    @Override
    public boolean equals(Object otro) {
        Caja otraCaja = (Caja) otro;
        return this.x == otraCaja.getX()   // x, y, z son primitivos: aca SI uso ==
            && this.y == otraCaja.getY()
            && this.z == otraCaja.getZ();
    }
}
```

```java
Caja b = new Caja(12, 30, 45);
Caja c = new Caja(12, 30, 45);

b == c;      // false, son dos instancias
b.equals(c); // true! miden lo mismo
```

Algunas clases de Java ya traen un `equals()` razonable. El caso más importante es **`String`**, que compara carácter a carácter. Por eso los textos **siempre** se comparan con `equals()`:

```java
String a = "Excalibur";
String b = new String("Excalibur");

a == b;      // false (son dos objetos distintos)
a.equals(b); // true  (mismo texto)
```

> **Trampa con Strings**: `"Excalibur" == "Excalibur"` puede dar `true`, porque Java reutiliza los textos literales iguales (los guarda en un "pool" y los dos literales terminan siendo el mismo objeto). Eso es un detalle interno de la JVM: **no te podés apoyar en eso**. Para textos, siempre `equals()`.

### La versión "bien hecha" de equals (la que genera el IDE)

La versión de arriba tiene un problema: si le pasás `null` o un objeto de otra clase, explota con `NullPointerException` o con `ClassCastException`. La receta completa, la que te genera IntelliJ o Eclipse, es:

```java
@Override
public boolean equals(Object o) {
    // 1. Si es identico, seguro es igual
    if (this == o) return true;

    // 2. Si es null o de otra clase, no son iguales (no comparo peras con manzanas)
    //    getClass() devuelve la clase real del objeto
    if (o == null || this.getClass() != o.getClass()) return false;

    // 3. Ahora SI puedo castear tranquilo
    Caja otraCaja = (Caja) o;

    // 4. Comparo los atributos que definen la igualdad para MI negocio
    if (x != otraCaja.x) return false;
    if (y != otraCaja.y) return false;
    return z == otraCaja.z;
}
```

Fijate que dentro de la misma clase puedo leer `otraCaja.x` aunque sea `private`: **`private` es privado a la clase, no al objeto**.

> Si un atributo es un **objeto** (por ejemplo un `String nombre`), adentro del equals lo comparo con `equals()`, no con `==`. Con los primitivos uso `==`.

### 💀 La trampa de la firma: `equals(Caja otra)`

Esto es muy tentador y está **mal**:

```java
public boolean equals(Caja otra) {   // recibe Caja, no Object
    return this.x == otra.x && ...;
}
```

Esto **no es sobreescritura, es sobrecarga**: cambiaste el tipo del parámetro, así que es otra firma. Ahora la clase tiene dos `equals`: el tuyo, `equals(Caja)`, y el heredado, `equals(Object)`, que sigue comparando identidad.

¿Y quién llama a cuál? Las colecciones de Java (`List`, `Set`, `Map`) llaman a `equals(Object)`, así que **nunca usan el tuyo**. Y como la sobrecarga se resuelve **en compilación** según el tipo declarado:

```java
Caja a = new Caja(1, 2, 3);
Caja b = new Caja(1, 2, 3);
Object o = b;

a.equals(b); // true  -> elige equals(Caja), el tipo declarado de b es Caja
a.equals(o); // false -> elige equals(Object), el tipo declarado de o es Object
```

¡Mismo objeto, distinto resultado! **Por eso se pone `@Override`**: si te equivocás la firma, el compilador te avisa que no estás sobreescribiendo nada.

### `hashCode()`: el compañero obligatorio

También heredado de `Object`:

```java
public int hashCode()
```

Devuelve un número que "resume" al objeto. La documentación de Java dice: **si sobreescribís `equals()`, tenés que sobreescribir `hashCode()`**, sobre todo si vas a usar el objeto en colecciones (y en el módulo que viene las vamos a usar todo el tiempo).

**¿Para qué sirve?** Imaginá un armario con 100 cajones. Para guardar algo, calculás su `hashCode` y eso te dice en qué cajón va. Para buscarlo después, no revisás los 100 cajones: calculás el hash, vas directo a ese cajón, y recién ahí usás `equals()` para encontrar el objeto exacto entre los pocos que haya. Así funcionan `HashSet` y `HashMap`.

Entonces, si dos objetos son iguales pero dan hash distinto, **caen en cajones distintos** y la colección nunca se entera de que son iguales.

### Las reglas (el "contrato" de equals y hashCode)

**`equals` tiene que ser:**
1. **Reflexivo**: `a.equals(a)` es `true`.
2. **Simétrico**: `a.equals(b)` da lo mismo que `b.equals(a)`.
3. **Transitivo**: si `a.equals(b)` y `b.equals(c)`, entonces `a.equals(c)`.
4. **Consistente**: si no cambian los atributos que usa, siempre da el mismo resultado.
5. (La documentación de Java agrega una más, que la receta del IDE ya cubre: `a.equals(null)` es siempre `false`.)

**`hashCode` tiene que ser:**
1. **Consistente consigo mismo**: el mismo objeto, sin cambios, siempre da el mismo número.
2. **Consistente con equals**: **si `a.equals(b)`, entonces `a.hashCode() == b.hashCode()`**. Esta es la regla importante.
3. **Al revés no hace falta**: dos objetos distintos *pueden* dar el mismo hash (caen en el mismo cajón, no pasa nada grave). Pero si pasa mucho, las colecciones se vuelven lentas.

El `hashCode` típico se arma con un número primo (31), usando **los mismos atributos que usa el equals**:

```java
@Override
public int hashCode() {
    int resultado = x;
    resultado = 31 * resultado + y;
    resultado = 31 * resultado + z;
    return resultado;
}
```

Para atributos objeto, se usa el `hashCode()` de ellos, cuidando el `null`:

```java
@Override
public int hashCode() {
    int resultado = ciudad != null ? ciudad.hashCode() : 0;
    resultado = 31 * resultado + (deporte != null ? deporte.hashCode() : 0);
    return resultado;
}
```

> Hoy los IDEs suelen generar una versión corta usando la clase `java.util.Objects`: `return Objects.hash(ciudad, deporte);` y, en el equals, `Objects.equals(ciudad, otro.ciudad)`. Hacen lo mismo que lo de arriba, incluido el cuidado con `null`.

### ¿Qué pasa si hago equals y me olvido del hashCode?

```java
public class Equipo {
    private String ciudad;
    private String deporte;

    @Override
    public boolean equals(Object o) { /* compara ciudad y deporte */ }
    // SIN hashCode!
}
```

```java
Equipo t1 = new Equipo("Paris", "Futbol");
Equipo t2 = new Equipo("Paris", "Futbol");

t1.equals(t2); // true

Set<Equipo> equipos = new HashSet<>();  // un Set NO admite repetidos
equipos.add(t1);
equipos.add(t2);

System.out.println(equipos.size()); // 2 !!! deberia ser 1
```

El `hashCode` que viene de `Object` depende de la instancia, así que `t1` y `t2` caen en cajones distintos y el Set nunca llega a llamar al `equals`. **Se rompió la regla 2 del hashCode.** Le agregás el `hashCode` y el `size()` da 1.

### Dónde aparece equals sin que lo llames

Esto es lo que hace que el tema importe tanto:
- `lista.contains(x)`, `lista.indexOf(x)` y `lista.remove(x)` usan `equals()`.
- `HashSet` y `HashMap` usan `hashCode()` y después `equals()`.
- `"texto".equals(otroTexto)`, todo el tiempo.

Si tu clase no tiene `equals`, una lista solo va a encontrar **ese mismo objeto exacto**, nunca uno igual.

---

## Repaso de herencia (lo nuevo del apunte de la materia)

El apunte *Conceptos avanzados de herencia* de la materia es casi un repaso de lo que ya tenés en tus notas (ES-UN, dynamic binding, polimorfismo, contratos, abstractas, interfaces). Dos cosas para rescatar:

1. **Las 3 partes de `Perro p = new Perro();`**: (1) se declara la referencia `Perro p`, (2) se crea el objeto con `new Perro()` y (3) se "ata" la referencia al objeto con el `=`. Lo que va en (2) puede ser cualquier cosa que **ES UN** lo que está en (1).
2. **En la materia, las interfaces no tienen código.** Todos sus métodos son abstractos. (Java moderno permite métodos `default` con cuerpo dentro de una interfaz, pero el apunte aclara que **eso queda fuera del alcance de la materia**. En el final, las interfaces son contratos puros.)

---

## Caso Zoo virtual: cuando la jerarquía no alcanza

**El problema**: un zoológico virtual con una jerarquía `Animal → Mamifero / Oviparo / ...`. Los mamíferos paren y amamantan. Los ovíparos ponen huevos y rompen el cascarón. Hasta acá, todo bien.

Y entonces llega... **el ornitorrinco**. Es mamífero, pero la hembra **pone huevos**, y después **amamanta** a las crías. ¿Dónde lo ponemos?

### Intento 1: subir el método en la jerarquía

"Pongamos `amamantar()` en `Oviparo`, total son poquitos los ovíparos que amamantan."

- Ahora **todas las aves** tienen `amamantar()`. ¿Qué hace un loro cuando amamanta? Nada (implementación vacía) o tira una excepción.
- Estamos **contaminando** a todos los ovíparos con un comportamiento que no tienen, para resolver el caso de 5 especies en el mundo.

> **Si una clase tiene una operación que no hace nada, no debería tenerla.** Esta frase se repite en todos los apuntes de este módulo.

### Intento 2: instanceof por especie

```java
Oviparo o = new Ornitorrinco();
if (o instanceof Ornitorrinco) {
    ((Ornitorrinco) o).amamantar();
}
```

Funciona, pero cada especie rara nueva (las equidnas también son así) implica **otro `if`**. Agregar o quitar especies obliga a tocar lógica. Esto va en contra del polimorfismo.

### Intento 3: interfaces

Hacemos `Mamifero` y `Oviparo` **interfaces**, y cada clase implementa las que le correspondan:

```java
public interface Mamifero {
    void amamantar();
    void parir();
}

public interface Oviparo {
    void ponerHuevos();
    void romperCascaron();
}

public class Ornitorrinco extends Animal implements Mamifero, Oviparo { ... }
public class Loro extends Animal implements Oviparo { ... }  // el loro NO tiene amamantar()
```

Ahora el `instanceof` es contra el **tipo de comportamiento**, no contra la especie:

```java
if (o instanceof Mamifero) {
    ((Mamifero) o).amamantar();
}
```

Si mañana entra una equidna, implementa `Mamifero, Oviparo` y **este código no se toca**.

**La cátedra misma dice que no es la solución ideal** (todavía hay casteo e `instanceof`), pero es mucho mejor que las anteriores. La solución "ideal" viene en la sección que sigue.

---

## Caso "Batalla del futuro": composición sobre herencia

**El problema**: un juego de estrategia con `SistemaDeArmas` (padre) y `Robot`, `Bombardero`, `Tanque`... (hijas). Todos tienen `atacar()`, `defender()` y `mostrarse()`.

Una actualización agrega cosas que vuelan. Además el juego tiene **micropagos**: si el usuario paga, sus aviones vuelan más rápido, o en Navidad los bombarderos tiran gorros de Papá Noel. Y todo esto tiene que cambiar **sin parar el sistema ni sacar una versión nueva**.

### Lo que no funciona

- **Poner `volar()` en `SistemaDeArmas`** → tanques voladores. Un cambio local tuvo un efecto colateral en toda la jerarquía.
- **Sobreescribir `volar()` vacío en lo que no vuela** (tanque, submarino, portaaviones, señuelo...) → código repetido por todos lados, y nada impide que alguien le ponga código al `volar()` de un submarino.
- **Clases abstractas intermedias con implementaciones vacías por defecto** → sigue habiendo objetos con operaciones que no deberían ni poder intentar.
- **Interfaces `Volador`, `Combatiente`** → resuelven la mitad: ya no hay tanques voladores. Pero las interfaces **no tienen código**, así que si 20 armas vuelan igual, escribo 20 veces el mismo `volar()`. Y **sigo sin poder cambiar cómo vuela algo mientras el juego corre**.

Desventajas de la herencia, según el apunte:
- Se duplica código en las hijas.
- Un cambio sencillo puede afectar a todo el modelo.
- **Cambiar el comportamiento en runtime es casi imposible**: lo que hereda una clase queda fijo al compilar.

### Principio de diseño 1: encapsular lo que varía

> Identificar lo que **cambia** en el sistema y separarlo de lo que queda **fijo**.

En el juego, `mostrarse()` y `defender()` son siempre iguales. Lo que **varía** de un arma a otra (y con los micropagos) es **cómo ataca** y **cómo vuela**. Esas dos cosas las sacamos de la jerarquía y las agrupamos en **familias de comportamientos**: todas las formas de atacar por un lado y todas las formas de volar por otro.

La cátedra dice que este principio es la base de casi todos los patrones de diseño.

### Principio de diseño 2: programar contra una interfaz, no contra una implementación

> A la izquierda del `=`, el tipo de la **interfaz**. A la derecha, la implementación que quieras.

Cada familia de comportamientos es una **interfaz**, y cada forma concreta es una **clase** que la implementa:

```java
public interface FormaDeAtacar {
    void atacar();
}

public class AtacarConRayos implements FormaDeAtacar {
    public void atacar() {
        System.out.println("Lanzo rayos");
    }
}

public class AtacarConMisiles implements FormaDeAtacar {
    public void atacar() {
        System.out.println("Lanzo misiles");
    }
}
```

### Principio de diseño 3: favorecer la composición por sobre la herencia

El sistema de armas ya no **ES** algo que ataca de cierta forma: **TIENE UNA** forma de atacar. Y le **delega** el trabajo:

```java
public abstract class SistemaDeArmas {
    private int energia;
    private FormaDeAtacar formaDeAtacar;   // TIENE UNA forma de atacar (composicion)
    private FormaDeVolar formaDeVolar;

    public void ejecutarAtaque() {
        formaDeAtacar.atacar();   // delega: no sabe ni le importa COMO se ataca
    }

    public void ejecutarVuelo() {
        formaDeVolar.volar();
    }

    // El setter es la clave: permite cambiar el comportamiento EN RUNTIME
    public void setFormaDeAtacar(FormaDeAtacar formaDeAtacar) {
        this.formaDeAtacar = formaDeAtacar;
    }

    public void mostrarse() { ... }   // esto no varia, se queda aca
    public void defender() { ... }
}

public class RobotLiviano extends SistemaDeArmas {
    public RobotLiviano() {
        setFormaDeAtacar(new AtacarConRayos());  // su forma por defecto
        setFormaDeVolar(new VueloConPropulsores());
    }
}
```

```java
public class Guerra {
    public static void main(String[] args) {
        SistemaDeArmas miRobot = new RobotLiviano();
        miRobot.ejecutarAtaque();                       // "Lanzo rayos"

        miRobot.setFormaDeAtacar(new AtacarConMisiles()); // el usuario pago!
        miRobot.ejecutarAtaque();                       // "Lanzo misiles"
    }
}
```

Mismo objeto, mismo programa corriendo, **otro comportamiento**. Sin tocar código, sin subclases nuevas.

¿Qué ganamos?
- **Cambio de comportamiento en runtime**, con un simple setter.
- **Reutilización**: `AtacarConMisiles` sirve para el bombardero, para el tanque y para un futuro "nivel espacial". Con herencia, ese código quedaba atrapado en una rama.
- **Agregar formas nuevas no toca nada existente**: `TirarGorrosDePapaNoel` es una clase nueva y listo.

> **Heredar te encierra en comportamientos fijos. Componer te deja intercambiarlos.**

(Spoiler: esto que acabamos de hacer tiene nombre, es el **patrón Strategy**, y es lo primero del módulo que viene.)

### ¿Entonces la herencia es mala?

No. Siguen siendo herramientas distintas para cosas distintas:

| | Herencia | Composición |
|---|---|---|
| Relación | **ES UN** | **TIENE UN** |
| Se decide | Al compilar, queda fija | Al ejecutar, se puede cambiar |
| Reutiliza código | Hacia abajo en **una** jerarquía | Entre clases de **cualquier** jerarquía |
| Riesgo | Cambios en el padre afectan a todos los hijos | Más clases chiquitas para coordinar |
| Usala cuando | La relación ES-UN es real y estable (un `Mago` **es** un `Personaje`) | Un comportamiento **varía**, se **comparte entre jerarquías** o tiene que **cambiar en runtime** |

En el ejemplo, `RobotLiviano extends SistemaDeArmas` sigue siendo herencia, y está bien. Lo que se sacó de la jerarquía es **solo lo que varía**.

---

## Lo que te pueden preguntar en el final

- ¿Cuál es la diferencia entre igualdad e identidad? ¿Con qué se compara cada una?
- ¿Qué hace el `equals()` heredado de `Object`?
- ¿Por qué si sobreescribís `equals()` tenés que sobreescribir `hashCode()`? Dá un ejemplo de qué se rompe.
- ¿Por qué `equals(MiClase otro)` es un error? (sobrecarga vs sobreescritura)
- ¿Qué problema tenía el ornitorrinco y cómo lo resuelven las interfaces? ¿Por qué no es la solución ideal?
- ¿Qué desventajas tiene la herencia para modelar comportamiento que varía?
- Enunciá los tres principios de diseño de la Batalla del futuro.
- ¿Qué significa "favorecer la composición por sobre la herencia"? ¿Qué se gana?
- (Del parcial 2023) ¿En qué consiste el encapsulamiento? La respuesta que toma la cátedra es **"poner los datos y operaciones relacionadas en una misma entidad de software"**. Es la definición de Wirfs-Brock que ya tenés en tus notas. No la confundas con el ocultamiento de información.

---

## ⚠️ Ojo con el apunte de igualdad (tiene errores de código)

Si lo leés en el PDF, el código del apunte *Igualdad e identidad* tiene errores. No te confundas:
- Declara `public boolean hashCode()`. Es **`int`**, no `boolean`.
- En un equals escribe `this.z == x.getZ()`. Tendría que ser `otraCaja.getZ()`.
- Castea a `(Caja)` en una clase que se llama `Box` (mezcla español e inglés).
- En la clase `Team`, a `this.city.equals(t.getCity() && ...` le falta cerrar un paréntesis.
- En el zoo (materia 05), el último ejemplo castea a `(Ornitorrinco)` después de preguntar `instanceof Mamifero`. Lo correcto es castear a `(Mamifero)`, que es justamente la gracia de la solución.
