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

        Arma a1 = new Arma("Hacha", 8);
        Arma a2 = new Arma("Hacha", 8);
        Object o = a2;
        //ojo porque el tipo estatido de o es object, etnonces el equal no adivina que es un arma, por ams que apunte a un arma

        System.out.println(a1.equals(a2));
        // para mi esto da false
        // resultado, dio true!!
        System.out.println(a1.equals(o));
        // para mi esto da false
        // dio false, pero ahora no entiendo porque
        // es por una cuestion de diferencia el mundo estatico del mundo dinamico.
        // al principio, todo tiene un tipo estatico.
        // o es object
        // a es arma
        // en estatico
        // pero luego se dinamiza.
        // El problema viene del override
        //
        // - 📜 **Pregunta corta**: ¿por qué `equals(Arma otra)` es sobrecarga y no
        // sobreescritura, y por qué eso es un problema?
        // sin override, equals tenia dos metodos:
        // con object
        // con arma
        // 
        // el override no es sobrecarga, pisa el metodo
        // sin override, tenes sobrecarga porque tenes varios metodos con el mismo nombre, cambia la firma
        // 
        //
        //System.out.println(a1.equals(o));
        // el compliador no puede elegir equals(arma), elije si o si equals(object) 
        // claro, espor una cuestion de seleccion de tipo. como o es un object, el compilador no puede "adivinar" que es un arma y da false
        // como no apunta al mismo objeto, da false
    }
}
