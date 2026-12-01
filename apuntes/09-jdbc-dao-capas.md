# JDBC, DAO y diseño en capas

> **De dónde sale esto**
> - Materia 09 (la carpeta se llama "Introducción a Java Swing", pero adentro es base de datos): *JDBC. Qué es y para qué sirve*, *Acceso a datos mediante DAO*, *Diseño en capas*, *Actividad: librería de utilidades de base de datos*
> - Referencia de código: proyectos `TP9` (carpeta 09) y `Varios/jdbc`.
>
> **Antes leé**: `05-patrones-de-diseno.md` (Singleton y Template Method aparecen acá), tus notas de excepciones y `Apunte Ej20 - Excepciones y causas.md`.
> Ejercicios: **Acto XII** de la guía de D&D.
>
> Nota de la consigna del TP: **"en esta materia no se evalúa el diseño de base de datos ni el manejo de SQL; se evalúa el diseño orientado a objetos"**. El SQL que necesitás es básico: `CREATE TABLE`, `INSERT`, `SELECT`, `UPDATE` y `DELETE`. Lo que importa es **cómo organizás las clases** alrededor de eso.

---

## JDBC: qué es

**JDBC** (*Java DataBase Connectivity*) es el framework de Java para hablar con bases de datos. Está en el paquete **`java.sql`**.

La idea clave: **JDBC es casi todo interfaces.**

| Interfaz | Representa |
|---|---|
| `Connection` | Una conexión abierta con la base. |
| `Statement` / `PreparedStatement` | Una sentencia SQL para ejecutar. |
| `ResultSet` | Los resultados de una consulta (las filas que volvieron). |

¿Y quién implementa esas interfaces? **Cada proveedor de base de datos.** Oracle hace las clases para Oracle y MySQL, PostgreSQL para PostgreSQL, y así. Ese paquete de clases (un `.jar`) se llama **driver JDBC**.

```
Tu código ──habla con──▶ Connection, Statement, ResultSet (interfaces de java.sql)
                                    ▲
                    ┌───────────────┼────────────────┐
              driver de H2   driver de MySQL   driver de PostgreSQL
           (clases concretas que implementan esas interfaces)
```

**Es polimorfismo puro.** Tu código usa `Connection`. Por debajo hay un `org.h2.jdbc.JdbcConnection`, pero vos no lo sabés ni te importa. Si cambiás H2 por PostgreSQL, cambiás el driver y la URL de conexión, y **tu código sigue compilando**. Es "programar contra interfaces" aplicado por los mismos creadores de Java.

### H2: la base que usa la cátedra

**H2** es una base de datos escrita en Java. Funciona en tres modos: **en memoria** (se borra al cerrar el programa), **en archivo** (se guarda en disco) o como **servidor**. El `.jar` de H2 trae el motor y el driver juntos.

En tu proyecto Maven se agrega al `pom.xml`, dentro de `<dependencies>`:

```xml
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <version>2.3.232</version>
</dependency>
```

(En Eclipse sin Maven, como dice el apunte: botón derecho en el proyecto, *Properties > Java Build Path > Libraries > Add JARs*.)

URLs de conexión típicas de H2:
- `jdbc:h2:mem:mazmorra`: en memoria.
- `jdbc:h2:./datos/mazmorra`: en un archivo dentro de la carpeta del proyecto (crea `datos/mazmorra.mv.db`).
- `jdbc:h2:tcp://localhost/~/mazmorra`: contra un servidor H2.
- Usuario `sa`, contraseña vacía (`""`) por defecto.

---

## Analogía: una llamada telefónica

Hablar con la base es como hacer una llamada:

```
Tu programa ──── driver H2 ──── archivo datos/mazmorra.mv.db
  (Java)        (el .jar)         (la base de datos)
```

