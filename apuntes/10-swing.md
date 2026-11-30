# Swing: ventanas, componentes, layouts, menús, diálogos y JTable

> **De dónde sale esto**
> - Materia 10: *Introducción a Swing. Partes fundamentales. Contenedores y componentes*, *Los layout managers más comunes*, *Cómo construir barras de menú*, *Uso de diálogos*, *Actividad: llenar una grilla con contenido desde disco o base de datos*
> - JTable con TableModel: está en el videotutorial *Crear grillas Swing*. Acá va lo esencial, más la nota `Varios/Segunda parte/como agregar una jtable.txt` y el código de referencia de `TP10`.
>
> **Antes leé**: `09-jdbc-dao-capas.md` (la grilla se llena desde un DAO o un servicio).
> **Después leé**: `11-eventos-y-arquitectura-swing.md`. Acá los eventos aparecen apenas lo necesario. El tema completo está en ese apunte.
> Ejercicios: **Acto XIII** de la guía de D&D.

---

## AWT y Swing

Antes de Swing, cada librería gráfica (GTK, Qt...) dependía de una plataforma. Java empezó con **AWT** (*Abstract Window Toolkit*), que dibujaba usando los componentes **nativos** del sistema operativo. Eso traía problemas de memoria y **diferencias entre plataformas**, justo lo que Java quería evitar.

Desde Java 1.2 está **Swing**, que se construye **encima** de AWT pero dibuja sus componentes **en Java puro**. Por eso:
- Las clases de Swing están en **`javax.swing`** y empiezan con **J**: `JFrame`, `JButton`, `JLabel`, `JTable`.
- Todavía se usan algunas clases de AWT (**`java.awt`**): los layouts (`FlowLayout`, `BorderLayout`...), `Color`, los eventos (`java.awt.event`) y la raíz de la jerarquía, `java.awt.Component`.
- **No mezcles** componentes AWT viejos (`java.awt.Button`) con los de Swing (`javax.swing.JButton`). Usá siempre los que empiezan con J.

Una ventana Swing tiene los controles de la plataforma (maximizar, minimizar, cerrar, redimensionar) **sin escribir nada especial**: el mismo código anda en Windows, Mac y Linux.

---

## Componentes y contenedores

Los dos conceptos fundamentales:
- **Componente**: cualquier cosa gráfica. Un botón, un texto, una caja de texto, una grilla.
- **Contenedor**: un componente que **puede contener otros componentes**.

Y lo más importante: **un contenedor TAMBIÉN es un componente**. Entonces, puedo meter un contenedor dentro de otro contenedor, y así **anidar** todo lo que quiera.

```
java.awt.Component
  └── java.awt.Container                      (tiene add(Component c))
        ├── javax.swing.JComponent            (todos los componentes "livianos" de Swing)
        │     ├── JPanel, JScrollPane...      (contenedores livianos)
        │     ├── JButton, JLabel, JTextField, JTable...
        │     └── JMenuBar, JMenu, JMenuItem...
        └── java.awt.Window
              ├── JFrame, JDialog, JWindow    (contenedores de primer nivel)
```

Como `JButton` hereda de `Container`, técnicamente también es un contenedor. Lo que importa es la idea: **todo se arma anidando**.

El método clave de un contenedor es **`add(Component c)`** (y está **sobrecargado**: lo vas a ver en los layouts). Si un contenedor es un componente, y a un contenedor le puedo hacer `add(componente)`, entonces le puedo hacer `add(otroContenedor)`. Así se arman pantallas complejas: paneles dentro de paneles.

> Esto es el patrón **Composite**: un árbol de objetos donde un contenedor y un componente se tratan igual. La materia no lo nombra, pero es lo que está pasando.

**La idea de fondo es la reutilización.** Si todos tus formularios tienen los botones "Aceptar", "Cancelar" y "Volver", hacés **un componente `Botonera`** (un `JPanel` con esos tres botones) y lo agregás en todos los formularios. (Esto se desarrolla en el apunte 11.)

