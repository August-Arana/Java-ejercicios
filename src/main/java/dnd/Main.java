package dnd;

import java.util.List;
import java.sql.Connection;
import java.sql.Statement;
import java.util.ArrayList;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Main
 */
public class Main {

    public static void main(String[] args) {
        Connection conexion = null;

        ConexionDB baseClase = ConexionDB.getInstance();

        try {
            conexion = baseClase.conectar();
            System.out.println("Conectado!!");

            // CREATE TABLE
            Statement sentencia = conexion.createStatement();

            // borro lo de antes
            sentencia.executeUpdate("DROP TABLE PERSONAJE");

            // creo la tabla
            sentencia.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS PERSONAJE (ID INT PRIMARY KEY, NOMBRE VARCHAR(50), CLASE VARCHAR(20), NIVEL INT, HP INT, ORO INT)");

            // INSERT
            String sql = "INSERT INTO PERSONAJE (ID, NOMBRE, CLASE, NIVEL, HP, ORO) VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement insert = conexion.prepareStatement(sql);
            insert.setInt(1, 1);
            insert.setString(2, "Legolas");
            insert.setString(3, "Arquero");
            insert.setInt(4, 5);
            insert.setInt(5, 50);
            insert.setInt(6, 50);

            int filas = insert.executeUpdate();

            insert.setInt(1, 2);
            insert.setString(2, "Gimli");
            insert.setString(3, "Guerrero");
            insert.setInt(4, 5);
            insert.setInt(5, 50);
            insert.setInt(6, 50);

            int filas2 = insert.executeUpdate();

            insert.setInt(1, 3);
            insert.setString(2, "Aragorn");
            insert.setString(3, "Montaraz");
            insert.setInt(4, 5);
            insert.setInt(5, 50);
            insert.setInt(6, 50);

            int filas3 = insert.executeUpdate();

            System.out.println(filas);
            System.out.println(filas2);
            System.out.println(filas3);

            List<Personaje> personajes = new ArrayList<>();
            ResultSet resultado = insert.executeQuery("Select NIVEL, NOMBRE, HP FROM PERSONAJE");

            while (resultado.next()) {
                int nivel = resultado.getInt("nivel");
                String nombre = resultado.getString("NOMBRE");
                int hp = resultado.getInt("HP");
                personajes.add(new Guerrero(nombre, hp, nivel)); // fila -> objeto
            }

        } catch (Exception e) {
            System.out.println(e);
        } finally {

            try {
                if (conexion != null) {
                    conexion.close();
                }
            } catch (Exception e) {
                System.out.println(e);
            }
        }

    }
    // - 📜 **Pregunta corta**: ¿cuáles son los 4 pasos para hablar con la base, y
    // por qué se usa `PreparedStatement` en lugar de `Statement`?
    // 1 -- Cargar el driver, que esta hecho aca:
    // Class.forName("org.h2.Driver");
    // 2 -- es obtener la conexion, que pasa por el get connection de aca:
    // return DriverManager.getConnection("jdbc:h2:./datos/mazmorra", "sa", "");
    // 3 -- Ejecutar sentencia
    // Esto se hace con un statement:
    // conexion.createStatement() ----> te da un statement que usas
    // statement.execute
    // statement.executeUpdate
    // statement.executeQuery
    // 4 -- cerrar
    // basicamente es cerrar la conexcion. Las conexiones son recursos caros y
    // limitados, la base acepta cierta cantidad maxima
    // conexion.close();
    //
    // proxima evolucion:
    // si esto lo seguis avanzando, te puede pasar que desparrames codigo SQL por
    // todos lados... y despues? si queres cambiar? tenes un problema!
    // JDBC ---> desacopla el motor
    // DAO ---. desacopla la forma de almacenar!!
    // con una interfaz!
    //
}
