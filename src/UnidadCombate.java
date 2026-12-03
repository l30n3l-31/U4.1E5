public abstract class  UnidadCombate {
    private int posicionx;
    private int posiciony;
    private int energia;
    UnidadCombate(int posicionx, int posiciony, int energia) {
        this.posicionx = posicionx;
        this.posiciony = posiciony;
        this.energia = energia;
    };
    public abstract void moverse(int nuevax, int nuevay);

    public int getPosicionx() {
        return posicionx;
    };

    public void setPosicionx(int posicionxx) {
        this.posicionx = posicionx;
    };


    public int getPosiciony() {
        return posiciony;
    };
    public void setPosiciony(int posiciony) {
        this.posiciony = posiciony;
    };

    public int getEnergia() {
        return energia;
    };
    public void setEnergia(int energia) {
        this.energia = energia;
    };




}
