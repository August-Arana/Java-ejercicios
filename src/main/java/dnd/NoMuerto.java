package dnd;

/**
 * NoMuerto
 */
public interface NoMuerto {

    public void resucitar();

    public void quemarseAlSol();

    // - 📜 **Pregunta corta**: ¿por qué conviene que `NoMuerto` sea una
    // **interfaz** y no un método más de `Monstruo`? Usá la frase "si una clase
    // tiene una operación que no hace nada...".
    // porque la interfaz no muerto permite "convertir" a algo a no muerto, obligandolo a incorporar los metodos propios de un no muerto. 
    // No conviene que sea un metodo de la clase monstruo porque podriamos tener monstruos que no necesariamente son no muertos y tienen, por tanto, acceso a metodos que no deberian tener y deberiamos implementarlos de una forma que no hagan nada
    // si una clase tiene una operacion que no hace nada, entonces lo mejor es que no la tenga directamente
    // Conviene fundamentalmente para agrupar comportamiento en clases, luego de ver el apunte, realmente cierra hacer esto y agrupar comportamientos, basicamente "sacas" el comoprtamiento por fuera de la clase
    // es decir
    // es como que vos ves que en el "mal" ejemplo, los comportamientos estan repetidos a lo largo de varias clases
    // entonces lo que hace es separar ese comportamiento en una interface.

}