### Heavyweight contra lightweight

- **Componentes heavyweight** (pesados): atados a la plataforma. Son los de AWT, como `java.awt.Button`.
- **Componentes lightweight** (livianos): escritos completamente en Java, independientes de la plataforma. Son los de Swing, como `JButton`.

Los **contenedores de primer nivel** (*top-level*) son "heavyweight", porque heredan de AWT. Sirven para contener, **pero no para anidarse** dentro de otros. Son 4:

| Contenedor | Qué es |
|---|---|
| **`JFrame`** | **La ventana** de siempre: título, bordes para redimensionar, maximizar, minimizar, cerrar, un lugar reservado para la barra de menú y otro para los componentes. |
| `JDialog` | Un **diálogo**, modal o no (una ventana secundaria). |
| `JWindow` | Un `JFrame` **sin decoraciones** (sin barra de título ni botones). |
| `JApplet` | En desuso (applets para páginas web de los años 90). |

El **contenedor liviano por excelencia es `JPanel`**: es el que se usa para anidar y para armar componentes reutilizables. **El `JPanel` es tu unidad de trabajo.**

---

## Las partes de una ventana

Swing usa la terminología de las ventanas reales: un **marco** (*frame*), con **paneles** (*panels*), que tienen **paños** (*panes*).

```
┌─ JFrame ─────────────────────────────────┐
│ [barra de título, la pone la plataforma] │
├──────────────────────────────────────────┤
│ JMenuBar (lugar reservado, opcional)     │
├──────────────────────────────────────────┤
│ Content pane (el contenedor del JFrame)  │
│  ┌─ JPanel ──────────┐ ┌─ JPanel ──────┐ │
│  │ JLabel  JTextField│ │ JScrollPane   │ │
│  │ JButton           │ │  └─ JTable    │ │
│  └───────────────────┘ └───────────────┘ │
└──────────────────────────────────────────┘
```

- El `JFrame` **no se llena directamente**: los componentes van en su **content pane**, al que se accede con `frame.getContentPane()`. Por comodidad, `frame.add(x)` hace lo mismo que `frame.getContentPane().add(x)`.
- **`JScrollPane`** es un "paño" que le **agrega barras de desplazamiento** a lo que tiene adentro.

---

## Una ventana básica

```java
import javax.swing.*;
import java.awt.*;

public class Prueba {
    public static void main(String[] args) {
        JFrame frame = new JFrame("La Taberna del Dragon");          // 1. la ventana, con su titulo
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);         // 2. que hacer al cerrar

        JLabel etiqueta = new JLabel("Bienvenido, aventurero");       // 3. componentes
        JButton boton = new JButton("Entrar");

        frame.getContentPane().setLayout(new FlowLayout());           // 4. como se acomodan
        frame.getContentPane().add(etiqueta);                          // 5. agregarlos
        frame.getContentPane().add(boton);

        frame.pack();                                                  // 6. tamaño justo
        frame.setVisible(true);                                        // 7. mostrar (al FINAL)
    }
}
```

Línea por línea:
1. **`new JFrame("título")`**: crea la ventana. Todavía no se ve.
2. **`setDefaultCloseOperation(...)`**: qué pasa al cerrar la ventana (con la X).
   - `EXIT_ON_CLOSE`: **termina el programa**.
   - `HIDE_ON_CLOSE`: la esconde. Es el valor por defecto, y **el programa sigue corriendo** aunque no veas nada.
   - `DISPOSE_ON_CLOSE`: la cierra y libera sus recursos.
   - `DO_NOTHING_ON_CLOSE`: no hace nada (útil si querés preguntar "¿seguro que querés salir?").
