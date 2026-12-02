package dnd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * PersonajeDAOH2
 *
 * La UNICA clase que sabe que los personajes viven en H2 y que habla SQL.
 * El resto del programa solo conoce la interfaz PersonajeDAO.
 */
public class PersonajeDAOH2 implements PersonajeDAO {

    // Tabla: PERSONAJE (ID, NOMBRE, CLASE, NIVEL, HP, ORO)

    @Override
    public void crear(Personaje p) throws DAOException {
        String sql = "INSERT INTO PERSONAJE (ID, NOMBRE, CLASE, NIVEL, HP, ORO) VALUES (?, ?, ?, ?, ?, ?)";
        // try-with-resources: Java cierra conexion y sentencia solo, aunque haya error
        try (Connection con = ConexionDB.getInstance().conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getId());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getClass().getSimpleName()); // "Guerrero", "Mago"...
            ps.setInt(4, p.getNivel());
            ps.setInt(5, p.getHp());
            ps.setInt(6, 0); // Personaje no tiene oro todavia
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DAOException("No se pudo crear el personaje", e);
        }
    }

    @Override
    public void actualizar(Personaje p) throws DAOException {
        String sql = "UPDATE PERSONAJE SET NOMBRE = ?, CLASE = ?, NIVEL = ?, HP = ? WHERE ID = ?";
        try (Connection con = ConexionDB.getInstance().conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getClass().getSimpleName());
            ps.setInt(3, p.getNivel());
            ps.setInt(4, p.getHp());
            ps.setInt(5, p.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DAOException("No se pudo actualizar el personaje", e);
        }
    }

    @Override
    public void borrar(int id) throws DAOException {
        String sql = "DELETE FROM PERSONAJE WHERE ID = ?";
        try (Connection con = ConexionDB.getInstance().conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DAOException("No se pudo borrar el personaje", e);
        }
    }

    @Override
    public Personaje buscar(int id) throws DAOException {
        String sql = "SELECT ID, NOMBRE, CLASE, NIVEL, HP FROM PERSONAJE WHERE ID = ?";
        try (Connection con = ConexionDB.getInstance().conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return filaAPersonaje(rs);
                }
                return null; // no existe
            }
        } catch (SQLException e) {
            throw new DAOException("No se pudo buscar el personaje", e);
        }
    }

    @Override
    public List<Personaje> listar() throws DAOException {
        String sql = "SELECT ID, NOMBRE, CLASE, NIVEL, HP FROM PERSONAJE";
        List<Personaje> personajes = new ArrayList<>();
        try (Connection con = ConexionDB.getInstance().conectar();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                personajes.add(filaAPersonaje(rs));
            }
            return personajes;
        } catch (SQLException e) {
            throw new DAOException("No se pudo listar los personajes", e);
        }
    }

    // fila -> objeto. Como Personaje es abstracta, la columna CLASE decide qué hijo
    // crear.
    private Personaje filaAPersonaje(ResultSet rs) throws SQLException {
        String nombre = rs.getString("NOMBRE");
        int hp = rs.getInt("HP");
        int nivel = rs.getInt("NIVEL");

        Personaje p;
        switch (rs.getString("CLASE")) {
            case "Picaro":
                p = new Picaro(nombre, hp, nivel);
                break;
            case "Mago":
                p = new Mago(nombre);
                break;
            default:
                p = new Guerrero(nombre, hp, nivel);
        }
        p.setId(rs.getInt("ID"));
        return p;
    }

    // 📜 **Pregunta corta**: ¿qué problema resuelve el DAO, y por qué nunca
    // devuelve un `ResultSet` ni tira `SQLException`?
    // el problema que resuelve el dao es que en su implementacion permite separar
    // formas de acceder a datos, mediante diferentes motores de bases de datos.
    // teniendo un dao por cada motor y entidad, DAO separa la logica del programa de la persistencia, es decir
    // DAO desacopla la _forma de almacenar_ 
    // DAO esconde todo lo que tiene que ver con guardar y leer
    // esto se logra por el polimorfismo y de puramente "programar contra el
    // comportamiento" mediante la implementacion de interfaces
    //
    // ResultSet y SQLException
    // Porque ambos son tipos de JDBC. Si aparecen en la interfaz entonces es porque DAO esta atado a JDBC y se rompe entonces la abstracion
}