| Pieza de JDBC | En la llamada | Qué hace |
|---|---|---|
| `Class.forName("org.h2.Driver")` | Tener la compañía de teléfono | Carga el driver, que es el que sabe hablar con H2 |
| `"jdbc:h2:./datos/mazmorra"` | El número | Indica a qué base conectarse |
| `DriverManager.getConnection(...)` | Marcar | Abre la conexión y te la devuelve |
| `Connection` | La llamada en curso | El canal abierto con la base |
| `Statement` / `PreparedStatement` | Lo que decís | El SQL que mandás |
| `ResultSet` | Lo que te responden | Las filas que vuelven de un `SELECT` |
| `close()` | Cortar | Libera la conexión |

Los 4 pasos de abajo son exactamente eso: **conseguir compañía, marcar, hablar y cortar**.

---

## Los 4 pasos de siempre

Cada vez que hablás con la base, se repiten los mismos pasos:
1. **Cargar el driver.**
2. **Obtener la conexión.**
3. **Ejecutar la sentencia.**
4. **Cerrar la conexión.**

```java
Connection conexion = null;                       // afuera del try, por el scope del finally
try {
    // 1. Cargar el driver (registrar la clase principal del driver)
    Class.forName("org.h2.Driver");

    // 2. Obtener la conexion
    conexion = DriverManager.getConnection("jdbc:h2:./datos/mazmorra", "sa", "");

    // 3. Ejecutar
    Statement sentencia = conexion.createStatement();
    sentencia.executeUpdate("CREATE TABLE IF NOT EXISTS PERSONAJE (ID INT PRIMARY KEY, NOMBRE VARCHAR(50), HP INT)");

} catch (ClassNotFoundException e) {
    // el .jar del driver no esta en el classpath
} catch (SQLException e) {
    // cualquier problema con la base
} finally {
    // 4. Cerrar, SIEMPRE
    try {
        if (conexion != null) conexion.close();
    } catch (SQLException e) {
        // ...
    }
}
```

### Paso 1: `Class.forName("org.h2.Driver")`

Carga **por nombre** la clase principal del driver (la clase de *bootstrap*), y con eso la registra en el `DriverManager`. El nombre sale de la documentación de cada driver.

Como el nombre es un **`String`**, el compilador no puede verificar que esa clase exista. Si el `.jar` no está en el classpath, falla **en ejecución** con **`ClassNotFoundException`** (chequeada).

> Desde JDBC 4 (Java 6), los drivers modernos se registran solos y este paso ya no es obligatorio. Pero **la cátedra lo usa**, así que ponelo.

### Paso 2: `DriverManager.getConnection(url, usuario, contraseña)`

`DriverManager` es el registro de drivers. Mira la URL (`jdbc:h2:...`), elige el driver que corresponde y te devuelve un objeto que **implementa `Connection`**.

### Paso 3: ejecutar

`conexion.createStatement()` te da un `Statement`. Hay tres formas de ejecutar:

| Método | Para | Devuelve |
|---|---|---|
| `boolean execute(sql)` | Cualquier cosa. Se usa para **DDL** (`CREATE TABLE`...) | `true` si devolvió un `ResultSet` |
| `int executeUpdate(sql)` | **DML que modifica**: `INSERT`, `UPDATE`, `DELETE` | **Cantidad de filas afectadas** |
| `ResultSet executeQuery(sql)` | **Consultas**: `SELECT` | Un **`ResultSet`** con los resultados |

> Sobre `execute()`: el apunte dice que devuelve `true` si "se pudo completar". En realidad devuelve `true` si el resultado es un `ResultSet` (o sea, si fue una consulta) y `false` si no. Para un `CREATE TABLE` devuelve `false` aunque haya salido todo bien. Si algo falla, tira `SQLException`.

### Paso 4: cerrar

Las conexiones son **recursos caros y limitados**: la base acepta una cantidad máxima. **Siempre** se cierran, en el `finally`. Y como `close()` también tira `SQLException`... necesita su propio try-catch. (Sí, JDBC tiene un "exceso de excepciones chequeadas", y el apunte lo reconoce.)

