# Entrada/salida: flujos, archivos, consola, buffers y serialización

> **De dónde sale esto**
> - Materia 08: *Flujo de datos. Jerarquía de clases de flujos*, *Casos avanzados de entrada/salida*, *Actividad: librería de utilidades de entrada/salida*
> - Curso Java Parte 2, M4: *Flujo de datos*, *Flujo de textos y binarios*, *Entrada y salida por consola*, *Buffers*
> - La serialización está en los videotutoriales de la carpeta 08. Acá va lo esencial para que no tengas que verlos.
>
> **Antes leé**: tus notas de excepciones y `Apunte Ej20 - Excepciones y causas.md`. En este tema **todo** tira excepciones chequeadas.
> Ejercicios: **Acto XI** de la guía de D&D.

---

## Flujos (streams)

Java trata toda entrada y salida de datos como un **flujo**, o *stream*: una "cañería" por la que pasan datos, de a uno, en orden.

La **dirección** se mira **desde tu programa**:
- **Flujo de entrada** (input): los datos **entran** a tu programa. Leer un archivo, leer lo que se tipea en la consola, recibir algo por la red.
- **Flujo de salida** (output): los datos **salen** de tu programa. Escribir un archivo, imprimir en consola, enviar por la red.

Y hay **dos familias**, según **qué** viaja por el flujo:

| | Binario (bytes) | Texto (caracteres) |
|---|---|---|
| Entrada | `InputStream` | `Reader` |
| Salida | `OutputStream` | `Writer` |
| Para | Imágenes, PDFs, sonido, cualquier archivo | Texto: `.txt`, `.csv`, logs |

> **Regla práctica**: si sabés que es texto, usá `Reader`/`Writer`. Están pensados para manejar la **codificación** (UTF-8, etc.). Los binarios sirven para **cualquier** archivo, incluido el texto (en el fondo todo son bytes), pero ahí la codificación queda por tu cuenta.

Todo esto está en el paquete **`java.io`**.

---

## Los flujos binarios

### InputStream: leer bytes

La operación básica es **`int read()`**: lee **el siguiente byte**.

**¿Por qué devuelve `int` y no `byte`?** Porque tiene que poder avisar **"no hay más nada"**. Un byte leído es un valor entre **0 y 255**, y cuando se acaba el flujo, `read()` devuelve **`-1`** (EOF, *end of file*). Si devolviera un `byte` de Java (que va de -128 a 127), el -1 se confundiría con un dato.

```java
int dato;
while ((dato = entrada.read()) != -1) {   // leo hasta que se acabe
    // hago algo con dato
}
```

Las hijas más comunes de `InputStream`:

| Clase | Para qué |
|---|---|
| `FileInputStream` | Leer bytes **de un archivo**. |
| `ByteArrayInputStream` | Tratar un `byte[]` que ya está en memoria como si fuera un flujo. |
| `BufferedInputStream` | Leer **de a lotes** (ver buffers, más abajo). |
| `DataInputStream` | Leer **tipos de Java directamente**: `readInt()`, `readDouble()`, `readBoolean()`... Al llegar al final no devuelve -1: tira **`EOFException`** (chequeada). |
| `ObjectInputStream` | Leer **objetos enteros** (deserializar) con `readObject()`. |

### OutputStream: escribir bytes

Lo mismo, pero al revés. La operación básica es **`void write(int b)`** (también `write(byte[] b)`). No devuelve nada: solo escribe.

| Clase | Para qué |
|---|---|
| `FileOutputStream` | Escribir bytes **a un archivo**. `new FileOutputStream(archivo, true)` **agrega al final** en vez de pisar. |
| `ByteArrayOutputStream` | Escribir en un `byte[]` en memoria. |
| `BufferedOutputStream` | Escribir **de a lotes**. |
| `DataOutputStream` | `writeInt()`, `writeDouble()`... |
| `ObjectOutputStream` | Escribir **objetos enteros** (serializar) con `writeObject()`. |

---

## Los flujos de texto

### Reader: leer caracteres

`Reader.read()` también devuelve `int`: un carácter Unicode (entre 0 y 65535), o `-1` al final.

