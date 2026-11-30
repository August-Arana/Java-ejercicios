# Eventos en Swing, arquitectura de una aplicación y reutilización de pantallas

> **De dónde sale esto**
> - Materia 11 (la carpeta se llama "Hilos de ejecución", pero adentro es Swing): *Los eventos en Swing*, *Arquitectura básica de una aplicación Swing*, *Técnicas básicas para reutilización de código en aplicaciones Swing*
> - Referencia de código: `TP11` (carpeta 11).
>
> **Antes leé**: `10-swing.md` y `05-patrones-de-diseno.md` (acá reaparece Template Method).
> Ejercicios: **Acto XIV** de la guía de D&D.
>
> Estos tres apuntes son, en la práctica, **el esqueleto del TP final**: cómo se escuchan los botones, cómo se navega entre pantallas y cómo no repetir código en cada formulario.

---

## Eventos

En Swing, un **evento** es **un cambio en el estado de un objeto**. Describe qué cambió en el **objeto origen** (el que cambió).

- **Eventos de primer plano**: los provoca **el usuario** al interactuar con la interfaz (*GUI*, *Graphical User Interface*). Clics, teclas, elegir un ítem de una lista.
- **Eventos de segundo plano**: tienen **otro disparador**. Por ejemplo, el `fireTableDataChanged()` del `TableModel` dispara un evento que la `JTable` escucha. El apunte también cuenta a las **excepciones** como eventos de este tipo.

### Manejo de eventos: el Delegation Event Model

El **manejo de eventos** es el mecanismo que decide **cómo actuar** ante un evento. El código que reacciona se llama **manejador** (*event handler*).

Java usa el **Delegation Event Model** (modelo de delegación de eventos):
- Una **fuente** u **origen** (*source*), por ejemplo un botón, **genera** un evento.
- El evento se envía a uno o más **escuchadores** (*listeners*) que **se registraron** en esa fuente.
- Cada listener **procesa** el evento.

**Ventajas:**
- La lógica que **maneja** el evento queda **separada** de la lógica que **dibuja** la pantalla. El procesamiento **"se le delega"** a otro código.
- El evento **no se manda a todos** (*broadcast*): solo a los **interesados**, los que se registraron (*unicast* o *multicast*).

> Esto es el patrón **Observer**: un objeto (el botón) mantiene una lista de interesados y les avisa cuando pasa algo. La materia no lo nombra en este apunte, pero el TP de Postman lo menciona como pista ("hint: patrón observer").

### Por qué funciona: contratos

Para que **cualquier** clase pueda escuchar eventos, todas tienen que tener **los mismos métodos** para que el botón los llame. Esos métodos se llaman **callback methods** (métodos de "devolución de llamada"). ¿Cómo garantizamos que existan? Con **contratos**: **interfaces**. Cada tipo de listener es una interfaz.

### El flujo completo

**En tiempo de compilación** (lo que escribís):
1. Armar el contenedor y agregarle un componente.
2. **Registrar un listener** en ese componente (`boton.addActionListener(...)`).
3. **Implementar la interfaz** del listener, dándole cuerpo a sus callback methods.

**En tiempo de ejecución** (lo que pasa):
1. El usuario hace algo sobre el componente, y este **dispara** un evento.
2. Se crea un **objeto evento** (`ActionEvent`, `MouseEvent`...) con la información de lo que pasó.
3. El evento se **"rutea"** a todos los listeners registrados.
4. Se ejecuta el código de cada listener.

---

## ActionListener: el más usado

**`ActionListener`** escucha la **acción por defecto** de un componente: presionar un botón (con el mouse o la barra espaciadora), apretar Enter en un `JTextField`, elegir un `JMenuItem` o elegir una opción de un `JComboBox`. Es un listener **"de alto nivel"**: no te interesa *cómo* se activó el botón, solo *que* se activó.

Su contrato tiene **un solo método**:

```java
public interface ActionListener {
    void actionPerformed(ActionEvent e);   // "se realizo una accion"
}
```

El `ActionEvent` trae información:
- **`getSource()`**: **quién** disparó el evento (el componente origen).
- `getActionCommand()`: **qué** acción fue (por defecto, el texto del botón).
- `getWhen()`: **cuándo** pasó (un timestamp).

### Forma 1: el panel es el listener (listener "regular")