3. Se crean los componentes.
4. Se le dice al contenedor **cómo acomodar** sus componentes: el **layout** (ver más abajo).
5. **`add(...)`**: se agregan los componentes.
6. **`pack()`**: **ajusta el tamaño de la ventana** al mínimo necesario para que se vea todo. Así **no dependés de medidas en píxeles**, que cambian según la pantalla y la resolución. La alternativa es `setSize(800, 600)`, en píxeles.
7. **`setVisible(true)`**: **muestra** la ventana. Va **al final**: si la mostrás y después agregás componentes, puede que no se dibujen hasta que redimensiones la ventana.

> **El hilo de Swing**: Swing no es seguro con threads. Lo correcto es crear y modificar la interfaz desde **el hilo de eventos de Swing** (el *Event Dispatch Thread*). Por eso vas a ver este patrón en código profesional:
> ```java
> public static void main(String[] args) {
>     SwingUtilities.invokeLater(() -> crearYMostrarVentana());
> }
> ```
> Los apuntes de la materia no lo usan. Lo vas a entender del todo con el apunte de threads.

---

## Componentes más usados

| Componente | Para | Métodos clave |
|---|---|---|
| `JLabel` | Mostrar un texto (o un ícono) | `setText()`, `getText()` |
| `JButton` | Un botón | `addActionListener(...)` |
| `JTextField` | Una línea de texto editable | `getText()`, `setText()` |
| `JPasswordField` | Contraseña (muestra asteriscos) | `getPassword()` (devuelve `char[]`) |
| `JTextArea` | Varias líneas de texto (ponela dentro de un `JScrollPane`) | `getText()`, `append()` |
| `JCheckBox` | Una casilla de sí/no | `isSelected()` |
| `JRadioButton` + `ButtonGroup` | Una opción entre varias (el grupo hace que solo una quede marcada) | `isSelected()` |
| `JComboBox<T>` | Lista desplegable | `addItem()`, `getSelectedItem()` |
| `JList<T>` | Lista visible | `getSelectedValue()` |
| `JTable` | Grilla de filas y columnas (ver abajo) | `getSelectedRow()` |

> Lo que tipea el usuario en un `JTextField` es **siempre un `String`**. Para un número: `Integer.parseInt(campo.getText())`, que puede tirar `NumberFormatException`. Ahí entra tu **librería de validación** (la Actividad de la carpeta 06).

---

## Layout managers: cómo se acomodan los componentes

Un **layout manager** es un objeto que decide **dónde y de qué tamaño** va cada componente dentro de un contenedor.

- Se aplican **sobre contenedores**: `panel.setLayout(new BorderLayout())`.
- **No usan medidas absolutas** (píxeles, centímetros). Así nos independizamos de la plataforma y la pantalla se adapta cuando la ventana cambia de tamaño.
- **Se combinan**: subdividís un contenedor en paneles y a cada panel le ponés el layout que le sirva.
- Tienen **comportamientos distintos**:
  - Algunos **estiran** los componentes para que ocupen todo el lugar disponible: `BorderLayout`, `GridLayout`.
  - Otros **respetan el tamaño** de cada componente: `FlowLayout`, `BoxLayout`.

> **Este es otro ejemplo del patrón Strategy**: el contenedor **delega** en su layout la forma de acomodar los componentes, y le podés cambiar el layout con `setLayout(...)`.

### FlowLayout: uno al lado del otro

Pone los componentes **uno a continuación del otro**, en el orden de los `add()`, como palabras en un renglón. Si no entran, pasan a la línea de abajo. **Respeta el tamaño** de cada componente. **Es el layout por defecto de `JPanel`.**

```java
JPanel panel = new JPanel(new FlowLayout());   // o new FlowLayout(FlowLayout.RIGHT), etc.
panel.add(new JButton("Hola"));
panel.add(new JButton("como"));
panel.add(new JButton("va?"));
// [Hola] [como] [va?]
```

### BorderLayout: los 5 puntos cardinales

