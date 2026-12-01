# Ruta express: Final de Laboratorio I

Esta es la versión comprimida de la guía, para cuando no hay tiempo de hacer los 71 ejercicios. La guía completa ([`Ejercicios D&D - Final Labo 1.md`](Ejercicios%20D&D%20-%20Final%20Labo%201.md)) sigue ahí, por si te sobra tiempo o para después del final.

**Del 33 al 71 quedan 39 ejercicios. Acá se reducen a 9 misiones de código y unas 30 preguntas para entender.**

## La idea

Cada tema cae en una de estas tres categorías:

| | Qué hacés | Cuánto tiempo |
|---|---|---|
| 🔨 **Hacer** | Código, **lo más chico que funcione**. Varios ejercicios de la guía se juntan en una sola misión. | 40-60 min |
| 📖 **Entender** | Leés la sección del apunte y respondés la pregunta en 2 o 3 líneas (en voz alta o en un comentario). Sin código. | 5-10 min cada una |
| ❌ **Saltear** | No entra en el final o tu TP ya lo cubre. | 0 |

Hay dos reglas que te ahorran la mitad del tiempo:

1. **🎯 Si tu TP ya tiene esa pieza, no la construyas de nuevo: auditala.** Las misiones 4 a 8 se pueden resolver abriendo el código de tu TP y chequeando la lista. Si tu TP cumple, la misión está hecha.
2. **Si tenés que construirla, hacela directamente en tu TP**, no con `Personaje`. Así el tiempo cuenta dos veces.

## Reparto del tiempo

Labo II te pide entre 2,5 y 3,5 horas por día. A Labo I dale **entre 1 y 1,5 horas por día**, idealmente a la misma hora siempre (por ejemplo, primero Labo II, que es más de memoria y práctica, y después Labo I).

| Día | Fecha | Misión | Tiempo aprox. |
|---|---|---|---|
| 1 | mar 1/12 | M1: Patrones | 1 h |
| 2 | mié 2/12 | M2: Colecciones | 1 h 15 |
| 3 | jue 3/12 | M3: Validador 🎯 + preguntas de E/S | 1 h |
| 4 | vie 4/12 | M4: JDBC + DAO 🎯 | 1 h 30 |
| 5 | sáb 5/12 | M5: Capas y servicio 🎯 | 1 h |
| 6 | dom 6/12 | ☕ Colchón (o lo que haya quedado atrasado) | |
| 7 | lun 7/12 | M6: La ficha en Swing 🎯 | 1 h 15 |
| 8 | mar 8/12 | M7: La tabla 🎯 | 1 h |
| 9 | mié 9/12 | M8: Pantallas + CRUD (checklist del TP) 🎯 | 1 h 30 |
| 10 | jue 10/12 | M9: Threads (mínimo) | 45 min |
| 11 | vie 11/12 | 🐉 Defensa oral, primera pasada | 1 h |
| 12 | sáb 12/12 | ☕ Colchón + 🐉 defensa, segunda pasada | 1 h |

Si se te atrasa un día, **no lo recuperes duplicando**: pasá a la misión siguiente y dejá la atrasada para el día colchón. Lo que nunca se saltea es la defensa oral.

---

## M1 · Patrones (guía: 33 a 36)
📖 [`apuntes/05-patrones-de-diseno.md`](apuntes/05-patrones-de-diseno.md)

🔨 **Hacer**
- **Terminá el 33** (ya lo tenés casi): `MisionDelGremio` con `public final String emprender()`, `cumplirObjetivo()` y `regresar()` abstractos, y un `main` que emprenda las dos misiones.
- **Singleton (35) en 10 líneas**: `DungeonMaster` con constructor privado, `getInstance()` lazy y un `println` en el constructor. Pedilo dos veces e imprimí `a == b`. Te sirve directo para `ConexionDB` en la M4.