```java
public class PanelBasico extends JPanel implements ActionListener {   // el panel ES UN ActionListener

    private JTextField nombreTxt;      // como ATRIBUTOS: los necesito en actionPerformed
    private JButton saludarBtn;
    private JButton despedirBtn;

    public PanelBasico() {
        armar();
    }

    private void armar() {
        nombreTxt = new JTextField(15);
        saludarBtn = new JButton("Saludar");
        despedirBtn = new JButton("Despedir");
        add(nombreTxt);
        add(saludarBtn);
        add(despedirBtn);

        saludarBtn.addActionListener(this);    // REGISTRO: "this" escucha a este boton
        despedirBtn.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == saludarBtn) {           // ¿QUIEN fue? Comparo con == (IDENTIDAD)
            System.out.println("Hola, " + nombreTxt.getText());
        } else if (e.getSource() == despedirBtn) {
            System.out.println("Chau, " + nombreTxt.getText());
        }
    }
}
```

Detalles que el apunte remarca:
- **Sin el `addActionListener`, el botón no reacciona a nada**, aunque `actionPerformed` exista.
- Los componentes que intervienen en las acciones son **atributos**: forman parte del **estado interno** del panel, y `actionPerformed` los necesita.
- **`e.getSource() == saludarBtn` se compara con `==`**, a propósito. No me interesa si el origen es un botón *igual*: quiero saber si fue **ese** botón, **esa instancia**. Es **identidad** (apunte 00).
- Separar el armado en un método `armar()` es por claridad: el constructor no tiene por qué cargar con todo eso.
- No es obligatorio que el panel sea el listener: también podés hacer una clase aparte, `PanelBasicoListener implements ActionListener`, y registrar `new PanelBasicoListener()`.

### Forma 2: listener anónimo

```java
public class PanelAnonimo extends JPanel {     // ya NO implementa ActionListener

    private JTextField nombreTxt;
    private JButton saludarBtn;

    private void armar() {
        // ...
        saludarBtn.addActionListener(new ActionListener() {     // clase interna ANONIMA
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Hola, " + nombreTxt.getText());   // accede al atributo del panel
            }
        });
    }
}
```

Parece que se está instanciando una **interfaz** (`new ActionListener()`), y eso es imposible. En realidad se está creando **una instancia de una clase sin nombre que implementa `ActionListener`**, definida ahí mismo. Es la misma **clase interna anónima** que viste con el `Comparator`.

**Regular contra anónimo: son equivalentes**, es una decisión de estilo. Pero:
- Con el **regular**, el `actionPerformed` se llena de **if-else** para distinguir el origen. Si agregás o sacás botones, tocás esa cadena.
- Con el **anónimo**, **cada componente tiene su propio manejador**. Es más fácil de mantener.
- 💀 **Ojo con `this` dentro de la anónima**: `this` es **la instancia de la clase anónima**, no el panel. Los atributos del panel se pueden usar directamente por su nombre (como `nombreTxt` arriba). Si necesitás el panel en sí (por ejemplo, para un `JOptionPane`), es **`PanelAnonimo.this`**.

### Forma 3: lambda (Java 8+)

Como `ActionListener` tiene **un solo método abstracto** (es una "interfaz funcional"), se puede escribir con una **lambda**:

```java
saludarBtn.addActionListener(e -> System.out.println("Hola, " + nombreTxt.getText()));
saludarBtn.addActionListener(e -> guardar());   // muy comun: delegar a un metodo del panel
```

Es **exactamente lo mismo** que la anónima, más corto (es lo que usa el `TP11` de referencia). Los apuntes usan la anónima. **Sabé leer las dos.**

### Reutilizar el mismo evento en el menú y en el botón

Varios TPs piden como adicional que **el menú y el botón hagan lo mismo, reutilizando el mismo evento**. Como cualquier listener es un objeto, **registrás el mismo en los dos**:

```java
ActionListener accionGuardar = e -> guardarPartida();
botonGuardar.addActionListener(accionGuardar);
itemMenuGuardar.addActionListener(accionGuardar);   // misma logica, cero duplicacion
```

---

## Otros listeners y los Adapters

`ActionListener` es el más general. Para eventos más finos, hay otros, con **más métodos**:

```java
public interface MouseListener {
    void mouseClicked(MouseEvent e);    // apreto y suelto
    void mousePressed(MouseEvent e);    // apreto (sin soltar)
    void mouseReleased(MouseEvent e);   // suelto
    void mouseEntered(MouseEvent e);    // el mouse "entra" al componente (para resaltarlo)
    void mouseExited(MouseEvent e);     // el mouse "sale"
}
```