Divide el contenedor en **5 zonas**: norte, sur, este, oeste y centro. **Es el layout por defecto del content pane de un `JFrame`.**

```
┌──────────── NORTH ────────────┐
├──────┬────────────────┬───────┤
│ WEST │     CENTER     │ EAST  │
├──────┴────────────────┴───────┤
└──────────── SOUTH ────────────┘
```

```java
JPanel panel = new JPanel(new BorderLayout());
panel.add(new JLabel("Titulo"), BorderLayout.NORTH);    // add SOBRECARGADO: componente + zona
panel.add(tablaConScroll, BorderLayout.CENTER);
panel.add(botonera, BorderLayout.SOUTH);
```

- Cada zona tiene **un solo componente**. Si agregás otro en la misma zona, **reemplaza** al anterior. (Para poner varios, metelos en un `JPanel` y agregá el panel.)
- **Estira** los componentes para ocupar toda la zona. El centro se queda con todo el espacio que sobre.
- **Truco del apunte**: si no querés que un botón se estire, ponelo en un `JPanel` auxiliar (que tiene `FlowLayout`) y agregá **el panel** a la zona.
- Es **ideal para la estructura general de una pantalla**: título arriba, contenido al centro y botones abajo.

### GridLayout: una grilla de celdas iguales

Divide el espacio en **filas × columnas** de **celdas del mismo tamaño**. Los componentes se agregan **de izquierda a derecha y de arriba hacia abajo**. Cada componente **se estira** para ocupar su celda.

```java
JPanel formulario = new JPanel(new GridLayout(3, 2));   // 3 filas, 2 columnas
formulario.add(new JLabel("Nombre:"));  formulario.add(campoNombre);
formulario.add(new JLabel("Clase:"));   formulario.add(comboClase);
formulario.add(new JLabel("Nivel:"));   formulario.add(campoNivel);
```

Es **perfecto para formularios** de etiqueta y campo.

### BoxLayout: en fila o en columna

Pone los componentes **en una sola fila** (`X_AXIS`) o **en una sola columna** (`Y_AXIS`), respetando sus tamaños. Según el apunte, es **el más flexible**: combinando cajas horizontales y verticales podés lograr cualquiera de los otros layouts.

```java
JPanel panel = new JPanel();
panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));   // ojo: el panel aparece DOS veces
panel.add(new JLabel("uno"));
panel.add(new JLabel("dos"));
```

Fijate la **"doble relación"**: el panel recibe el layout con `setLayout(...)`, y además el `BoxLayout` recibe el panel en su constructor.

### Combinar layouts

Una pantalla real **nunca** usa un solo layout. Se piensa como cajas dentro de cajas:

```java
JPanel pantalla = new JPanel(new BorderLayout());

JPanel formulario = new JPanel(new GridLayout(3, 2));       // los campos
// ...agregar etiquetas y campos...

JPanel botonera = new JPanel(new FlowLayout(FlowLayout.RIGHT)); // los botones, sin estirarse
botonera.add(new JButton("Guardar"));
botonera.add(new JButton("Cancelar"));

pantalla.add(new JLabel("Nuevo aventurero"), BorderLayout.NORTH);
pantalla.add(formulario, BorderLayout.CENTER);
pantalla.add(botonera, BorderLayout.SOUTH);
```

> Para ver cómo quedan los paneles mientras armás una pantalla, el apunte usa bordes de colores: `panel.setBorder(BorderFactory.createLineBorder(Color.RED));`.

> Existe `setLayout(null)` con `setBounds(x, y, ancho, alto)` (posiciones absolutas en píxeles). **Evitalo**: va en contra de todo lo anterior y se rompe en otras pantallas y resoluciones.

---

## Barras de menú

La barra de menú también sigue la lógica de componente y contenedor:

