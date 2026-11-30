package dnd;

/**
 * AtaqueConArma
 */
public class AtaqueConArma implements FormaDeAtacar {

    private Arma arma;
    private Dado dado;

    public AtaqueConArma(Dado dado, Arma arma) {
        this.arma = arma;
        this.dado = dado;
    }

    public int atacar() {
        if (this.dado != null) {
            System.out.println("Ataque con arma!");
            return this.dado.tirar();
        } else {
            return 0;
        }
    }

    public void setArma(Arma arma) {
        this.arma = arma;
    }

    public Arma getArma() {
        return this.arma;
    }

    public void setDado(Dado dado) {
        this.dado = dado;
    }

    public Dado getDado() {
        return this.dado;
    }
}