Otros: `KeyListener` (teclas), `WindowListener` (cerrar, minimizar o maximizar la ventana), `ListSelectionListener` (cambia la selección en una `JList` o `JTable`), `FocusListener`...

**El problema**: si solo me interesa `mouseEntered`, igual tengo que implementar **los 5 métodos**, porque es una interfaz. Y van a quedar 4 vacíos.

**La solución: las clases Adapter.** `MouseAdapter`, `WindowAdapter` y `KeyAdapter` son **clases abstractas que implementan la interfaz con todos los métodos vacíos**. Vos **heredás** y **sobreescribís solo el que te interesa**:

```java
boton.addMouseListener(new MouseAdapter() {     // anonima que HEREDA de MouseAdapter
    @Override
    public void mouseEntered(MouseEvent e) {
        boton.setBackground(Color.YELLOW);       // solo este, los otros 4 quedan vacios en el padre
    }
});

frame.addWindowListener(new WindowAdapter() {
    @Override
    public void windowClosing(WindowEvent e) {
        // preguntar "¿seguro que queres salir?"
    }
});
```

> El apunte lo deja "como tarea para el lector". Es exactamente lo que dicen tus notas sobre las **clases abstractas que implementan una interfaz**: pueden dejar implementaciones por defecto para que las hijas pisen solo lo que necesitan.

---

## Arquitectura de una aplicación Swing: el controlador de pantallas

### El problema

Una aplicación real tiene **muchas pantallas** que **navegan entre sí** y **se pasan datos**: del listado de personajes vas al formulario de alta, después volvés al listado, del listado vas a editar uno (llevando sus datos), y así.

Si **cada pantalla conoce a las otras** (tiene una referencia a cada pantalla a la que puede ir y de la que puede volver), se arma una **red de relaciones** que **crece exponencialmente** con cada pantalla nueva. **Quitar** una pantalla es una pesadilla, porque hay varias que dependen de ella. **Acoplamiento máximo.**

```
 Listado ◀──▶ Alta           Cada flecha es una referencia.
    ▲  ╲     ╱  ▲            Con 10 pantallas es un desastre.
    │   ╲   ╱   │
    ▼    ╲ ╱    ▼
 Edicion ◀──▶ Detalle
```

### La solución: centralizar en un controlador

**Las pantallas no se hablan entre sí.** Todas se comunican **con y a través de** un único objeto: el **controlador** (también se lo llama *manager*, *manejador* o *handler*: el nombre cambia, la idea es la misma).

```
          ┌──────────────┐
          │ PanelManager │   conoce a TODAS las pantallas
          └──────┬───────┘
     ┌───────────┼───────────┐
     ▼           ▼           ▼
  Listado      Alta       Edicion      cada pantalla conoce SOLO al manager
```

- El manager **tiene una referencia a cada pantalla**.
- Cada pantalla **tiene una referencia solo al manager**.
- Agregar, quitar o modificar pantallas **solo requiere cambios en el manager**: las pantallas no se enteran.

El flujo, por ejemplo, para dar de alta un personaje:
1. En la pantalla de listado, el usuario hace clic en "Alta". El listener le pide **al manager**: `manager.mostrarPanelFormulario()`.
2. El manager muestra la pantalla de alta.
3. El usuario completa los datos y guarda. Si salió bien, el listener le pide **al manager**: `manager.mostrarPanelLista()`.
4. El manager muestra el listado.

**Las pantallas nunca se conocieron entre sí.**

> Esto es el patrón **Mediator**: un objeto que centraliza la comunicación entre otros para que no se acoplen entre sí. La materia no lo nombra, pero es esto.

### Una sola ventana que cambia de contenido

El enfoque del apunte es **una sola ventana (`JFrame`) cuyo contenido se reemplaza**: cada "pantalla" es un **`JPanel`**, y el manager pone uno u otro en el content pane. Es el enfoque más popular hoy, porque reduce la complejidad para el usuario. (La alternativa es **MDI**, con muchas ventanas flotando, como los programas viejos de edición de imágenes. Es válida, pero está pasada de moda.)

### El código

