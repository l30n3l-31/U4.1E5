public class Infanteria extends UnidadCombate{
    public Infanteria(int posicionx, int posiciony, int energia){
    super( posicionx,  posiciony, energia);
    }
    public void moverse(int nuevax, int nuevay){
        System.out.println("====================INFANTERIA====================");
        System.out.println("Posicion actual :");
        System.out.println("X =" + getPosicionx());
        System.out.println("Y =" + getPosiciony());
        System.out.println("Energia =" + getEnergia());
        setPosicionx(nuevax);
        setPosiciony(nuevay);
        setEnergia(getEnergia()- 1);

        System.out.println("Posicion nueva :");
        System.out.println("X =" + nuevax);
        System.out.println("Y =" + nuevay);
        System.out.println("Energia =" + getEnergia());
    }
}