Si abriste `ResultSet`, `Statement` y `Connection`, se cierran **en orden inverso**: primero el `ResultSet`, después el `Statement` y por último la `Connection`.

---

## PreparedStatement: la forma correcta de pasar datos

El apunte usa `Statement` con el SQL armado como `String`. Para insertar datos que vienen del usuario, **eso es peligroso**:

```java
String nombre = campoNombre.getText();   // lo que tipeo el usuario
sentencia.executeUpdate("INSERT INTO PERSONAJE (NOMBRE) VALUES ('" + nombre + "')");
```

- Si el usuario escribe `D'Artagnan`, la comilla **rompe el SQL**.
- Si escribe algo malicioso, puede **ejecutar SQL propio** contra tu base. Esto se llama **inyección SQL**.

**`PreparedStatement`** separa el SQL de los datos: pone **`?`** donde van los valores y los carga después, con su tipo.

```java
String sql = "INSERT INTO PERSONAJE (ID, NOMBRE, HP) VALUES (?, ?, ?)";
PreparedStatement sentencia = conexion.prepareStatement(sql);
sentencia.setInt(1, 7);              // el primer ? (los indices arrancan en 1!)
sentencia.setString(2, nombre);      // el segundo ?: el driver se encarga de las comillas
sentencia.setInt(3, 40);
int filas = sentencia.executeUpdate();
```

**Usá siempre `PreparedStatement` cuando haya datos variables.** Es lo profesional, y en el oral suma.

---

## ResultSet: leer los resultados

`executeQuery()` devuelve un **`ResultSet`**: un contenedor de las filas (o *tuplas*) que devolvió la consulta, con un **puntero** que **arranca ANTES de la primera fila**.

```
             ID   NOMBRE     HP
puntero ▶
             1    Thorin     40
             2    Raistlin   22
             3    Tasslehoff 25
```

- **`next()`**: avanza el puntero a la fila siguiente. Devuelve `true` si había una fila, y `false` si ya no quedan.
- **`getXxx("columna")`**: lee un valor de la fila actual, según su tipo: `getInt("ID")`, `getString("NOMBRE")`, `getDouble(...)`, `getBoolean(...)`, `getDate(...)` (que devuelve un `java.sql.Date`).
- También por **número de columna**, que **arranca en 1**, no en 0: `getString(2)`.
- Si en la consulta usaste un alias (`SELECT NOMBRE AS N ...`), en el `getXxx` va el alias.

El recorrido típico, **reconstruyendo los objetos** a partir de las filas:

```java
List<Personaje> personajes = new ArrayList<>();
ResultSet resultado = sentencia.executeQuery("SELECT ID, NOMBRE, HP FROM PERSONAJE");
while (resultado.next()) {                          // mientras haya filas
    int id = resultado.getInt("ID");
    String nombre = resultado.getString("NOMBRE");
    int hp = resultado.getInt("HP");
    personajes.add(new Personaje(id, nombre, hp));  // fila -> objeto
}
```

Esto es **el corazón de la persistencia**: para guardar un objeto, lo **"partís"** en valores que una tabla entiende (`INSERT`). Para recuperarlo, **lo volvés a armar** a partir de las columnas (`SELECT` y después `new`).

---

## SQLException

Casi **todo** en JDBC tira **`SQLException`** (chequeada). Tiene dos métodos útiles para saber **qué pasó en la base**:
- **`getErrorCode()`**: el código de error **propio del motor** (un `int`). En H2, violar una clave única o primaria da **23505**.
- **`getSQLState()`**: un código estándar, como `String`.

Sirven para **traducir** el error técnico a una excepción con significado:

```java
} catch (SQLException e) {
    if (e.getErrorCode() == 23505) {
        throw new DAOException("Ya existe un personaje con ese id", e);
    }
    throw new DAOException("Error al guardar el personaje", e);
}
```

---

## Transacciones

