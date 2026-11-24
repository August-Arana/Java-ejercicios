# Apunte: Ejercicio 20 – Excepciones, causas y códigos

Mini apunte armado a partir de los errores que fui cometiendo en `Grimorio.java`, `BibliotecaArcana.java` y las excepciones del ejercicio 20.

---

## 1. `throw` vs `throws`

| | `throws` (con **s**) | `throw` (sin s) |
|---|---|---|
| **Dónde va** | En la **firma** del método | **Adentro** del cuerpo |
| **Qué hace** | *Avisa*: "este método **puede** lanzar esto" | *Lanza* la excepción **ahora** |
| **Qué le sigue** | Un **tipo** (nombre de clase) | Un **objeto** (`new ...`) |

🎲 **Analogía:** `throws` es el cartel en la puerta que dice "⚠️ acá puede haber trampas". `throw` es la trampa disparándose.

**Orden de una firma:** `[visibilidad] [tipo de retorno] [nombre]([parámetros]) throws [Excepcion]`

### ❌ Mi error
```java
public String buscarEnBiblioteca throw BibliotecaNoDisponibleException(String nombre) {
    ...
    throw BibliotecaNoDisponibleException();
}
```
- Usé `throw` en la firma (va `throws`) y lo puse **antes** de los parámetros (va **después**).
- Para lanzar faltaba `new`: una excepción es un **objeto**, como un `Mago`. Sin `new`, Java cree que estoy llamando a un **método**.

---

## 2. Jerarquía: checked vs unchecked

```
Throwable
├── Error                    ← problemas de la JVM, no se atrapan
└── Exception                ← CHECKED: el compilador obliga a manejarla o declararla
    └── RuntimeException     ← UNCHECKED: el compilador no obliga a nada
```

- Si mi excepción hereda de `Exception`, el `throws` en la firma es **obligatorio**.
- Si hereda de `RuntimeException`, es **opcional**.
- **Nunca** se instancia `Throwable` a mano: es la raíz de todo y es demasiado genérica.

---

## 3. `catch (Exception e)` es un colador con agujero gigante

Atrapar `Exception` agarra **todo**, incluidos **mis propios bugs**.

### ❌ Mi error
`biblioteca` nunca se inicializaba (no había constructor), entonces `this.biblioteca.buscarHechizo(...)` lanzaba `NullPointerException`. Como yo atrapaba `Exception`, ese bug se disfrazaba de "la biblioteca no está disponible". **El catch escondía el bug.**

✅ Atrapar el tipo **más específico** posible: el que realmente puede lanzar ese código.

### Orden de los `catch`: de lo específico a lo general
Java prueba los `catch` **de arriba hacia abajo** y entra en el **primero que encaja** (`instanceof`).

🎲 **Analogía:** un colador que va de agujero chico a agujero grande. **Los hijos van arriba y los padres abajo.** Si pongo al padre primero, el hijo nunca llega, y el compilador se queja (es el 💀 del ejercicio 19).

---

## 4. La causa: lo que atrapé, no la causa de lo que atrapé

🎲 **Analogía de la trampa:**
1. 🪨 Una **piedra suelta** activa una trampa.
2. 🪤 La **trampa** hace que el aventurero caiga.
3. 🕳️ El aventurero **cae al pozo**.

¿Por qué cayó al pozo? **Por la trampa**, no por la piedra.

| Analogía | Código |
|---|---|
| 🕳️ Cayó al pozo | El `GrimorioException` que estoy creando |
| 🪤 La trampa | `e2`, **lo que atrapé** |
| 🪨 La piedra | `e2.getCause()`, lo que causó a `e2` |

```
GrimorioException  ──causa──►  e2  ──causa──►  e2.getCause()
```

> **La causa es lo que atrapé (`e2`), no la causa de lo que atrapé (`e2.getCause()`).**

### ❌ Mis errores (en orden)
1. `new GrimorioException(e2.getMessage())`: pasé **solo el texto**, y el objeto `e2` se perdió. No hay "Caused by:".
2. `new GrimorioException(e2.getMessage(), e2.getCause())`: me salteé un eslabón. Como `e2` se había creado con el constructor vacío, `getCause()` era `null`... y `getMessage()` también.
3. ✅ `new GrimorioException(e2.getMessage(), e2)`: así sí aparece el "Caused by:".

### ❌ Inventar una causa falsa
```java
Throwable razon = new Throwable("El hechizo no esta en la biblioteca arcana");
throw new BibliotecaNoDisponibleException(mensaje, razon);
```
Si la biblioteca **descubre** que el hechizo no está, **ella es el origen**: es la trampa que se activó sola, sin piedra. **Una causa vacía no es un error: es lo normal cuando sos el origen.** El texto explicativo va en el **mensaje**.

✅ En el origen: `throw new BibliotecaNoDisponibleException("mensaje claro");`

### ❌ Envolver en el mismo tipo
`buscarEnBiblioteca` atrapaba una `BibliotecaNoDisponibleException` y lanzaba **otra igual**. En el stack trace aparecen dos eslabones idénticos, y el segundo no aporta nada.

Las **3 opciones** de manejo: **relanzar otra** (que aporte información), **manejar**, o **declarar** (`throws`). Si no agrego información, lo más simple es declarar.

---

## 5. Códigos de error: el código lo decide quien lanza

### ❌ Mi error
```java
public GrimorioException(int codigo, String message, Throwable cause) {
    super(message, cause);
    this.codigo = 1001;   // ignora el parámetro
}
```
🎲 **Analogía:** es como escribir `this.nombre = "Raistlin";` en el constructor de `Mago`. Si después hago `new Mago("Gandalf")`, ¿cómo se llama el mago?

