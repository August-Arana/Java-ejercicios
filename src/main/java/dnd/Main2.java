package dnd;

/**
 * Main
 */
public class Main2 {

    public static void main(String[] args) {

        Cofre<Arma> armero = new Cofre<>();
        Cofre<PocionDeVuelo> botiquin;
        Cofre<Integer> tesoro;
        CofreViejo armeroViejo = new CofreViejo();

        // armero.guardar(new PocionDeVuelo());
        armero.guardar(new Arma("Dagon", 14));

        armero.abrir().getDanio();
        armeroViejo.guardar(new Arma("Dagon", 14));
        // No funciona! que interesante
        // armeroViejo.abrir().getDanio();
        // No podes tan automaticamente llamar a los metodos internos
        // Entiendo que el problema, mas basico, que resuelven los generics es esto,
        // poder sacar algo de un contenedor y usarlo en el momento;

        // - 💀 Intentá `armero.guardar(new PocionDeVuelo())`. ¿En qué momento se
        // detecta el error, en compilación o en ejecución?
        // Se detecta en compilacion, el codigo no llega a ejecutar

        ((Arma) (armeroViejo.abrir())).getDanio();
        // Funciona! Pero es fundamental el casteo, sino claramente va a llamar
        // getDanio() en un objeto de tipo objeto
        // el problema en realidad es que esto no compilaria.
        // tipo estatico ---> lo que ve el compilador ----> abrir devuelve object, no
        // tiene get danio
        // tipo dinamico ---> lo que hay en memoria en ejecucion ----> el objeto nunca
        // dejo de ser un arma
    }
}