Una **transacción** es una **unidad de trabajo**: un grupo de operaciones que se hacen **todas o ninguna** (son **atómicas**).

El ejemplo clásico es una transferencia bancaria:
1. Restar $100 de la cuenta A.
2. Sumar $100 a la cuenta B.
3. Registrar el movimiento.

Si el paso 2 falla después de hacer el 1, **desaparecieron $100**. La base quedó en un **estado inconsistente**. Con una transacción:
- Si todo salió bien, **`commit()`**: se confirma todo junto.
- Si algo falló, **`rollback()`**: se deshace todo y la base queda **como estaba antes de empezar**.

En JDBC:
- **`setAutoCommit(true)`** (el valor por defecto): **cada sentencia es su propia transacción** y se confirma sola apenas se ejecuta.
- **`setAutoCommit(false)`**: el manejo es **manual**. Nada se confirma hasta que llames a `commit()`.

```java
Connection conexion = null;
try {
    conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
    conexion.setAutoCommit(false);                 // empiezo a manejar yo la transaccion

    // ... restar oro al comprador
    // ... sumar oro al vendedor
    // ... mover el item de una mochila a otra

    conexion.commit();                             // salio todo bien: confirmo
} catch (SQLException e) {
    try {
        if (conexion != null) conexion.rollback(); // algo fallo: deshago TODO
    } catch (SQLException e2) { /* ... */ }
    throw new DAOException("No se pudo completar la compra", e);
} finally {
    try {
        if (conexion != null) conexion.close();
    } catch (SQLException e) { /* ... */ }
}
```

---

## El patrón DAO (Data Access Object)

### El problema

JDBC nos independiza del **motor**: cambiamos el driver y el código compila. Pero en la práctica **cada motor tiene su "dialecto" de SQL**, levemente distinto del estándar (SQL-92 / SQL-99), así que al cambiar de motor algunas consultas empiezan a fallar.

Y hay un problema más grande: **¿y si mañana los datos no están en una base, sino en archivos? ¿O en un servicio web?** Si el SQL está desparramado por todo el programa (en las pantallas, en la lógica), cambiar eso es una pesadilla.

### La solución

**DAO desacopla los datos del lugar y la tecnología donde se guardan.** Va un paso más allá que JDBC: con JDBC no estás atado a un **motor**; con DAO no estás atado a una **forma de almacenar**.

¿Cómo? Con lo de siempre: **una interfaz** que define las operaciones de persistencia de una entidad, y **una o más implementaciones**.

```java
// La entidad: una clase comun, con sus datos (no sabe nada de bases de datos)
public class Personaje {
    private int id;
    private String nombre;
    private int hp;
    // constructores, getters, setters...
}

// El DAO: QUE se puede hacer con los personajes guardados (el contrato)
public interface PersonajeDAO {
    void crear(Personaje personaje) throws DAOException;
    void actualizar(Personaje personaje) throws DAOException;
    void borrar(int id) throws DAOException;
    Personaje buscar(int id) throws DAOException;
    List<Personaje> listar() throws DAOException;
}

// Una implementacion: COMO se hace con H2
public class PersonajeDAOH2 implements PersonajeDAO {
    public void crear(Personaje personaje) throws DAOException {
        // Connection, PreparedStatement, INSERT...
    }
    // ...
}

// Otra implementacion: COMO se hace con un archivo
public class PersonajeDAOArchivo implements PersonajeDAO { ... }

// Otra: en memoria, con un Map (util para pruebas)
public class PersonajeDAOMemoria implements PersonajeDAO { ... }
```

Esas cinco operaciones se conocen como **CRUD**: **C**reate, **R**ead, **U**pdate y **D**elete (crear, leer, actualizar y borrar). El **segundo parcial** es exactamente esto: **"un CRUD completo de una entidad, con excepciones y pantallas en Swing"**.

```java
PersonajeDAO dao = new PersonajeDAOH2();
dao.crear(thorin);

dao = new PersonajeDAOArchivo();   // cambio la implementacion...
dao.crear(thorin);                 // ...y el codigo que usa el DAO no cambia
```

