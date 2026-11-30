# `instanceof`: por especie vs. por interfaz

> **De dónde sale esto**
> - Apunte [Caso Zoo virtual](00-igualdad-y-composicion.md#caso-zoo-virtual-cuando-la-jerarquía-no-alcanza) (Intentos 2 y 3)
> - Ejercicio 29 de la guía de D&D: *El Dracolich*
>
> Ejemplo completo para ver plasmado por qué un `instanceof` por cada especie está mal y por qué preguntar por una interfaz es mejor (aunque todavía no es lo ideal).

---

## Qué es `instanceof`

Es una pregunta que se hace **mientras el programa corre**: "¿el objeto real que está detrás de esta referencia es un X?"

```java
Monstruo m = new Dracolich();
m instanceof Dragon     // true
m instanceof NoMuerto   // true
m instanceof Grifo      // false
```

Mira el **objeto**, no el tipo de la variable. `m` está declarada como `Monstruo`, pero el objeto es un `Dracolich`.

### Para qué se usa

```java
static int amanecer(Monstruo[] horda) {
    for (Monstruo m : horda) {
        m.quemarseAlSol();   // ❌ no compila
    }
}
```

El compilador solo ve `Monstruo`, y `Monstruo` no tiene `quemarseAlSol()` (y está bien que no lo tenga: *si una clase tiene una operación que no hace nada, no debería tenerla*). Para llamarlo, primero se pregunta y después se castea:

```java
if (m instanceof NoMuerto) {
    ((NoMuerto) m).quemarseAlSol();
}
```

---

## ❌ Mal hecho: un `instanceof` por especie

### Las clases (sin interfaz `NoMuerto`)

```java
public class Esqueleto extends Monstruo {
    public void resucitar()     { System.out.println("Los huesos se rearman"); }
    public int  quemarseAlSol() { return 5; }   // daño que recibe
}

public class Zombi extends Monstruo {
    public void resucitar()     { System.out.println("El zombi se levanta"); }
    public int  quemarseAlSol() { return 8; }
}

public class Dracolich extends Dragon {
    public void resucitar()     { System.out.println("El dracolich renace"); }
    public int  quemarseAlSol() { return 15; }
}
```

Las tres tienen los mismos métodos, pero **Java no sabe que están relacionadas**: no hay ningún tipo en común que diga "estos tienen `quemarseAlSol()`".

### El método con varios `instanceof` 💀

```java
public static int amanecer(Monstruo[] horda) {
    int danioTotal = 0;
    for (Monstruo m : horda) {
        if (m instanceof Esqueleto) {
            danioTotal += ((Esqueleto) m).quemarseAlSol();
        } else if (m instanceof Zombi) {
            danioTotal += ((Zombi) m).quemarseAlSol();
        } else if (m instanceof Dracolich) {
            danioTotal += ((Dracolich) m).quemarseAlSol();
        }
        // Lobo, Grifo, Dragon: no entran en ningún if
    }
    return danioTotal;
}
```

Los tres `if` hacen **exactamente lo mismo**; lo único que cambia es el nombre de la clase. Esa repetición ya es una mala señal.

### El dolor: el DM agrega un `Vampiro`

```java
public class Vampiro extends Monstruo {
    public void resucitar()     { System.out.println("El vampiro sale del ataúd"); }
    public int  quemarseAlSol() { return 20; }
}
```

Se agrega a la horda, se corre el programa y **el vampiro no se quema**. No hay error ni excepción: el método lo saltea en silencio porque no hay ningún `if` para él. Para arreglarlo, hay que acordarse de ir a `amanecer()` y agregar:

```java
        } else if (m instanceof Vampiro) {
            danioTotal += ((Vampiro) m).quemarseAlSol();
        }
```

Y si además existen `anochecer()`, `exorcizar()` y `contarNoMuertos()`, también tienen sus cadenas de `if`. **Un monstruo nuevo obliga a tocar 4 métodos**, y si te olvidás de uno, el bug es silencioso.

> Esto va en contra del polimorfismo: agregar o quitar especies obliga a tocar lógica que ya funcionaba.

---

## ✅ Mejor: un `instanceof` contra la interfaz

```java
public interface NoMuerto {
    void resucitar();
    int  quemarseAlSol();
}

public class Esqueleto extends Monstruo implements NoMuerto { ... }
public class Zombi     extends Monstruo implements NoMuerto { ... }
public class Dracolich extends Dragon   implements NoMuerto { ... }
public class Vampiro   extends Monstruo implements NoMuerto { ... }

public static int amanecer(Monstruo[] horda) {
    int danioTotal = 0;
    for (Monstruo m : horda) {
        if (m instanceof NoMuerto) {
            danioTotal += ((NoMuerto) m).quemarseAlSol();
        }
    }
    return danioTotal;
}
```

Ahora agregar el `Vampiro` es escribir `implements NoMuerto` y listo: `amanecer()` **no se toca**. Y si al `Vampiro` le falta algún método, **el compilador avisa**, porque la interfaz obliga a implementarlos.

La clave es **a quién le preguntás**:
- **Por especie** (`instanceof Zombi`): preguntás *qué es* el objeto → un `if` por cada clase concreta.
- **Por comportamiento** (`instanceof NoMuerto`): preguntás *qué sabe hacer* → un solo `if`, que sirve para cualquier clase presente o futura que firme el contrato.

---

## Comparación

| | Por especie | Por interfaz |
|---|---|---|
| `if` en `amanecer()` | uno por especie | uno solo |
| Agregar `Vampiro` | tocar cada método con `instanceof` | solo `implements NoMuerto` |
| Si te olvidás de algo | bug silencioso | no compila |
| Código repetido | sí, el mismo cuerpo en cada `if` | no |

**Regla práctica**: `instanceof` contra una **clase concreta** es mala señal; contra una **interfaz** es tolerable.

---

## ⚠️ Todavía no es lo ideal

La cátedra lo aclara: la versión con interfaz sigue teniendo un `instanceof` y un casteo. Es mucho mejor que la versión por especie, pero no es la solución ideal.

📜 Pregunta abierta (Ejercicio 29, extras): **¿cómo se resolvería `amanecer()` sin ningún `instanceof`?** Pista: pensá en cómo se resuelve siempre en POO el "cada uno hace lo suyo".

---

## Vocabulario para el final

La interfaz no "convierte" a nada en no-muerto. **Declara** que la clase *es un* `NoMuerto` y la **obliga** a implementar ese contrato:

> "`Dracolich` ES UN `Dragon` y además ES UN `NoMuerto`."