| Clase | Para qué |
|---|---|
| `FileReader` | Leer texto **de un archivo**. |
| `InputStreamReader` | **Puente**: convierte un flujo de **bytes** en un flujo de **caracteres**. `FileReader` es, justamente, una hija de esta clase. |
| `StringReader` / `CharArrayReader` | Leer un `String` o un `char[]` como si fuera un flujo. |
| **`BufferedReader`** | Lee de a lotes y tiene **`readLine()`**: devuelve una **línea entera** como `String`, o **`null`** cuando se acaba el archivo. |

`readLine()` es lo que vas a usar siempre para leer texto. Devuelve la línea **sin** el salto de línea final. Y no te tenés que preocupar por si el sistema operativo usa `\n` o `\r\n`: Java lo resuelve por vos.

### Writer: escribir caracteres

| Clase | Para qué |
|---|---|
| `FileWriter` | Escribir texto **a un archivo**. `new FileWriter(archivo, true)` **agrega al final** (modo *append*). |
| `OutputStreamWriter` | Puente de caracteres a bytes. |
| **`BufferedWriter`** | Escribe de a lotes. Tiene `newLine()` para el salto de línea. |
| `PrintWriter` | Tiene `print()`, `println()` y `printf()`, igual que la consola. |

Los `Writer` tienen `write(String s)`, que escribe un texto entero.

---

## Componer flujos: los flujos se "enchufan" entre sí

Los flujos se **combinan**: uno envuelve a otro y le agrega una capacidad. Pensalo como **adaptadores enchufados uno detrás del otro**.

```java
// "Quiero leer TEXTO, de un ARCHIVO, de a LOTES, por LINEAS"
File archivo = new File("bestiario.txt");
FileReader lectorArchivo = new FileReader(archivo);          // sabe leer caracteres de un archivo
BufferedReader lector = new BufferedReader(lectorArchivo);   // le agrega lotes y readLine()

// Lo mismo, en una linea:
BufferedReader lector = new BufferedReader(new FileReader("bestiario.txt"));

// Binario, de un archivo, de a lotes:
BufferedInputStream entrada = new BufferedInputStream(new FileInputStream("mapa.png"));
```

Fijate que es **composición** (un objeto que **tiene** otro y le delega), no herencia. `BufferedReader` no sabe de dónde vienen los caracteres: solo sabe que viene **un `Reader`**, cualquiera que sea. Por eso funciona igual con un `FileReader` que con un `InputStreamReader(System.in)`. (Este diseño de "envolver para agregar funcionalidad" es otro patrón, el **Decorator**, que la materia no ve.)

---

## La clase File

**`File` NO es un flujo y NO lee ni escribe el contenido.** Es una **abstracción de una ruta** en el disco: representa "el archivo que está en tal lugar", exista o no.

```java
File archivo = new File("partidas/thorin.txt");

archivo.exists();            // ¿existe?
archivo.isFile();            // ¿es un archivo?
archivo.isDirectory();       // ¿es una carpeta?
archivo.length();            // tamaño en bytes
archivo.getName();           // "thorin.txt"
archivo.getAbsolutePath();   // la ruta completa
archivo.delete();            // lo borra: devuelve true/false, NO tira excepcion
archivo.renameTo(new File("otra/ruta.txt"));  // renombra o mueve: devuelve true/false
archivo.createNewFile();     // crea un archivo vacio (tira IOException)
new File("partidas").mkdirs();   // crea la carpeta (y las intermedias)
new File("partidas").listFiles(); // File[] con el contenido de la carpeta
```

> 💀 `delete()` y `renameTo()` **no tiran excepción** si fallan: devuelven `false`. Si no chequeás el resultado, el error pasa en silencio. En una librería bien hecha, si devuelve `false`, **tirás vos una excepción propia**. (Esto es justo lo que pide la Actividad de la materia.)

> Las rutas relativas (`"partidas/thorin.txt"`) son relativas a la **carpeta desde donde se ejecuta el programa** (en el IDE, normalmente la raíz del proyecto).

---

## Abrir, usar y CERRAR

Todo flujo tiene un ciclo de vida:
1. **Se abre** cuando se crea (`new FileReader(...)`).
2. **Se usa** (`read`, `write`).
3. **Se cierra** con **`close()`**.

**¿Por qué es tan importante cerrar?** Cuando abrís un archivo, el **sistema operativo** te da el control de ese archivo (un *file handle*). Si no lo cerrás, el sistema operativo **no lo suelta**: otros programas no pueden usarlo, o ven una versión vieja, y si abrís muchos archivos sin cerrarlos, te quedás sin handles.