- **`JMenuBar`**: la barra. Va en el lugar reservado del `JFrame` con **`frame.setJMenuBar(barra)`** (no con `add`).
- **`JMenu`**: cada menú de la barra ("Archivo", "Personajes"...). Se agrega a la barra.
- **`JMenuItem`**: cada opción que se clickea. Se agrega a un `JMenu`.
- **Submenús**: como `JMenu` es un contenedor, podés agregar un `JMenu` dentro de otro `JMenu`.

```java
JMenuBar barra = new JMenuBar();

JMenu menuArchivo = new JMenu("Archivo");
JMenuItem itemGuardar = new JMenuItem("Guardar partida");
JMenuItem itemSalir = new JMenuItem("Salir");
menuArchivo.add(itemGuardar);
menuArchivo.addSeparator();                   // una linea divisoria
menuArchivo.add(itemSalir);

JMenu menuExportar = new JMenu("Exportar");   // submenu
menuExportar.add(new JMenuItem("A texto"));
menuArchivo.add(menuExportar);

barra.add(menuArchivo);
frame.setJMenuBar(barra);

itemSalir.addActionListener(e -> System.exit(0));   // un JMenuItem se escucha igual que un JButton
```

Si el `JFrame` no tiene barra de menú, ese espacio no se desperdicia: lo ocupan los componentes.

> Varios TPs piden como "adicional" **mnemónicos** y **atajos de teclado**:
> - `menuArchivo.setMnemonic(KeyEvent.VK_A)`: Alt+A abre el menú.
> - `itemGuardar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK))`: Ctrl+S.
>
> Y también que **el menú y el botón hagan lo mismo reutilizando el mismo evento**. Eso lo ves en el apunte 11.

---

## Diálogos con JOptionPane

Los **diálogos** sirven para mensajes o avisos rápidos al usuario. `JOptionPane` tiene **métodos estáticos** para los diálogos estándar, así que **no hace falta armar ningún contenedor** (funciona hasta desde un programa de consola).

### Mensajes

```java
JOptionPane.showMessageDialog(this, "No se pudo guardar el personaje", "Error", JOptionPane.ERROR_MESSAGE);
JOptionPane.showMessageDialog(this, "Personaje guardado", "Listo", JOptionPane.INFORMATION_MESSAGE);
JOptionPane.showMessageDialog(this, "El HP es muy bajo", "Atencion", JOptionPane.WARNING_MESSAGE);
JOptionPane.showMessageDialog(this, "...", "titulo", JOptionPane.QUESTION_MESSAGE);
JOptionPane.showMessageDialog(this, "...", "titulo", JOptionPane.PLAIN_MESSAGE);   // sin icono
```

Los parámetros son: **componente padre**, mensaje, título y tipo (que define el ícono).

### Confirmaciones

```java
int respuesta = JOptionPane.showConfirmDialog(this,
        "¿Seguro que queres borrar a Thorin?", "Confirmar", JOptionPane.YES_NO_OPTION);

if (respuesta == JOptionPane.YES_OPTION) {
    // borrar
}
```

Opciones de botones: `YES_NO_OPTION`, `YES_NO_CANCEL_OPTION` y `OK_CANCEL_OPTION`. El resultado se compara con `YES_OPTION`, `NO_OPTION`, `CANCEL_OPTION` u `OK_OPTION`. (Si el usuario cierra el diálogo con la X, devuelve `CLOSED_OPTION`.)

### Pedir un dato

```java
String nombre = JOptionPane.showInputDialog(this, "Nombre del aventurero:");   // null si cancela
```

(No está en el apunte, pero es muy útil.)

### El componente padre

**Todos** los métodos reciben primero el **componente padre**:
- Si pasás **tu panel o frame** (`this`), el diálogo es **modal**: aparece **centrado sobre tu ventana** y la bloquea hasta que el usuario responda.
- Si pasás **`null`**, el diálogo queda **"huérfano"**: aparece centrado en la pantalla y se puede **perder detrás** de tu ventana o de otras aplicaciones.

