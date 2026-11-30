package dnd;

/**
 * TiradaConDesventaja
 */
public class TiradaConDesventaja implements EstategiaDeTirada {

    Dado dado;

    public TiradaConDesventaja() {
        this.dado = new Dado();
    }

    public int tirar(Dado d) {
        return (d.tirar() -5);
    }

    public void setDado(Dado dset){
        this.dado = dset;
    }

}