Además, los flujos con buffer guardan datos en memoria **antes** de escribirlos. Si no los vaciás, **perdés esos datos**. Para eso está **`flush()`**: "escribí ya todo lo que tengas en el buffer". `close()` hace un `flush()` antes de cerrar.

Y como **prácticamente todo en `java.io` tira `IOException` (chequeada)**, el patrón de la cátedra es **try-catch-finally**, con el cierre en el `finally`:

```java
public List<String> leerLineas(String ruta) throws ArchivoException {
    List<String> lineas = new ArrayList<>();
    BufferedReader lector = null;          // declarado AFUERA del try, para verlo en el finally
    try {
        lector = new BufferedReader(new FileReader(ruta));
        String linea;
        while ((linea = lector.readLine()) != null) {
            lineas.add(linea);
        }
        return lineas;
    } catch (FileNotFoundException e) {
        throw new ArchivoException("No existe el archivo " + ruta, e);   // con causa!
    } catch (IOException e) {
        throw new ArchivoException("Error leyendo " + ruta, e);
    } finally {
        if (lector != null) {              // si fallo el new, lector sigue siendo null
            try {
                lector.close();            // cerrar el de afuera cierra tambien el de adentro
            } catch (IOException e) {
                // no hay mucho que hacer: ya estamos saliendo
            }
        }
    }
}
```

Fijate:
- El flujo se declara **afuera** del `try`, por una cuestión de *scope*: si no, el `finally` no lo ve.
- El `if (lector != null)`: si el `new FileReader` falló (el archivo no existe), `lector` nunca se asignó.
- **Cerrar el flujo de afuera** (el `BufferedReader`) **cierra los de adentro** (el `FileReader`).
- `FileNotFoundException` es **hija** de `IOException`, así que va **primero** en los catch. Si la ponés después, no compila: sería código inalcanzable.
- Se **traduce** la excepción técnica a una propia, **con la causa** (tu apunte del Ej20).

### try-with-resources (Java 7+)

Los apuntes de la materia usan `finally`. Existe una forma más corta que cierra **sola**:

```java
try (BufferedReader lector = new BufferedReader(new FileReader(ruta))) {
    // usar lector
} catch (IOException e) {
    throw new ArchivoException("Error leyendo " + ruta, e);
}   // aca se llama a lector.close() automaticamente, haya o no excepcion
```

Funciona con cualquier clase que implemente `AutoCloseable` (todos los flujos lo hacen). **Sabé las dos**: la del `finally` porque es la de la cátedra, y esta porque es la que se usa hoy.

---

## Recetas básicas

### Escribir texto

```java
BufferedWriter escritor = new BufferedWriter(new FileWriter("cronica.txt"));          // pisa el archivo
BufferedWriter escritor = new BufferedWriter(new FileWriter("cronica.txt", true));    // agrega al final
escritor.write("Thorin ataco al goblin");
escritor.newLine();
escritor.close();
```

### Copiar un archivo binario (sirve para cualquier archivo)

```java
InputStream entrada = new BufferedInputStream(new FileInputStream(origen));
OutputStream salida = new BufferedOutputStream(new FileOutputStream(destino));
byte[] buffer = new byte[8192];
int leidos;
while ((leidos = entrada.read(buffer)) != -1) {   // read(byte[]) devuelve CUANTOS leyo
    salida.write(buffer, 0, leidos);              // escribo SOLO los que lei
}
// (cerrar los dos en el finally)
```

> 💀 El último lote casi nunca llena el buffer entero. Si escribís `salida.write(buffer)` en vez de `write(buffer, 0, leidos)`, el final del archivo copiado queda con **basura** de la vuelta anterior. Por eso `read(byte[])` devuelve **cuántos bytes leyó**.

### Leer un archivo binario entero a un byte[]

```java
File archivo = new File(ruta);
byte[] contenido = new byte[(int) archivo.length()];
// ... leer en un ciclo, como el de copiar, acumulando en "contenido"
```

### Mover un archivo

"Mover" es "copiar y después borrar el original" (o `renameTo()`, que puede fallar si el destino está en otro disco).

---

## Buffers: leer de a lotes

**Buffer**: un almacenamiento **temporal** donde se acumulan datos antes de usarlos. Es lo que pasa cuando un video "carga" unos segundos antes de reproducirse.