> **¿Dónde van los JOptionPane?** **Solo en la capa de presentación.** Es la que atrapa la `ServiceException` y le avisa al usuario. Un `JOptionPane` dentro de un DAO o un servicio **acopla** esas capas a Swing. Es uno de los errores que la cátedra más marca.

---

## JTable y TableModel: la grilla

### La idea: separar los datos de cómo se ven

Una `JTable` **no guarda los datos**: solo sabe **dibujar** una grilla. Los datos se los pide a un **`TableModel`**, un objeto que responde preguntas:

- ¿Cuántas filas hay? (`getRowCount()`)
- ¿Cuántas columnas? (`getColumnCount()`)
- ¿Cómo se llama la columna 2? (`getColumnName(2)`)
- ¿Qué va en la fila 3, columna 1? (`getValueAt(3, 1)`)

La tabla **le pregunta al modelo cada vez que se dibuja**. Esto separa el **modelo** (los datos) de la **vista** (cómo se ven): es la idea del patrón **MVC** (*Modelo-Vista-Controlador*), sobre el que está construido todo Swing.

### Armar tu propio TableModel

Se hereda de **`AbstractTableModel`**, que ya implementa casi todo. Te obliga a implementar 3 métodos (`getRowCount`, `getColumnCount` y `getValueAt`). Lo normal es sobreescribir también `getColumnName`, para que las columnas tengan nombre.

```java
import javax.swing.table.AbstractTableModel;

public class PersonajeTableModel extends AbstractTableModel {

    private static final String[] COLUMNAS = {"ID", "Nombre", "Clase", "HP"};

    private List<Personaje> personajes;   // los datos: una LISTA DE OBJETOS

    public PersonajeTableModel() {
        this.personajes = new ArrayList<>();
    }

    @Override
    public int getRowCount() {
        return personajes.size();          // una fila por personaje
    }

    @Override
    public int getColumnCount() {
        return COLUMNAS.length;
    }

    @Override
    public String getColumnName(int columna) {
        return COLUMNAS[columna];
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Personaje p = personajes.get(fila);
        switch (columna) {
            case 0: return p.getId();
            case 1: return p.getNombre();
            case 2: return p.getClase();
            case 3: return p.getHp();
            default: return null;
        }
    }

    // --- Metodos propios para cambiar los datos ---

    public void setPersonajes(List<Personaje> personajes) {
        this.personajes = personajes;
        fireTableDataChanged();                  // AVISO a la tabla que cambio todo
    }

    public void agregar(Personaje p) {
        personajes.add(p);
        int fila = personajes.size() - 1;
        fireTableRowsInserted(fila, fila);       // AVISO que se agrego una fila
    }

    public void limpiar() {
        personajes.clear();
        fireTableDataChanged();
    }

    public Personaje getPersonajeEn(int fila) {
        return personajes.get(fila);
    }
}
```

### Los `fire...`: avisarle a la tabla

**Si cambiás los datos del modelo y no avisás, la tabla no se entera y sigue mostrando lo viejo.** Los métodos `fire...` (heredados de `AbstractTableModel`) **disparan un evento** que le dice a la tabla "redibujate":

| Método | Cuándo |
|---|---|
| `fireTableDataChanged()` | Cambió todo (cargaste datos nuevos, limpiaste). |
| `fireTableRowsInserted(desde, hasta)` | Agregaste filas. |
| `fireTableRowsDeleted(desde, hasta)` | Sacaste filas. |
| `fireTableRowsUpdated(desde, hasta)` | Modificaste filas. |

(El apunte de eventos de la carpeta 11 usa justo `fireTableDataChanged()` como ejemplo de **evento de segundo plano**, uno que no dispara el usuario.)

### Poner la tabla en pantalla

