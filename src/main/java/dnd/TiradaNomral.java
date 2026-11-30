package dnd;

/**
 * TiradaNomral
 */
public class TiradaNomral implements EstategiaDeTirada {

    Dado dado;

    public TiradaNomral(){
        this.dado = new Dado();
    }

    public int tirar(Dado d){
        return d.tirar();
    }

    public void setDado(Dado dset){
        this.dado = dset;
    }
}
