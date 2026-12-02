package dnd;

public abstract class Personaje {

    private String nombre;
    private FormaDeAtacar estilo;
    private int hp;
    private int nivel;
    private int experiencia;
    private EstategiaDeTirada estrategia;
    public static final int NIVEL_MAXIMO = 20;
    // no se puede modificar! es un atributo de clase y encima es final
    // cannot assign a value to final variable nivel_maximo
    private static int personajes_creados = 0;
    private static double multiplicadorExperiencia = 1.0;

    public Personaje() {
        personajes_creados++;
        this.estrategia = new TiradaNomral(); 
        this.estilo = new AtaqueDesarmado();
    }

    public Personaje(String nombre) {
        this();
        this.nombre = nombre;
        personajes_creados++;
    }

    public Personaje(String nombre, int hp, int nivel) {
        this();
        this.nombre = nombre;
        this.hp = hp;
        this.nivel = nivel;
    }

    public int atacar() {
        return this.estilo.atacar();
    };

    public void presentarse() {
        System.out.println("Hola mi nombre es " + this.nombre);
    }

    public void ordenarDefensa(Personaje p) {
        if (p instanceof Guerrero) {
            ((Guerrero) p).cubrirAliado();
        } else {
            System.out.println("El personaje no puede cubrir a otro");
        }
    }

    public void ganarExperiencia(int xp) {
        // Al revés: desde `ganarExperiencia(int xp)`, un método de instancia, usá
        // `multiplicadorExperiencia`. ¿Por qué esto sí funciona?
        this.experiencia = this.experiencia + (int) (xp * multiplicadorExperiencia);
        // no se porque funciona, pero se que funciona porque las instancias de una
        // clase pueden leer variables estaticas de la clase, es decir, pueden
        // tomar valores de referencia de la clase desde la cual fueron instanciadas,
        // porque? no lo se, pero se que funciona y se puede hacer.

    }

    public static int getPersonajesCreados() {
        return personajes_creados;
        // 💀 Dentro de `getPersonajesCreados()`, intentá leer `this.nombre` o llamar a
        // `atacar()`. Explicá el error con la idea de **ambiente estático**.
        // no se puede, porque este es un metodo estatico, es decir, un metodo que
        // pertenece a la clase, no a instancias de clase.
        // entonces, llamar a metodos que son de instancias del objeto no se puede hacer
        // directamente
        // en un ambiente estatico no existe this,
    }

    public static void setMultiplicadorExperiencia(double multiplicadorExperiencia) {
        Personaje.multiplicadorExperiencia = multiplicadorExperiencia;
    }

    public static double getMultiplicadorExperiencia() {
        return multiplicadorExperiencia;
    }

    // 📜 ¿Por qué no se recomienda `thorin.multiplicadorExperiencia` aunque
    // compile?
    // porque un objeto particular, una instancia particular, esta accediendo a un
    // dato que es de la clase, (es todo lo que se, no se mas que esto)
    //
    //
    public void setEstilo(FormaDeAtacar estiloCombate) {
        this.estilo = estiloCombate;
    }

    public void setEstrategia(EstategiaDeTirada estrat){
        this.estrategia = estrat;

    }
    
    public int tirarEstrategia(Dado dado){
       return estrategia.tirar(dado);
    }

    // --- para el DAO: la base necesita leer los datos y conocer el id ---
    private int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getHp() {
        return hp;
    }

    public int getNivel() {
        return nivel;
    }
}