```java
PersonajeTableModel modelo = new PersonajeTableModel();
JTable tabla = new JTable(modelo);           // la tabla, conectada a su modelo
JScrollPane scroll = new JScrollPane(tabla); // SIEMPRE dentro de un JScrollPane
panel.add(scroll, BorderLayout.CENTER);
```

> **Siempre dentro de un `JScrollPane`**: si agregás la `JTable` directo al panel, **no se ven los encabezados de las columnas** ni hay barra de desplazamiento. (Es lo que dice la nota `como agregar una jtable.txt`.)

Para saber qué fila eligió el usuario: **`tabla.getSelectedRow()`**, que devuelve **-1** si no hay ninguna seleccionada.

### La regla de oro: el modelo NO conoce de dónde vienen los datos

La Actividad de la materia lo dice explícitamente: **"no se debe acoplar el modelo a una solución específica de almacenamiento: la grilla debe ser independiente de si los datos vienen de una base de datos, de un archivo o de cualquier otra fuente"**.

Por eso, en el ejemplo de arriba, el `PersonajeTableModel` **recibe una `List<Personaje>`** y no sabe nada de DAOs. **Quien carga los datos es la pantalla**, a través de la **capa de servicio**:

```java
// En el panel (capa de presentacion)
try {
    List<Personaje> todos = personajeService.listarTodos();   // servicio -> DAO -> H2 o archivo
    modelo.setPersonajes(todos);
} catch (ServiceException e) {
    JOptionPane.showMessageDialog(this, "No se pudieron cargar los personajes", "Error", JOptionPane.ERROR_MESSAGE);
}
```

Si mañana cambiás el DAO de H2 por uno de archivos, **ni el modelo ni la tabla se enteran**.

---

## La Actividad de la materia: llenar una grilla

La consigna oficial (carpeta 10) pide combinar **DAO + JTable**:
- Tomar una entidad (puede ser una del TP) y hacer **una pantalla que muestre un listado** de esas entidades.
- Usar **al menos una capa DAO** (y si usás capa de servicio, mejor: "la pueden usar como base para el TP").
- Usar **JTable + TableModel**, sin acoplar el modelo al almacenamiento.
- La pantalla tiene que:
  - **Cargar los datos al mostrarse.**
  - Tener un **botón para agregar una fila** (los datos pueden ser autogenerados).
  - Tener un **botón para limpiar** la grilla.

Está integrada en el Acto XIII.

---

## Lo que te pueden preguntar en el final

- ¿Qué diferencia hay entre AWT y Swing?
- ¿Qué es un componente y qué es un contenedor? ¿Por qué un contenedor también es un componente? ¿Para qué sirve eso?
- Heavyweight contra lightweight. ¿Cuáles son los contenedores de primer nivel?
- ¿Para qué sirve `pack()`? ¿Por qué es mejor que poner el tamaño en píxeles? ¿Y `setDefaultCloseOperation`?
- ¿Qué es un layout manager? Describí `FlowLayout`, `BorderLayout`, `GridLayout` y `BoxLayout`. ¿Cuáles estiran los componentes?
- ¿Cómo armás una barra de menú? ¿Cómo hacés un submenú?
- ¿Qué tipos de diálogos tiene `JOptionPane`? ¿Qué diferencia hay entre pasarle `this` o `null` como padre?
- ¿Cómo funciona `JTable` con `TableModel`? ¿Qué hace `fireTableDataChanged()`?
- ¿Por qué el `TableModel` no debería conocer al DAO?
- ¿En qué capa van los `JOptionPane`?

---

## ⚠️ Ojo con el código de referencia

El `UsuarioTableModel` de `TP10` (carpeta 10) **llama al DAO desde adentro del modelo** (`new UsuarioDAO()` en el constructor, en `addRow` y en `removeRow`). Funciona, pero hace **justo lo que la Actividad pide no hacer**: acopla la grilla al almacenamiento. Usalo para ver la mecánica de `AbstractTableModel` y los `fire...`, **no** como modelo de diseño.
