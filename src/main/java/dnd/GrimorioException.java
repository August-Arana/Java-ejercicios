package dnd;

/**
 * Grimorio
 */
public class GrimorioException extends Exception {

    private final int codigo;

    public GrimorioException() {
        this.codigo = 0;
    }

    public GrimorioException(String message) {
        super(message);
        this.codigo = 0;
    }

    public GrimorioException(Throwable cause) {
        super(cause);
        this.codigo = 0;
    }

    public GrimorioException(String message, Throwable cause) {
        super(message, cause);
        this.codigo = 0;
    }
    public GrimorioException(int codigo, String message, Throwable cause) {
        super(message, cause);
        this.codigo = codigo;
    }

}