📖 **Entender**
1. ¿Por qué `emprender()` es `final` y por qué algunos pasos son `abstract`? → [Template Method](apuntes/05-patrones-de-diseno.md#template-method)
2. **State (34, sin código)**: `FormaDeAtacar` y un `EstadoPicaro` tendrían el mismo UML. ¿Por qué uno es Strategy y el otro State? → [Strategy contra State](apuntes/05-patrones-de-diseno.md#strategy-contra-state-iguales-en-forma-distintos-en-intención)
3. ¿Por qué el constructor del Singleton es privado y `getInstance()` es `static`? ¿Por qué no alcanza con un `public static`? → [¿Por qué no `public static`?](apuntes/05-patrones-de-diseno.md#por-qué-no-una-variable-public-static)
4. **Detective (36)**: qué patrón aplicarías a: (a) cada arma calcula el daño distinto y se cambia en pleno combate; (b) una puerta abierta, cerrada, con llave o rota; (c) un único generador de ids. Y lo importante: **¿qué patrones hay en tu TP?**

❌ Saltear: la versión ingenua del pícaro, las 1000 tiradas, lazy contra eager.

---

## M2 · Colecciones (guía: 37 a 42)
📖 [`apuntes/07-colecciones.md`](apuntes/07-colecciones.md)

🔨 **Hacer**: **un solo `Main`** que junta los ejercicios 37, 38, 39 y 41:
1. `List<Personaje> grupo = new ArrayList<>()` con 4 personajes. Cambiá a `LinkedList` tocando una sola palabra.
2. `Map<String, Monstruo> bestiario`: `put` dos veces con `"Goblin"` (🎲 predecí `size()`), y recorrelo con `keySet()`.
3. 💀 Sacá los muertos de una `List<Monstruo>` con for-each y `remove` (mirá la excepción). Después, bien, con `Iterator`.
4. `Personaje implements Comparable<Personaje>` (por nivel) + `Collections.sort(grupo)`, y después ordená por HP con un `Comparator` como **clase anónima** (es la misma forma que los listeners de Swing).

📖 **Entender**
1. ¿Por qué `List<X> l = new ArrayList<>()` y no `ArrayList<X> l`? → [Programar contra la interfaz](apuntes/07-colecciones.md#programar-contra-la-interfaz)
2. ¿Cuándo `List`, cuándo `Set` y cuándo `Map`? ¿`Map` es una `Collection`? → [¿Cuál uso?](apuntes/07-colecciones.md#cuál-uso)
3. ¿Por qué falla el for-each al borrar y el `Iterator` no? → [No modifiques mientras recorrés](apuntes/07-colecciones.md#-no-modifiques-la-colección-mientras-la-recorrés-con-for-each)
4. **Genéricos (40)**: ¿qué significa `<T extends Combatiente>`? ¿Por qué una `List<Guerrero>` no es una `List<Personaje>`? → [Tipos acotados](apuntes/07-colecciones.md#tipos-acotados-t-extends-algo) · [List&lt;Agua&gt; no es List&lt;Bebible&gt;](apuntes/07-colecciones.md#-una-listagua-no-es-una-listbebible)
5. `Comparable` contra `Comparator`: ¿qué devuelve `compareTo`? → [Comparable](apuntes/07-colecciones.md#comparable-el-orden-natural) · [Comparator](apuntes/07-colecciones.md#comparator-un-criterio-externo)
6. **Búsqueda (42)**: ¿qué requisito tiene la búsqueda binaria y por qué es O(log n)? → [Búsqueda binaria](apuntes/07-colecciones.md#búsqueda-binaria-olog-n)

❌ Saltear: wrappers y caché de `Integer`, `Grupo<T>` en código, type erasure, burbuja e inserción en código, estabilidad.

---

## M3 · Validador 🎯 + E/S (guía: 43 a 48)
📖 [`apuntes/08-entrada-salida.md`](apuntes/08-entrada-salida.md)

🔨 **Hacer** (46): **si tu TP ya valida los formularios, auditalo y saltá al 📖.** Si no:
- Una clase `Validador` con `validarTextoNoVacio`, `validarRango` y `convertirAEntero` (que traduce la `NumberFormatException`), cada uno recibiendo el nombre del campo.
- `ValidacionException` (chequeada) y **una** hija, por ejemplo `CampoVacioException`. Con eso alcanza.
- Hacelo con los campos de **tu TP**. → [Consigna](apuntes/08-entrada-salida.md#la-otra-actividad-que-entra-en-este-acto-librería-de-validación-carpeta-06)

📖 **Entender**
1. ¿Tus excepciones de validación son chequeadas o no chequeadas? Justificalo con los formularios del TP.
2. ¿Por qué hay que cerrar los flujos y por qué el cierre va en el `finally` (o en un try-with-resources)? → [Abrir, usar y cerrar](apuntes/08-entrada-salida.md#abrir-usar-y-cerrar)
3. Flujo binario contra flujo de texto. ¿Por qué `read()` devuelve `int`? → [Recetas básicas](apuntes/08-entrada-salida.md#recetas-básicas)
4. `System.in`, `System.out` y `System.err`. → [Consola](apuntes/08-entrada-salida.md#entrada-y-salida-por-consola)
5. ¿Qué hace falta para serializar un objeto y qué significa `transient`? → [Serialización](apuntes/08-entrada-salida.md#serialización-guardar-objetos-enteros)
6. ¿Para qué sirve `seek()` en un `RandomAccessFile` y por qué los registros tienen tamaño fijo? → [RandomAccessFile](apuntes/08-entrada-salida.md#randomaccessfile-archivos-de-acceso-aleatorio)

❌ Saltear: la crónica en archivo (43), el menú de consola (44), la librería de archivos (45), guardar la partida (47) y el registro de héroes (48) en código.

---

## M4 · JDBC + DAO 🎯 (guía: 49 a 50)
📖 [`apuntes/09-jdbc-dao-capas.md`](apuntes/09-jdbc-dao-capas.md)

🔨 **Hacer** con **una entidad de tu TP** (o auditá la de tu TP con esta lista):
- [ ] `ConexionDB` como Singleton (lo de la M1).
- [ ] Una interfaz `XxxDAO` con el CRUD: `crear`, `actualizar`, `borrar(id)`, `buscar(id)` y `listar()`.
- [ ] La implementación con **`PreparedStatement`**, que reconstruye los objetos recorriendo el `ResultSet`.
- [ ] `DAOException` chequeada, que envuelve la `SQLException` **con la causa**.
- [ ] Los recursos se cierran en el `finally` (o con try-with-resources).
- [ ] El DAO nunca devuelve un `ResultSet` ni tira `SQLException` hacia afuera.

📖 **Entender**
1. Los 4 pasos para hablar con la base. ¿Por qué `PreparedStatement` y no `Statement`? (inyección SQL) → [Los 4 pasos](apuntes/09-jdbc-dao-capas.md#los-4-pasos-de-siempre) · [PreparedStatement](apuntes/09-jdbc-dao-capas.md#preparedstatement-la-forma-correcta-de-pasar-datos)
2. ¿Qué problema resuelve el DAO? → [El patrón DAO](apuntes/09-jdbc-dao-capas.md#el-patrón-dao-data-access-object)
3. **Transacciones (51)**: ¿qué es una transacción y qué hacen `setAutoCommit(false)`, `commit` y `rollback`? → [Transacciones](apuntes/09-jdbc-dao-capas.md#transacciones)
4. **Librería de BD (53)**: tu DAO repite *conectar → ejecutar → confirmar o deshacer → cerrar*. ¿Cómo lo resolverías con Template Method? ¿Qué parte queda fija y cuál cambia? → [Consigna](apuntes/09-jdbc-dao-capas.md#la-actividad-de-la-materia-librería-de-utilidades-de-base-de-datos)

❌ Saltear: los 💀 de drivers y claves duplicadas, el DAO en memoria, la venta del mercader en código y la librería del 53 en código.

---

## M5 · Capas y servicio 🎯 (guía: 52)
📖 [Diseño en capas](apuntes/09-jdbc-dao-capas.md#diseño-en-capas) · [Excepciones entre capas](apuntes/09-jdbc-dao-capas.md#el-rol-de-las-excepciones-entre-capas)

🔨 **Hacer** (o auditá tu TP):
- [ ] Paquetes separados: entidades, dao, servicio y ui.
- [ ] El servicio recibe el DAO **por constructor** y tiene las reglas de negocio (usando el `Validador`).
- [ ] `ServiceException` envuelve a `DAOException` y a `ValidacionException`.
- [ ] 💀 **Auditoría**: ningún `java.sql` fuera de `dao`, y ningún `System.out` ni `JOptionPane` en `dao` ni en `servicio`.

📖 **Entender**
1. ¿Qué va en cada capa y cómo viajan las excepciones de una a otra?
2. Elegí una regla de negocio de tu TP: ¿por qué va en el servicio y no en el DAO ni en la pantalla?

---

## M6 · La ficha en Swing 🎯 (guía: 54 a 57)
📖 [`apuntes/10-swing.md`](apuntes/10-swing.md)

🔨 **Hacer** (o auditá el formulario de tu TP): **una sola pantalla** que junta 55 y 57.
- Un `BorderLayout`: el título en **NORTH**, un formulario con `GridLayout` en **CENTER** (con los campos de tu entidad) y los botones Guardar y Cancelar en **SOUTH**.
- **Guardar** valida con el `Validador` y muestra un `JOptionPane` de error con el mensaje de la excepción.
- **Cancelar** pregunta con `showConfirmDialog` antes de limpiar.

📖 **Entender**
1. Componente contra contenedor: ¿por qué un `JPanel` puede ir dentro de otro? → [Componentes y contenedores](apuntes/10-swing.md#componentes-y-contenedores)
2. ¿Qué hace un layout manager? ¿Cuáles estiran los componentes y cuáles respetan su tamaño? → [Layout managers](apuntes/10-swing.md#layout-managers-cómo-se-acomodan-los-componentes)
3. **Menús (56)**: barra → menú → ítem. ¿Por qué se puede meter un menú dentro de otro? → [Barras de menú](apuntes/10-swing.md#barras-de-menú)
4. ¿En qué capa van los `JOptionPane` y por qué?

❌ Saltear: el 54 y el 56 en código, `BoxLayout`, checkbox y radio buttons.

---

## M7 · La tabla 🎯 (guía: 58 a 59)
📖 [JTable y TableModel](apuntes/10-swing.md#jtable-y-tablemodel-la-grilla) · [La regla de oro](apuntes/10-swing.md#la-regla-de-oro-el-modelo-no-conoce-de-dónde-vienen-los-datos)

🔨 **Hacer** (o auditá el listado de tu TP):
- [ ] Un `XxxTableModel extends AbstractTableModel` sobre una `List`, con `setDatos` (que llama a `fireTableDataChanged()`) y `getXxxEn(fila)`.
- [ ] La `JTable` dentro de un `JScrollPane`.
- [ ] Los datos se cargan **a través del servicio**, y el `TableModel` no conoce ni el DAO ni el servicio.
- [ ] Un botón que usa `getSelectedRow()` y maneja el -1.

📖 **Entender**
1. ¿Por qué la `JTable` no guarda los datos? ¿Para qué sirven los `fire...`?
2. ¿Por qué el `TableModel` no debe conocer al DAO? ¿Qué tocarías si cambiaras H2 por un archivo?

---

## M8 · Eventos, pantallas y CRUD 🎯 (guía: 60 a 65)
📖 [`apuntes/11-eventos-y-arquitectura-swing.md`](apuntes/11-eventos-y-arquitectura-swing.md)

🔨 **Hacer**: **esta misión es tu TP.** Es la consigna del 2º parcial: *una entidad, un CRUD completo, con manejo de excepciones y pantallas en Swing*. Pasale el **checklist de la cátedra** a tu TP y arreglá lo que falle:
- [ ] Listar, crear, editar (con el formulario precargado) y borrar (con confirmación).
- [ ] Una sola ventana con un `PanelManager`: **las pantallas no se conocen entre sí**, hablan con el manager.
- [ ] Ningún `System.out` en servicio ni en DAO.
- [ ] Ningún `JOptionPane` fuera de las pantallas.
- [ ] Ningún `java.sql` fuera del DAO.
- [ ] Nombres que se documentan solos.
- [ ] Las excepciones viajan con su causa y se traducen en cada capa.
- [ ] El `TableModel` no conoce el DAO.

📖 **Entender**
1. **Listeners (60)**: ¿qué es el Delegation Event Model? ¿Qué diferencia hay entre un listener regular (`getSource() == ...`), uno anónimo y una lambda? ¿Cuál usaste en el TP y por qué? → [Eventos](apuntes/11-eventos-y-arquitectura-swing.md#eventos)
2. **Mismo listener en menú y botón (61)**: ¿qué ganás respecto de copiar el código? → [Reutilizar el mismo evento](apuntes/11-eventos-y-arquitectura-swing.md#reutilizar-el-mismo-evento-en-el-menú-y-en-el-botón)
3. **Adapters (62)**: ¿qué es un `WindowAdapter` y qué tiene que ver con una clase abstracta que implementa una interfaz? → [Adapters](apuntes/11-eventos-y-arquitectura-swing.md#otros-listeners-y-los-adapters)
4. **Controlador de pantallas (63)**: ¿qué problema resuelve? ¿Para qué sirven `validate()` y `repaint()`? → [El controlador](apuntes/11-eventos-y-arquitectura-swing.md#arquitectura-de-una-aplicación-swing-el-controlador-de-pantallas)
5. **Formularios reutilizables (64)**: un `AbstractPantallaAltaPanel` que arma la pantalla y deja los campos a las hijas. ¿Qué patrón es? ¿Por qué es peligroso llamar métodos abstractos desde el constructor del padre? → [Reutilización](apuntes/11-eventos-y-arquitectura-swing.md#reutilización-de-código-en-pantallas) · [El cuidado](apuntes/11-eventos-y-arquitectura-swing.md#-cuidado-llamar-métodos-abstractos-desde-el-constructor-del-padre)
6. En voz alta: el recorrido de un clic en "Guardar", del listener a la base y de vuelta, **con un error de validación**.

❌ Saltear: las tres versiones del panel de combate en código, `MouseListener`, doble clic, `ListSelectionListener`, el CRUD de `Item`.

---

## M9 · Threads, lo mínimo (guía: 66 a 71)
📖 [`apuntes/12-threads.md`](apuntes/12-threads.md)

🔨 **Hacer**: **un solo archivo**, 30 minutos, que junta 66 y 67:
1. Un `Runnable` que imprime 5 veces el nombre del thread con `sleep(200)`. Lanzá 3 con `start()` y esperalos con `join()`. Después cambiá `start()` por `run()` y mirá la diferencia.
2. Un contador `int` que un thread suma 100.000 veces y otro resta 100.000 veces. 🎲 ¿Da 0? Arreglalo con `synchronized`.

📖 **Entender**
1. `start()` contra `run()`. ¿Por qué se prefiere `Runnable` a `extends Thread`? → [start y no run](apuntes/12-threads.md#-start-y-no-run)
2. ¿Por qué `c++` no es seguro entre threads y qué hace `synchronized`? → [Interferencia](apuntes/12-threads.md#problema-1-interferencia-entre-threads)
3. **Deadlock (68)**: ¿qué es y cómo se evita? ¿En qué se diferencia de la starvation y del livelock? → [Deadlock](apuntes/12-threads.md#deadlock-bloqueo-mutuo)
4. **wait y notify (69)**: ¿por qué `wait()` va dentro de `synchronized` y de un `while`? `wait()` contra `sleep()`. → [Las reglas](apuntes/12-threads.md#las-reglas-preguntas-seguras-de-final)
5. **Singleton con threads (70)**: ¿por qué un Singleton lazy puede crear dos instancias y cómo se arregla? → [Singleton: conclusiones](apuntes/05-patrones-de-diseno.md#conclusiones-y-problemas)
6. **Swing (71)**: ¿por qué se congela la ventana si hacés algo lento en `actionPerformed`, y para qué sirve `SwingUtilities.invokeLater`? → [Threads y Swing](apuntes/12-threads.md#threads-y-swing)

❌ Saltear: todo el resto del acto en código.

---

## 🐉 Defensa oral (no se saltea)

Con **el código de tu TP abierto**, respondé en voz alta. Son las 12 preguntas de la [guía completa](Ejercicios%20D&D%20-%20Final%20Labo%201.md#-la-defensa-oral-fundamental-aplicada-a-tu-tp). Si solo te da para algunas, estas 6 son las más probables:

1. ¿Dónde usaste herencia, dónde interfaces y dónde composición? Justificá cada una.
2. ¿Qué patrones aparecen en tu TP y qué problema resuelve cada uno?
3. Si cambiaras H2 por archivos, ¿qué clases tocarías?
4. El recorrido completo de un clic en "Guardar", con una excepción.
5. ¿Qué excepciones son chequeadas y cuáles no? ¿Por qué?
6. Si mañana te piden una entidad nueva, ¿cuántas clases creás y cuántas modificás?

## Si te quedan solo 3 días

Hacé únicamente esto: **M8** (el checklist sobre tu TP), las preguntas 📖 de **M4, M5 y M8**, y la **defensa oral**. Todo lo demás es teoría que, si te la preguntan, podés razonar desde lo que hiciste en el TP.
