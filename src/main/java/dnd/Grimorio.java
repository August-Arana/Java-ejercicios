package dnd;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Grimorio {

    private List<String> listaDeHechizos;
    private BibliotecaArcana biblioteca;

    private static final String CARPETA_HECHIZOS = "src/main/java/dnd/hechizos/";

    public Grimorio() {
        this.listaDeHechizos = new ArrayList<String>();
        this.biblioteca = new BibliotecaArcana();
    }

    public String cargarHechizo(String nombre) throws GrimorioException {

        FileReader lector = null;
        String texto = "";

        try {
            lector = new FileReader(CARPETA_HECHIZOS + nombre + ".txt"); // fijat que esto busca lla direccion
            int caracter = lector.read();
            while (caracter != -1) {
                texto += (char) caracter;
                caracter = lector.read();
            }

            anotarHechizo(texto);

        } catch (Exception e) {
            try {
                texto = buscarEnBiblioteca(nombre);
                anotarHechizo(texto);
            } catch (Exception e2) {
                // throw new GrimorioException(e2.getMessage(), e2.getCause()); esto no es
                // correcto porque mira esta analogia de claude:
                //
                // Una analogía de D&D
                // Imaginá una cadena de sucesos:
                //
                // 1. 🪨 Una piedra suelta hace que se active una trampa.
                // 2. 🪤 La trampa se activa y hace que el aventurero caiga a un pozo.
                // 3. 🕳️ El aventurero cae al pozo.
                // entonces, el aventurero cae al pozo porque se activo la trampa, no por la
                // piedra
                // ..................
                // con esa analogia, entonces es transparente que tenes que poner e2 en
                // lugar de e2.get..., ya que e2.getCause() es el error (la piedra) que genero el error (la
                // trampa) e2, que hace que no encontremos el hechizo (aventurero en pozo) new grimorioException
                // Traducido a tu código:

                // ┌─────────────────┬────────────────────────────────────────┐
                // │ Analogía        │ Tu código                              │
                // ├─────────────────┼────────────────────────────────────────┤
                // │ 🕳️ Cayó al pozo │ El GrimorioException que estás creando │
                // ├─────────────────┼────────────────────────────────────────┤
                // │ 🪤 La trampa    │ e2, lo que atrapaste                   │
                // ├─────────────────┼────────────────────────────────────────┤
                // │ 🪨 La piedra    │ e2.getCause(), lo que causó a e2       │
                // └─────────────────┴────────────────────────────────────────┘
                throw new GrimorioException(1002, e2.getMessage(), e2);
            }

        } finally {
            if (lector != null) {
                try {
                    lector.close();
                } catch (IOException e) {
                    System.out.println("No se pudo cerrar el archivo" + e.getMessage());
                }

            }

        }

        return texto;
    }

    public void anotarHechizo(String hechizo) {
        this.listaDeHechizos.add(hechizo);
    }

    public String buscarEnBiblioteca(String nombre) throws BibliotecaNoDisponibleException {
        try {
            return this.biblioteca.buscarHechizo(nombre);
        } catch (Exception e) {
            throw new BibliotecaNoDisponibleException(e.getMessage(), e);
        }
    }
}