- La **clase** de la excepción es un molde: puede guardar **cualquier** código. Guarda el que le pasan (`this.codigo = codigo`).
- **Quien hace el `throw`** sabe qué pasó, porque está parado en el lugar del problema:
  - en el catch del **archivo** → 1001
  - en el catch de la **biblioteca** → 1002
- Los **dos** códigos son de `GrimorioException`. El 1002 significa "el Grimorio falló, y fue por la biblioteca". `BibliotecaNoDisponibleException` no necesita código.
- Para que el `main` lo lea: **getter** `getCode()`. **Sin setter**: un error que ya pasó no cambia (y con `final` ni siquiera compila un setter).
- `super(...)` guarda lo que `Exception` ya sabe guardar (mensaje y causa). El código lo guarda **mi** clase.

---

## 6. "No existe" ≠ "falló": el salvavidas

### ❌ Mi error
Con `catch (Exception e)`, **cualquier** problema del archivo iba a la biblioteca, así que el **1001 no se podía lanzar nunca**. El grimorio siempre "fallaba por la biblioteca".

La consigna dice: *"**si el archivo no existe**, en una biblioteca arcana"*.

| Situación | ¿Es un error? | Qué hacer |
|---|---|---|
| 📭 El archivo **no existe** | No es un error, es normal | Ir a la biblioteca (salvavidas) |
| 💥 El archivo **existe** pero no se puede leer | **Sí** | **1001**, sin ir a la biblioteca |

🎲 **Analogía:** busco un pergamino en la mochila.
- **No está:** voy a la biblioteca del pueblo. Normal.
- **Está mojado e ilegible:** es un problema de **mi** mochila. Ir a la biblioteca esconde el problema.

Java distingue las dos situaciones por el **tipo** de excepción: una es hija de la otra, así que van **dos `catch`**, con el hijo arriba.

---

## 7. Errores chicos que también aparecieron

- **Valor devuelto descartado:** `buscarEnBiblioteca(nombre);` sin guardar el resultado. El hechizo se encontraba y se perdía, y `cargarHechizo` devolvía `""`.
- **`finally` + chequeo de `null`:** si `new FileReader` falla, `lector` sigue siendo `null`. Por eso se pregunta antes de llamar a `close()`. Y `close()` también lanza `IOException`, así que necesita su propio try/catch. Esa parte engorrosa es lo que resuelve **try-with-resources**.
- **Compila ≠ funciona:** el código compilaba y aun así tenía bugs de lógica. Hay que probar los caminos a mano.
- `Boolean` (clase envoltorio, puede ser `null`) vs `boolean` (primitivo). Para un `contains(...)` alcanza con `boolean`.

---

## 📋 Tarea pendiente del Ejercicio 20

### `GrimorioException`
- [ ] Constructor `(int codigo, String message, Throwable cause)`: guardar el **parámetro**, no `1001` fijo.
- [ ] Agregar `getCode()` (sin setter).
- [ ] Decidir qué código usan los otros 4 constructores (hoy ponen `0`).

### `BibliotecaNoDisponibleException`
- [ ] Sacar el atributo `codigo` y el constructor con `int`: los códigos son del Grimorio.

### `BibliotecaArcana`
- [ ] Mejorar el mensaje de `buscarHechizo` (por ejemplo, "El hechizo X no está en la biblioteca arcana").
- [ ] (Opcional) `Boolean` → `boolean`.

### `Grimorio.cargarHechizo`
- [ ] Averiguar qué excepción exacta lanza `new FileReader` cuando el archivo **no existe**, y cuál es su padre.
- [ ] Reemplazar `catch (Exception e)` por **dos** `catch` (hijo arriba, padre abajo):
  - [ ] "no existe" → ir a la biblioteca; si falla, `GrimorioException` con **1002** y causa `e2`.
  - [ ] cualquier otro error de lectura → `GrimorioException` con **1001** y causa `e`.
- [ ] En el catch de la biblioteca, atrapar el tipo específico en lugar de `Exception`.

### `Grimorio.buscarEnBiblioteca`
- [ ] Dejar de envolver `BibliotecaNoDisponibleException` en otra igual: declararla con `throws` y listo.

### Probar en el `main`
- [ ] Imprimir `e.getCode()`, `e.getMessage()` y `e.getCause()`, y llamar a `e.printStackTrace()`. Buscar el **"Caused by:"**.
- [ ] Caso 1: `cargarHechizo("bola_de_fuego")`, que tiene archivo.
- [ ] Caso 2: un nombre sin archivo, pero cargado en la biblioteca.
- [ ] Caso 3: un nombre que no está en ningún lado → **1002**.
- [ ] Caso 4: provocar el **1001**, con un archivo sin permisos (`chmod 000 hechizos/prohibido.txt`) o una **carpeta** llamada `hechizos/raro.txt`. 🔍 Ver qué excepción lanza `FileReader` en esos casos: hay una sorpresa.
- [ ] Antes de correr cada caso, **escribir qué espero ver**.

### Resto de la consigna
- [ ] Rehacer la lectura con **try-with-resources** y comparar con la versión `finally`.
- [ ] 📜 Responder: ¿por qué el `main` no debería saber si el hechizo vino de un archivo o de la nube?
- [ ] Limpiar los comentarios largos dentro de `Grimorio.java` (ya están en este apunte).
