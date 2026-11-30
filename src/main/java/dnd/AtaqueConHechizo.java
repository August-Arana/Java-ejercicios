package dnd;

/**
 * AtaqueConHechizo
 */
public class AtaqueConHechizo implements FormaDeAtacar {
    private Dado dado;

    public AtaqueConHechizo(Dado dado) {
        this.dado = dado;
    }

    public int atacar() {
        System.out.println("Ataque con magia!!");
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