```java
public class PanelManager {
    private JFrame frame;
    private PanelLista panelLista;
    private PanelFormulario panelFormulario;

    public void armarManager() {
        frame = new JFrame("La Taberna");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);

        panelLista = new PanelLista(this);            // le paso ESTE manager a cada pantalla
        panelFormulario = new PanelFormulario(this);
    }

    public void showFrame() {
        frame.setVisible(true);
    }

    public void mostrarPanelLista() {
        frame.getContentPane().removeAll();           // 1. saco lo que haya
        frame.getContentPane().add(panelLista);       // 2. pongo la pantalla nueva
        frame.getContentPane().validate();            // 3. recalculo posiciones
        frame.getContentPane().repaint();             // 4. redibujo
    }

    public void mostrarPanelFormulario() {
        frame.getContentPane().removeAll();
        frame.getContentPane().add(panelFormulario);
        frame.getContentPane().validate();
        frame.getContentPane().repaint();
    }

    public void salir() {
        int respuesta = JOptionPane.showConfirmDialog(frame, "¿Seguro?", "Salir", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
```

```java
public class PanelLista extends JPanel {
    private PanelManager manager;      // la UNICA referencia a "otra pantalla" es el manager
    private JButton crearBtn;

    public PanelLista(PanelManager manager) {
        this.manager = manager;
        armar();
    }

    private void armar() {
        setLayout(new BorderLayout());
        add(new JLabel("Aca va la JTable"), BorderLayout.CENTER);
        crearBtn = new JButton("Crear nuevo");
        add(crearBtn, BorderLayout.SOUTH);
        crearBtn.addActionListener(e -> manager.mostrarPanelFormulario());   // le pide AL MANAGER
    }
}
```

```java
public class ClasePrincipal {
    public static void main(String[] args) {
        PanelManager manager = new PanelManager();
        manager.armarManager();
        manager.mostrarPanelLista();     // la primera pantalla (podria ser un login)
        manager.showFrame();             // incluso mostrar la ventana pasa por el manager
    }
}
```

### Reemplazar el contenido: remove, add, validate y repaint

- **`removeAll()`**: saca **todos** los componentes del contenedor. (También existe `remove(componente)`, que saca **ese** componente: hace falta **la referencia exacta**, otra vez identidad.)
- **`add(...)`**: agrega la pantalla nueva.
- **`validate()`**: hace que el contenedor **recalcule la posición** de cada componente (que el layout vuelva a acomodar todo). Hoy se suele usar `revalidate()`, que hace lo mismo para componentes Swing.
- **`repaint()`**: **redibuja** los componentes.

**Si te olvidás `validate()` y `repaint()`**, la pantalla se limpia y **no aparece nada**, hasta que redimensionás o minimizás la ventana (porque esos eventos de ventana sí los llaman). Con contenedores anidados queda basura visual. **Cada vez que cambies el contenido de un contenedor ya visible: `validate()` y `repaint()`.**

### Pasar datos entre pantallas

El manager es una clase como cualquier otra, así que sus métodos **pueden recibir parámetros**:

```java
// En el manager
public void mostrarPanelEdicion(Personaje personaje) {
    panelFormulario.cargar(personaje);              // le paso los datos a la pantalla
    frame.getContentPane().removeAll();
    frame.getContentPane().add(panelFormulario);
    frame.getContentPane().validate();
    frame.getContentPane().repaint();
}

// En el listado, boton "Editar"
editarBtn.addActionListener(e -> {
    int fila = tabla.getSelectedRow();
    if (fila == -1) {
        JOptionPane.showMessageDialog(this, "Elegi un personaje primero");
        return;
    }
    manager.mostrarPanelEdicion(modelo.getPersonajeEn(fila));
});
```

**Toda la navegación y el pasaje de datos van a través del manager.** Siempre.

---

## Reutilización de código en pantallas

### Pensar antes de codear: wireframing

La cátedra insiste: **antes de escribir código, dibujá la pantalla** (en papel o en Paint), marcando con colores **cada panel, su layout y quién escucha los eventos de quién**. Se llama **wireframing**, y existen herramientas para eso (Balsamiq, por ejemplo). Parece mucho trabajo, pero **ahorra dolores de cabeza**.

### Identificar lo que se repite

En una aplicación con muchos formularios (alta de personaje, alta de item, alta de misión), **todos son iguales en estructura**:
- Un **título**.
- Un **panel de campos** (etiquetas y cajas de texto) que **cambia** de pantalla a pantalla.
- Una **botonera** con "Aceptar", "Cancelar" y "Volver", que **siempre es la misma**.

Si cada formulario se arma desde cero, repetís los mismos `setLayout(...)`, los mismos `add(...)` y los mismos `addActionListener(...)`. La idea: **armar el panel una sola vez y cambiar solo lo que es distinto** (los campos y **qué hace** "Aceptar").

### La técnica del apunte

