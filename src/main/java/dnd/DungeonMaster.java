package dnd;

/**
 * DungeonMaster
 */
import java.util.List;
import java.util.ArrayList;

public class DungeonMaster {

    private static DungeonMaster instancia;
    private List<String> bitacora = new ArrayList<>();// una bitacora es una coleccion de notas, tiene sentido

    private DungeonMaster() {
        // es privado para que nadie pueda crear desde afuera
    }

    public static DungeonMaster crearDungeonMaster() {
        if (instancia == null) {
            instancia = new DungeonMaster();
        }
        return instancia;
    }

    public void anotar(String nota) {
        this.bitacora.add(nota);
    }

    public List<String> getBitacora() {
        return this.bitacora;
    }

    // - 📜 **Pregunta corta**: ¿por qué el constructor es privado y por qué
    // `getInstance()` es `static`?
    // porque al ser privado, evitamos llamar al constructor desde afuera, es decir,
    // la clase es la unica que puede auto instanciarse
    // y el static es consecuancia de esto mismo, la clase es la unica que puede
    // instanciarse y por definicion pasa a ser un metodo estico de clase

    // **⭐ Fundamental (no saltear)**: decí qué patrón aplicarías en cada caso, y
    // por qué, en una línea:
    // 1. Cada arma calcula el daño a su manera, y el jugador puede cambiar de arma
    // en medio del combate.
    // Aca usaria pattern, ya que son "formas de" hacer algo, entonces este patron
    // es el correcto
    // 2. Una puerta puede estar **abierta**, **cerrada**, **cerrada con llave** o
    // **rota**, y `abrir()`, `cerrar()` y `patear()` hacen cosas distintas en cada
    // caso.
    // Strategy pattern. sigue un comportamiento lineal que puede simplemente
    // cambiar partes de un algoritmo
    // 3. Hay un único generador de ids para toda la aplicación.
    // Singleton, solo 1 instancia
    // 4. 📜 **Pregunta corta**: ¿qué patrones aparecen (o podrían aparecer) en **tu
    // TP**?
    // por ejemplo imagino si tenes un banco, algo con metodos de pago, usar un strategy. diferentes pagos (transferencias, tarjeta, etc) usan los mismos pasos para ejecutarse (validacion, pago, generacion de ocmprobante)
    // Generar comprobantes puede usar un template, ya que hay diferentes comprobantes, diferentes formas de generarlos
}