**Polimorfismo otra vez.** El que usa `PersonajeDAO` nunca sabe si por debajo hay H2, un archivo o un `Map`.

> El apunte aclara que **DAO no es un patrón de diseño en sentido estricto** (como Strategy o State): nació como un "patrón empresarial", una solución a problemas típicos de las grandes aplicaciones Java. Pero superó la prueba del tiempo y hoy es la forma estándar de encarar la persistencia.

### Reglas de un buen DAO

1. **Hay un DAO por entidad**: `PersonajeDAO`, `ItemDAO`, `MisionDAO`.
2. **El DAO recibe y devuelve OBJETOS del dominio**: `Personaje`, `List<Personaje>`. **Nunca un `ResultSet`**: eso es de `java.sql`, y si el DAO lo devolviera, el que lo usa quedaría atado a la base de datos. (¿Cómo devolvería un `ResultSet` la implementación de archivo?)
3. **El DAO NO tira `SQLException`**: tira una excepción **propia**, como `DAOException`, con la `SQLException` como **causa**. Mismo motivo: la versión de archivo no tiene SQL.
4. **El DAO no muestra nada en pantalla** ni hace `System.out.println`. Solo guarda y recupera.
5. **El DAO no tiene lógica de negocio.** "Un personaje no puede tener HP negativo" o "no se puede vender un item equipado" **no** son responsabilidades del DAO. Eso va en la capa de servicio.

---

## Diseño en capas

### Qué es una capa

Una **capa** es una **agrupación de clases con el mismo tipo de responsabilidad**. Por ejemplo, `PersonajeDAOH2` e `ItemDAOH2` hacen cosas distintas (tocan tablas distintas), pero tienen **la misma clase de responsabilidad**: persistir entidades. Las dos van en la **capa de datos**.

**¿Por qué dividir en capas?**
- **Divide y reinarás**: es más fácil resolver el problema por partes que todo junto.
- **Desacopla**: cada capa se puede cambiar sin tocar las otras.
- **Reutiliza**: una capa entera se puede usar en otro sistema.

### Arquitectura en 3 capas

Es la base de cualquier otra arquitectura (las más complejas subdividen estas tres):

```
┌──────────────────────────────────────────────┐
│ PRESENTACIÓN  (pantallas Swing, consola)     │  muestra datos y captura lo que hace el usuario
└──────────────────────┬───────────────────────┘
                       │ llama a
┌──────────────────────▼───────────────────────┐
│ SERVICIO / APLICACIÓN  (lógica de negocio)   │  procesa, valida, decide, coordina
└──────────────────────┬───────────────────────┘
                       │ llama a
┌──────────────────────▼───────────────────────┐
│ DATOS / PERSISTENCIA  (DAOs)                 │  guarda y recupera
└──────────────────────────────────────────────┘
```

1. **Presentación**: las pantallas. Muestran datos y toman lo que hace el usuario. **No tienen SQL ni lógica de negocio.**
2. **Servicio** (o aplicación): la **lógica de negocio**. Toma los datos, los procesa y decide: "para comprar este item, el personaje tiene que tener oro suficiente y lugar en la mochila". Le pide a la capa de datos que guarde o busque.
3. **Datos**: los DAOs. Saben guardar y recuperar, y nada más.

**Cada capa solo habla con la de abajo**, nunca se saltea una. La pantalla **nunca** llama a un DAO directamente. Así, la capa de servicio **aísla** a la presentación de la capa de datos: si cambiás algo en los DAOs, las pantallas ni se enteran.

