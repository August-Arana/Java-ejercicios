package dnd;

/**
 * AtaqueDesarmado
 */
public class AtaqueDesarmado implements FormaDeAtacar {

    private Dado dado;

    public AtaqueDesarmado() {
        this.dado = new Dado();
    }

    public int atacar() {
        System.out.println("Ataque con punos!");
        if (this.dado != null) {
            return this.dado.tirar();
        } else {
            return 0;
        }
    }

    public void setDado(Dado dado) {
        this.dado = dado;
    }

    public Dado getDado() {
        return this.dado;
    }

}
