package dnd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * ConexionDB
 */
public class ConexionDB {

    private static ConexionDB instancia;

    private ConexionDB() {
    }

    public static ConexionDB getInstance() {
        if (instancia == null) {
            instancia = new ConexionDB();
        }
        return instancia;
    }

    public Connection conectar() throws DAOException {

        try {
            Class.forName("org.h2.Driver");
            return DriverManager.getConnection("jdbc:h2:./datos/mazmorra", "sa", "");
        } catch (ClassNotFoundException | SQLException e) {
            throw new DAOException("No se pudo conectar a la base", e);
        }
    }

}