Sin buffer, **cada byte** que leés es **una llamada al sistema operativo**. Leer un PDF de 480 MB serían 480 millones de llamadas. Con un buffer de 8 KB son unas 60 mil.

| | Sin buffer | Con buffer |
|---|---|---|
| Velocidad | Lento: una llamada al sistema por byte | **Rápido**: una llamada por lote |
| Memoria | Menos | **Más**: el lote vive en memoria |
| CPU | Más uso (muchas llamadas) | Menos |

**¿Siempre buffer?** El apunte dice que depende. Para archivos chicos, la diferencia no se nota. Para archivos grandes, sí. Y en texto, el `BufferedReader` te da además `readLine()`, que es razón suficiente para usarlo siempre.

¿Por qué no un buffer enorme, de varios megas? Porque todo eso es memoria ocupada. Hay que buscar un equilibrio, y 8 KB (8192 bytes) es un valor típico.

---

## Entrada y salida por consola

La clase `System` tiene tres **atributos estáticos** que son flujos:

```java
public final static InputStream in;    // entrada estandar (el teclado)
public final static PrintStream out;   // salida estandar (la consola)
public final static PrintStream err;   // salida de errores (en el IDE sale en rojo)
```

Así que `System.out.println(...)` es "llamar a `println()` sobre el flujo de salida `out`". Siempre estuviste usando un flujo.

- `print("x")`: imprime, sin salto de línea.
- `println("x")`: imprime y agrega un salto de línea.
- `printf("Thorin tiene %d de oro y %.2f de peso%n", 50, 12.5)`: imprime con formato. `%d` es un entero, `%f` un decimal (`%.2f`, con 2 decimales), `%s` un texto y `%n` un salto de línea.

### Leer de la consola

`System.in` es un `InputStream` pelado: `System.in.read()` lee **un byte** (y además **se queda esperando** hasta que el usuario escriba algo y aprete Enter). Muy incómodo. La solución es **componer flujos**:

```java
BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
//                                          ^ bytes a caracteres  ^ el teclado
System.out.print("Nombre del aventurero: ");   // print, para que el cursor quede al lado
String nombre = teclado.readLine();             // espera hasta el Enter
```

Todo lo que viene del teclado es **texto**. Para convertirlo:

```java
int nivel = Integer.parseInt("3");          // primitivo int
Integer nivel = Integer.valueOf("3");       // objeto Integer
double peso = Double.parseDouble("12.5");
boolean activo = Boolean.parseBoolean("true");
```

> 💀 `Integer.parseInt("tres")` tira **`NumberFormatException`** (no chequeada). Cuando lees números del usuario, atrapala.

> La clase **`Scanner`** (`new Scanner(System.in)`, con `nextLine()` y `nextInt()`) hace lo mismo de forma más simple. Los apuntes usan `BufferedReader`, así que sabé esa.

---

## Casos avanzados

### RandomAccessFile: archivos de acceso aleatorio

Un `FileInputStream` lee **de principio a fin**, en orden. Un **`RandomAccessFile`** tiene un **puntero** que podés **mover a cualquier posición** del archivo, para leer o escribir **ahí**. Es lectura y escritura en una sola clase.

Sirve para usar un archivo como una **mini base de datos de registros de tamaño fijo**.

```java
// modo "r" = solo lectura, "rw" = lectura y escritura
RandomAccessFile raf = new RandomAccessFile(new File("albumes.dat"), "rw");

raf.seek(912);              // muevo el puntero al byte 912
raf.readInt();              // leo un int (4 bytes) desde ahi
raf.writeDouble(8.5);       // escribo un double (8 bytes) en la posicion actual
raf.length();               // tamaño del archivo
raf.close();
```

**La clave son los registros de tamaño fijo.** Si cada álbum ocupa siempre lo mismo:
- Título: 35 caracteres × 2 bytes = **70 bytes** (rellenando con espacios si es más corto).
- Artista: **70 bytes**.
- Cantidad de temas: `int` = **4 bytes**.
- Puntaje: `double` = **8 bytes**.
- **Total: 152 bytes por registro.**

Entonces, el registro número N empieza en el byte **`(N - 1) * 152`**. El álbum 7 empieza en `6 * 152 = 912`. Puedo **saltar directo** sin leer los 6 anteriores, y **actualizar** solo el puntaje sin reescribir el archivo entero.

