package dnd;

/**
 * MisionDeRescate
 */
public class MisionDeRescate extends MisionDelGremio {

    public void cumplirObjetivo() {
        System.out.println("Los aventureros no han podido rescatar a timy");
    }

    public void regresar() {
        System.out.println("Los aventureros deben volver, lamentando la perdida de su amigo");
    }

}
