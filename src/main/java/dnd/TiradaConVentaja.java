package dnd;

/**
 * TiradaConVentaja
 */
public class TiradaConVentaja implements EstategiaDeTirada {

    Dado dado;

    public TiradaConVentaja() {
        this.dado = new Dado();
    }

    public int tirar(Dado d) {
        return (d.tirar() + 5);
    }

    public void setDado(Dado dset) {
        this.dado = dset;
    }
}
