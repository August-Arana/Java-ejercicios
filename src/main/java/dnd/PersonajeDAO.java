package dnd;

import java.util.List;

/**
 * PersonajeDAO
 */
public interface PersonajeDAO {

    void crear(Personaje personaje) throws DAOException;

    void actualizar(Personaje personaje) throws DAOException;

    void borrar(int id) throws DAOException;

    Personaje buscar(int id) throws DAOException;

    List<Personaje> listar() throws DAOException;

}
