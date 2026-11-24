package dnd;

/**
 * BibliotecaNoDisponibleException
 */
public class BibliotecaNoDisponibleException extends Exception {

    private final int codigo;

    public BibliotecaNoDisponibleException() {
        this.codigo = 0;
    }

    public BibliotecaNoDisponibleException(String message) {
        super(message);
        this.codigo = 0;
    }

    public BibliotecaNoDisponibleException(Throwable cause) {
        super(cause);
        this.codigo = 0;
    }

    public BibliotecaNoDisponibleException(String message, Throwable cause) {
        super(message, cause);
        this.codigo = 0;
    }

    public BibliotecaNoDisponibleException(int codigo, String message, Throwable cause) {
        super(message, cause);
        this.codigo = codigo;
    }

}