```java
// Capa de servicio
public class PersonajeService {
    private PersonajeDAO dao;   // programado contra la interfaz

    public PersonajeService(PersonajeDAO dao) {   // le inyectan la implementacion
        this.dao = dao;
    }

    public void crearPersonaje(Personaje personaje) throws ServiceException {
        if (personaje.getHp() <= 0) {                        // regla de negocio: aca, no en el DAO
            throw new ServiceException("Un personaje nuevo necesita HP positivo");
        }
        try {
            dao.crear(personaje);
        } catch (DAOException e) {
            throw new ServiceException("No se pudo crear el personaje", e);   // traduzco, con causa
        }
    }
}
```

### El rol de las excepciones entre capas

Esto es lo que más pregunta la cátedra. **Cada capa tiene sus propias excepciones** y **traduce** las de la capa de abajo:

```
DAO:          catch (SQLException e)      → throw new DAOException("...", e)
Servicio:     catch (DAOException e)      → throw new ServiceException("...", e)
Presentación: catch (ServiceException e)  → muestra un mensaje al usuario (JOptionPane)
```

- La **capa de datos** atrapa `SQLException` y tira `DAOException`.
- La **capa de servicio** atrapa `DAOException` y tira `ServiceException`.
- La **capa de presentación**, que **es el punto de entrada** del usuario y no tiene a quién pasarle el problema, **atrapa y muestra una alerta**. Es **la única** que muestra cosas al usuario.

**Elegir bien el nombre de la excepción importa.** El apunte da un ejemplo: un DAO **no** debería tirar `ClaveDuplicadaException` ni `TransaccionException` hacia afuera. Son conceptos de **base de datos**, y la implementación con archivos no tiene "claves" ni "transacciones". Hacia afuera, el DAO tira algo que tenga sentido para **cualquier** forma de guardar (`DAOException`, o hijas como `EntidadDuplicadaException`, si te sirven).

> **"No corresponde, bajo ninguna circunstancia, que una excepción manejada en la capa de DAO muestre una alerta en la pantalla."** (Apunte de capas.)

### Cómo queda en paquetes

```
dnd/
├── entidades/      Personaje, Item...                    (el dominio)
├── dao/            PersonajeDAO, PersonajeDAOH2, DAOException
├── servicio/       PersonajeService, ServiceException
└── ui/             pantallas Swing
```

---

## La conexión como Singleton

Abrir conexiones a mano en cada DAO repite código. Una solución común (y la que usa el TP9 de referencia) es una clase que **administra la conexión** y es **Singleton**:

```java
public class ConexionDB {
    private static final String DRIVER = "org.h2.Driver";
    private static final String URL = "jdbc:h2:./datos/mazmorra";
    private static final String USUARIO = "sa";
    private static final String CLAVE = "";

    private static ConexionDB instancia;

    private ConexionDB() { }

    public static ConexionDB getInstance() {
        if (instancia == null) {
            instancia = new ConexionDB();
        }
        return instancia;
    }

    public Connection conectar() throws DAOException {
        try {
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USUARIO, CLAVE);
        } catch (ClassNotFoundException e) {
            throw new DAOException("No se encontro el driver de la base de datos", e);
        } catch (SQLException e) {
            throw new DAOException("No se pudo conectar a la base de datos", e);
        }
    }
}
```

Así, los datos de conexión están en **un solo lugar**. Para cambiar de base, se toca **una clase**.

### `ConexionDB` es la operadora: marca y te pasa la llamada