Tamaños que hay que saber: `int` = 4 bytes, `long` = 8, `double` = 8, `float` = 4, `char` = 2, `boolean` = 1.

### URL

Una `URL` también puede ser el origen de un flujo:

```java
URL url = new URL("https://ejemplo.com/datos.txt");
InputStream entrada = url.openStream();     // y de ahi, como cualquier InputStream
```

### java.nio (solo de nombre)

Todo `java.io` es **bloqueante**: mientras lee o escribe, el programa **se queda esperando**. El paquete **`java.nio`** ("new I/O") trae clases **no bloqueantes**. Según el apunte, **está fuera del alcance de la materia**: basta con saber que existe y para qué. (De ahí salen también las clases utilitarias `Files` y `Paths`, que hacen en una línea cosas como copiar un archivo.)

---

## Serialización: guardar objetos enteros

Hasta acá guardamos **bytes** o **texto**. ¿Y si quiero guardar **un `Personaje` entero**, con su nombre, su HP y su mochila llena de items, y después recuperarlo tal cual?

**Serializar** es convertir un objeto (y todos los objetos a los que apunta) en una secuencia de bytes. **Deserializar** es reconstruir el objeto a partir de esos bytes.

### 1. La clase tiene que implementar `Serializable`

```java
import java.io.Serializable;

public class Item implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private int peso;
}
```

- **`Serializable` es una interfaz "marcadora"**: **no tiene ningún método**. Solo le avisa a Java "los objetos de esta clase se pueden serializar". Si intentás serializar un objeto que no la implementa, sale **`NotSerializableException`**.
- **Todo lo que el objeto referencia también tiene que ser `Serializable`.** Si `Personaje` tiene una `Mochila`, y la mochila tiene una `List<Item>`, entonces `Mochila` e `Item` también lo tienen que implementar. (`String`, `Integer`, `ArrayList` y `HashMap` ya lo son.)
- **`serialVersionUID`** es un número de versión de la clase. Si guardás un objeto, después le cambiás atributos a la clase y tratás de leer el archivo viejo, Java compara versiones y tira `InvalidClassException` si no coinciden. Si no lo declarás, Java calcula uno automático que cambia con cualquier modificación de la clase.

### 2. Escribir con ObjectOutputStream

```java
ObjectOutputStream salida = null;
try {
    salida = new ObjectOutputStream(new FileOutputStream("partida.dat"));
    salida.writeObject(thorin);        // guarda thorin y TODO lo que tiene adentro
} finally {
    if (salida != null) salida.close();
}
```

### 3. Leer con ObjectInputStream

```java
ObjectInputStream entrada = null;
try {
    entrada = new ObjectInputStream(new FileInputStream("partida.dat"));
    Personaje recuperado = (Personaje) entrada.readObject();   // devuelve Object: hay que castear
} finally {
    if (entrada != null) entrada.close();
}
```

`readObject()` puede tirar `IOException` y también **`ClassNotFoundException`** (chequeada): si en el archivo hay un objeto de una clase que tu programa no conoce.

### transient: lo que no se guarda

Un atributo marcado **`transient`** **no se serializa**. Al deserializar, queda en su valor por defecto (`null`, `0` o `false`).

```java
public class Personaje implements Serializable {
    private String nombre;
    private int hp;
    private transient Dado dado;   // no tiene sentido guardar el dado (o no es Serializable)
}
```

> 💀 Al deserializar, **el constructor de la clase no se ejecuta** (el objeto se reconstruye directo desde los bytes). Si tu constructor inicializaba un atributo `transient`, después de leer el objeto va a estar en `null`. Hay que volver a inicializarlo a mano.

> Los atributos **`static` tampoco se serializan**: son de la clase, no del objeto.

> Lo que se recupera es un **objeto nuevo**: igual (si tenés `equals()`), pero **no idéntico** al original.

---

## La Actividad de la materia: librería de entrada/salida

La consigna oficial (carpeta 08) pide una **librería** con operaciones para:
1. **Copiar** archivos de un lugar a otro, binarios y de texto.
2. **Moverlos**, binarios y de texto.
3. **Borrarlos**.
4. **Obtener el contenido**: si es de texto, el texto; si es binario, el `byte[]`.
5. **Agregar texto al final** de un archivo.

