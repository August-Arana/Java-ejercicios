package dnd;

import java.util.ArrayList;
import java.util.List;

public class BibliotecaArcana {

    private List<String> libros;

    public BibliotecaArcana() {
        this.libros = new ArrayList<String>();
    }

    public void cargarHechizo(String nombre) {
        this.libros.add(nombre);
    }

    public String buscarHechizo(String nombre) throws BibliotecaNoDisponibleException {
        Boolean existe = this.libros.contains(nombre);
        if (!existe) {
            //Throwable razon = new Throwable("El hechizo no esta en la biblioteca arcana");
            //esto y lo que sigue no es correcto:
            //throw new BibliotecaNoDisponibleException(mensaje, razon);
            //Ya que aca, hacer throw new... ESTAS CREANDO UNA CAUSA. Entonces, de aca se levantan todos los errores y es por tanto que de aca no
            String mensaje = "hechizo no existe";
            throw new BibliotecaNoDisponibleException(mensaje);

        } else {
            return nombre;
        }
    }
}