Siguiendo la [analogía del teléfono](#analogía-una-llamada-telefónica), `ConexionDB` es una **operadora**: marca y te pasa el tubo. Los 4 pasos se reparten así:
- **`ConexionDB.conectar()`** hace los pasos 1 y 2 (driver y conexión) y **devuelve** la `Connection` abierta.
- **Quien la usa** (un `main`, y después el DAO) hace los pasos 3 y 4: ejecuta el SQL y **cierra**.

> ⚠️ **Error típico**: copiar el ejemplo de "Los 4 pasos" entero adentro de `conectar()`, con el `close()` en el `finally`. Así la operadora marca, **corta**, y después te pasa el tubo: recibís una conexión **ya cerrada**. **Quien usa la conexión es quien la cierra.** Y el `CREATE TABLE` tampoco va en `conectar()`: eso ya es hablar, no marcar.

¿Por qué los `catch` de `conectar()` **tiran** una excepción en vez de quedar vacíos? Porque el método promete devolver una `Connection`. Si algo falla, no hay conexión que devolver, y Java no te deja terminar el método sin cumplir: o devolvés algo o tirás una excepción. Con el `catch` vacío **no compila** (*missing return statement*).

Para usarla, lo más cómodo es [try-with-resources](08-entrada-salida.md#try-with-resources-java-7), que cierra solo al terminar (aunque haya un error):

```java
try (Connection conexion = ConexionDB.getInstance().conectar()) {
    // paso 3: usás la conexion
}   // paso 4: Java llama a conexion.close() automáticamente
```

---

## La Actividad de la materia: librería de utilidades de base de datos

La consigna oficial (carpeta 09) dice:
- La mayoría de las operaciones contra la base tiran excepciones chequeadas (`SQLException`), así que el acceso a datos se llena de **try-catch-finally**.
- Hay que hacer **una librería que facilite el manejo de excepciones** en el acceso a datos: las clases y la **jerarquía de excepciones** que hagan falta.
- Como mínimo, tiene que manejar: **abrir y cerrar conexiones**, **manejar transacciones** y **ejecutar consultas**.
- **Evitar repetir código** en cada operación contra la base: "cualquiera sea la operación, siempre se deben realizar los mismos pasos".
- **No valerse exclusivamente de `RuntimeException`.** Tiene que haber excepciones chequeadas donde corresponda.
- La cátedra aclara que su motivación es **preparar el manejo de excepciones del TP final**.

> **Pista de diseño**: "siempre se deben realizar los mismos pasos" (conectar, empezar la transacción, ejecutar **algo**, confirmar o deshacer, cerrar)... y lo único que cambia es **el "algo"**. ¿Qué patrón del apunte 05 define **el esqueleto de un algoritmo** y deja **un paso** para completar? ¿Y cuál te deja **pasar un algoritmo** como objeto? Las dos opciones son válidas. En el Acto XII vas a elegir una y justificarla.

---

## Lo que te pueden preguntar en el final

- ¿Qué es JDBC? ¿Por qué está hecho casi todo con interfaces?
- ¿Qué es un driver JDBC? ¿Qué pasa en tu código si cambiás de motor?
- ¿Qué hace `Class.forName(...)`? ¿Qué excepción puede tirar y por qué?
- Diferencias entre `execute`, `executeUpdate` y `executeQuery`.
- ¿Cómo se recorre un `ResultSet`? ¿Dónde está el puntero al principio?
- ¿Por qué `PreparedStatement` en vez de `Statement`?
- ¿Qué es una transacción? ¿Qué hacen `commit` y `rollback`? ¿Qué es el autocommit?
- ¿Qué es un DAO? ¿Qué problema resuelve que JDBC no resuelve?
- ¿Por qué un DAO no devuelve un `ResultSet` ni tira `SQLException`?
- ¿Qué es una capa? Describí la arquitectura en 3 capas. ¿Qué va en cada una?
- ¿Cómo se manejan las excepciones entre capas? ¿Quién muestra el error al usuario?
- ¿Dónde va una regla de negocio? ¿Por qué no en el DAO ni en la pantalla?
- ¿Por qué tiene sentido que la conexión sea un Singleton?

---

## ⚠️ Ojo con el apunte

1. **`execute()`** no devuelve "si se pudo completar": devuelve `true` si el resultado es un `ResultSet` (ver arriba).
2. En el ejemplo del DAO, la interfaz declara `crearUsuario(...)`, pero después el código usa `dao.insertar(u)`, que no existe en esa interfaz. Y los métodos de la interfaz no tienen tipo de retorno (les falta el `void`). Es pseudocódigo.
3. El sitio de H2 es `h2database.com` (el apunte dice `h2databse.org`).