Y pone condiciones que valen para **todas** las actividades y el TP:
- Usar **herencia, sobrecarga, sobreescritura, polimorfismo** y lo que convenga.
- **Manejar bien las excepciones y crear las propias.**
- **No acoplar los métodos a la consola**: un método de la librería **no hace `System.out.println`** (devuelve o tira excepción). Si lo hace, tiene que estar justificado con un comentario.
- **Nombres que se documenten solos**: nada de `x`, `nom` o `val`. Usá `nombreDelArchivo`, `contenidoLeido`, `valorDeRetorno`.
- Respetar las convenciones de código.

Está integrada en el Acto XI, con temática de D&D.

### La otra Actividad que entra en este acto: librería de validación (carpeta 06)

Es de la carpeta de excepciones, pero la practicamos acá porque usa lo mismo (librería, excepciones propias y nada de consola):
- Una **librería de validación de valores**: por cada valor inválido, **tira una excepción** que indique el problema.
  ```java
  public String validarTexto(String texto) throws TextoVacioException {
      if (texto.length() == 0) {
          throw new TextoVacioException("El texto es invalido");
      }
      return texto;
  }
  ```
- La consigna aclara que **va a servir para el proyecto final**, que tiene muchas pantallas con muchos campos. Ideas que da: rangos de números, números negativos, texto solo con letras, solo con números o que tenga los dos.
- Hay que crear **todas las excepciones** que hagan falta (pensá en una **jerarquía**: una `ValidacionException` padre y las específicas como hijas).
- Mismas reglas: nada de consola en los métodos, nombres claros y un `main` que demuestre que funciona.

---

## Lo que te pueden preguntar en el final

- ¿Qué es un flujo? ¿Cómo se define si es de entrada o de salida?
- ¿Qué diferencia hay entre `InputStream`/`OutputStream` y `Reader`/`Writer`? ¿Cuándo usás cada uno?
- ¿Por qué `read()` devuelve `int` y no `byte`?
- ¿Qué es `File`? ¿Lee el contenido del archivo?
- ¿Por qué hay que cerrar los flujos? ¿Dónde se cierran? ¿Qué es `flush()`?
- ¿Qué es un buffer? Ventajas y desventajas.
- ¿Qué significa "componer flujos"? Dá un ejemplo.
- ¿Qué son `System.in`, `System.out` y `System.err`? ¿Cómo leés una línea de la consola?
- ¿Qué es un `RandomAccessFile`? ¿Para qué sirve el `seek()`?
- ¿Qué es serializar? ¿Qué hace falta para que una clase sea serializable? ¿Qué es `transient`? ¿Y `serialVersionUID`?

---

## ⚠️ Ojo con los apuntes (tienen errores)

1. **Tamaño del `int`**: el apunte de casos avanzados dice que un `int` ocupa 2 bytes. Ocupa **4 bytes** (32 bits). El mismo apunte lo dice bien unas líneas más abajo, en la cuenta de los 152 bytes.
2. **Rango del `byte` y de `read()`**: el apunte de flujos de la materia dice que un byte va de -127 a 128 y que `read()` devuelve de 0 a 256. Lo correcto es: el tipo `byte` va de **-128 a 127**, y `read()` devuelve de **0 a 255**, o **-1** al final. (El apunte de la Parte 2 lo dice bien, aunque tiene un error de tipeo: donde dice "usa al valor 1" es "-1".)
3. **`System.out`** es un **`PrintStream`**, no un `PrintWriter` como dice el apunte de consola. (El apunte de flujos de la materia lo dice bien.)
4. **`BufferedWriter`**: el apunte de texto y binarios dice que "el único que escribirá de a lotes es el BufferedReader". Es el **`BufferedWriter`** (un Reader no escribe).
5. **`Socket`** está en **`java.net`**, no en `java.io`.
6. Se escribe `System.getenv(...)` (todo en minúscula), no `getEnv`.
7. **Ejemplo de URL**: `while (leido = is.read() < 0)` no compila y la lógica está al revés. Es `while ((leido = is.read()) != -1)`.
8. **Texto contra binario**: el apunte dice que el número 157831 en un archivo de texto ocupa 12 bytes "porque cada carácter ocupa 2 bytes". Los `char` ocupan 2 bytes **en memoria**. En un archivo, depende de la **codificación**: en UTF-8 esos 6 dígitos ocupan 6 bytes. La idea de fondo sí es correcta: un `int` binario ocupa siempre 4 bytes, y como texto ocupa un byte o más por dígito.
