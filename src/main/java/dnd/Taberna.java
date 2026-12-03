package dnd;

import javax.swing.*;   // JFrame, JPanel, JLabel, JTextField, JButton
import java.awt.*;      // FlowLayout (los layouts viven en AWT)

// Ejercicio 54: La puerta de la taberna (la primera ventana)
public class Taberna {

    public static void main(String[] args) {

        // 1. La ventana (un contenedor de primer nivel), con su título.
        //    Todavía NO se ve: solo existe en memoria.
        JFrame ventana = new JFrame("La Taberna del Dragón");

        // 2. Qué pasa al tocar la X: EXIT_ON_CLOSE termina el programa.
        //    (Sin esto, la ventana se esconde pero el programa sigue corriendo.)
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 3. Los componentes: las "piezas" que el usuario ve y usa.
        JLabel etiqueta = new JLabel("¿Cómo te llamás, aventurero?"); // texto fijo
        JTextField campoNombre = new JTextField(15);                  // caja para escribir (15 columnas de ancho)
        JButton botonEntrar = new JButton("Entrar");                  // un botón (por ahora no hace nada)

        // 4. Un panel: es un contenedor intermedio que agrupa componentes.
        //    Le decimos cómo acomodarlos: FlowLayout = uno al lado del otro, en fila.
        JPanel panel = new JPanel(new FlowLayout());

        // 5. Metemos los componentes dentro del panel.
        panel.add(etiqueta);
        panel.add(campoNombre);
        panel.add(botonEntrar);

        // 6. Metemos el panel dentro de la ventana.
        //    (Un panel también es un componente: por eso puede ir dentro de otro contenedor.)
        ventana.add(panel);

        // 7. pack(): ajusta el tamaño de la ventana justo a lo que tiene adentro.
        //    Así no dependemos de medidas en píxeles como con setSize(800, 600).
        ventana.pack();

        // 8. Mostramos la ventana. Va AL FINAL, cuando ya está todo agregado.
        ventana.setVisible(true);
    }
}


//  Identificá qué responsabilidades **no** le corresponden a una taberna.
//  tirarDado20
//  calcularDanioDeEspada
//  imprimirMapaDeLaMazmorra
//  para mi esas no le corresponden como responsabilidades
//
// Explicá qué pasa con el **acoplamiento** si `Taberna` necesita tirar dados. ¿Puede ser cero?
// no, no puede ser cero, ya que _algo_ de otro codigo va a necesitar, es decir, puede llamar a lo que implementa la clase Dado, y ahi existe un acoplamiento chico, pero no igual a cero.
