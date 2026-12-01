package dnd;

/**
 * MisionDelGremio
 */
public abstract class MisionDelGremio {

    public void partir() {
        System.out.println("La party se despide de la comodidad de su hogar");
    }

    public void viajar() {
        System.out.println("La party de aventureros emprende el viaje, sera muy largo!");
    };

    public abstract void cumplirObjetivo();

    public abstract void regresar();

    public final String emprender() {
        partir();
        viajar();
        cumplirObjetivo();
        regresar();
        return "La mision ha finalizado";
    }

    // - 📜 **Pregunta corta**: ¿por qué `emprender()` es `final` y por qué algunos
    // pasos son `abstract`?
    // emprender es final porque es la representa todo el "plan" de la mision, tiene sentido que el plan no cambie y siempre sean los mismos pasos, lo que hacemos es re definir pasos segun sea necesario. Final, ademas, impide que las hijas modifiquen esa funcion;
    // algunos son abstract solamente para darle variacion al problema, son justamente implementaciones de variaciones
    // la idea de lo abstract es que el padre no sabe como hacer la variaciones de esas funciones y obliga a las hijas a implementarlas
}