**1. Una botonera reutilizable** (un componente común y corriente):

```java
public class BotoneraPanel extends JPanel {
    private JButton okBtn = new JButton("Aceptar");
    private JButton cancelBtn = new JButton("Cancelar");
    private JButton volverBtn = new JButton("Volver");

    public BotoneraPanel(PanelManager manager) {
        setLayout(new FlowLayout());
        add(okBtn);
        add(cancelBtn);
        add(volverBtn);
        volverBtn.addActionListener(e -> manager.mostrarInicio());  // el UNICO con accion por defecto
    }

    public JButton getOkBtn() { return okBtn; }
    public JButton getCancelBtn() { return cancelBtn; }
}
```

"Aceptar" y "Cancelar" quedan **a propósito sin listener**: lo que hacen **cambia de pantalla a pantalla**.

**2. Un panel de campos genérico, abstracto:**

```java
public abstract class CamposPanel extends JPanel {
    protected PanelManager panelManager;

    public CamposPanel(PanelManager panelManager) {
        this.panelManager = panelManager;
        armarFormulario();
    }

    public abstract void armarFormulario();   // cada hija dice QUE campos tiene
}

public class CamposPersonajePanel extends CamposPanel {
    private JTextField nombreTxt;
    private JTextField hpTxt;

    public CamposPersonajePanel(PanelManager manager) {
        super(manager);
    }

    @Override
    public void armarFormulario() {
        setLayout(new GridLayout(2, 2));
        nombreTxt = new JTextField();
        hpTxt = new JTextField();
        add(new JLabel("Nombre:"));  add(nombreTxt);
        add(new JLabel("HP:"));      add(hpTxt);
    }

    public JTextField getNombreTxt() { return nombreTxt; }
    public JTextField getHpTxt() { return hpTxt; }
}
```

**3. Una pantalla de alta genérica, abstracta**, que arma todo y registra los eventos:

```java
public abstract class AbstractPantallaAltaPanel extends JPanel {
    protected PanelManager panelManager;
    protected CamposPanel camposPanel;       // CUALQUIER hija de CamposPanel (polimorfismo)
    protected BotoneraPanel botoneraPanel;

    public AbstractPantallaAltaPanel(PanelManager panelManager) {
        this.panelManager = panelManager;
        setCamposPanel();                    // la hija decide QUE campos
        botoneraPanel = new BotoneraPanel(panelManager);
        armarPantallaPanel();                // el armado es SIEMPRE el mismo
    }

    private void armarPantallaPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(camposPanel);
        add(botoneraPanel);
        botoneraPanel.getOkBtn().addActionListener(e -> ejecutarAccionOk());
        botoneraPanel.getCancelBtn().addActionListener(e -> ejecutarAccionCancel());
    }

    // Los "huecos" que completa cada hija:
    public abstract void setCamposPanel();
    public abstract void ejecutarAccionOk();
    public abstract void ejecutarAccionCancel();
}
```

**4. Cada pantalla concreta solo completa los huecos:**

```java
public class PantallaAltaPersonajePanel extends AbstractPantallaAltaPanel {

    public PantallaAltaPersonajePanel(PanelManager manager) {
        super(manager);                  // NO arma nada: ya lo hizo el padre
    }

    @Override
    public void setCamposPanel() {
        this.camposPanel = new CamposPersonajePanel(panelManager);
    }

    @Override
    public void ejecutarAccionOk() {
        // tomar los datos de los campos y mandarlos al SERVICIO, atrapar ServiceException...
    }

    @Override
    public void ejecutarAccionCancel() {
        panelManager.mostrarPanelLista();
    }
}
```

**Fijate lo que no se escribe en la pantalla concreta**: ni el armado de los botones, ni el layout general, ni el registro de los listeners. Con cada pantalla que agregás, la ventaja es mayor.

> **¿Te suena?** `AbstractPantallaAltaPanel` define **el esqueleto** (armar los campos, armar la botonera, conectar los eventos) y deja **algunos pasos abstractos** para las hijas. **Es el patrón Template Method** del apunte 05. Y `camposPanel` es una referencia a la clase abstracta que acepta cualquier hija: **polimorfismo**.

### 💀 Cuidado: llamar métodos abstractos desde el constructor del padre

En el constructor de `AbstractPantallaAltaPanel`, `setCamposPanel()` es un método **de la hija**, y se ejecuta **antes** de que termine de construirse la hija. Si la hija usa en ese método **atributos propios** inicializados en su constructor o en su declaración, todavía van a estar en `null` (el constructor del padre corre **primero**: repasá el orden de los constructores en tus notas). En el ejemplo funciona porque solo usa `panelManager`, que lo asigna el padre antes de llamarlo.

### Otras formas

El apunte aclara que **no es la única forma ni la mejor**: es un ejemplo. Otra opción sería una **botonera abstracta** con hijas que sepan qué guardar (usando un `PersonajeService`, un `ItemService`...), con un controlador que decida qué servicio usar. **Siempre hay que apuntar a componentes reutilizables.** Cómo lograrlo depende de la experiencia, del negocio y del problema.

---

## Cómo encaja todo (la forma del TP)

```
 main
  └── PanelManager (controlador / mediator)
        ├── JFrame (una sola ventana)
        └── pantallas (JPanel), cada una con referencia al manager
              ├── PanelListaPersonajes: JTable + PersonajeTableModel
              └── PantallaAltaPersonajePanel extends AbstractPantallaAltaPanel
                    ├── CamposPersonajePanel extends CamposPanel
                    └── BotoneraPanel (reutilizada)
                           │ listener -> ejecutarAccionOk()
                           ▼
              PersonajeService (capa de servicio: reglas de negocio)
                           ▼
              PersonajeDAO (interfaz) -> PersonajeDAOH2 (capa de datos)
                           ▼
                          H2
```

Las excepciones suben así: `SQLException` → `DAOException` → `ServiceException`, y se atrapan en `ejecutarAccionOk()`, que muestra un `JOptionPane`.

---

## Lo que te pueden preguntar en el final

- ¿Qué es un evento? ¿Primer plano contra segundo plano?
- Explicá el Delegation Event Model. ¿Qué ventajas tiene?
- ¿Qué es un listener? ¿Qué es un callback method? ¿Por qué los listeners son interfaces?
- ¿Qué pasos se hacen en compilación y qué pasa en ejecución cuando se hace clic en un botón?
- ¿Qué información trae un `ActionEvent`? ¿Por qué se compara `getSource()` con `==`?
- Listener regular contra anónimo: diferencias, ventajas y el problema del `this`.
- ¿Qué es una clase Adapter? ¿Por qué existe? ¿Qué tiene que ver con las clases abstractas?
- ¿Qué problema resuelve el controlador de pantallas? ¿Cómo se relacionan las pantallas con él?
- ¿Para qué sirven `validate()` y `repaint()`? ¿Qué pasa si no los llamás?
- ¿Cómo pasás datos de una pantalla a otra?
- ¿Cómo reutilizás código entre formularios? ¿Qué patrón aparece?
- ¿Qué es wireframing?

---

## ⚠️ Ojo con el código de los apuntes (tiene bugs)

1. **Listeners registrados dos veces** (apunte de reutilización): `AbstractPantallaAltaPanel` llama a `armarPantallaPanel()` en su constructor, y `PantallaAltaUsuarioPanel` lo **vuelve a llamar** en el suyo. Resultado: los paneles se agregan de nuevo y **cada botón queda con dos listeners**, así que "Aceptar" **guarda dos veces**. En la versión de este apunte, `armarPantallaPanel()` es `private` y solo lo llama el padre. (Lo vas a reproducir en el Acto XIV.)
2. **`CamposPanel`**: el constructor recibe el parámetro `manager` pero hace `this.panelManager = panelManager;`, o sea, **asigna el atributo a sí mismo** y queda en `null`. Es el error de "parámetro con otro nombre" que ya viste en el Acto VI.
3. **`llenarDatos`** carga el nombre y el DNI los dos en `getApellidoTxt()`.
4. **`mostrarPantallaAltaUsuarioPanel(Usuario u)`** recibe el usuario pero **no lo usa**.
5. En el `mostrarSalir()` del apunte de arquitectura, `showConfirmDialog` sin tipo de opciones muestra Sí/No/Cancelar, y el código compara con `OK_OPTION`. Funciona de casualidad, porque `OK_OPTION` y `YES_OPTION` valen lo mismo (0). Lo correcto es comparar con `YES_OPTION`.
6. El apunte de eventos menciona un componente "`JImage`". **No existe en Swing**: las imágenes se muestran con un `JLabel` y un `ImageIcon`.
7. El `Controlador` de referencia de `TP11` **hereda de `JFrame`** y llama dos veces a `setVisible(true)`. El enfoque del apunte (el manager **tiene un** `JFrame`) es **composición** y es preferible.
