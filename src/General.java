import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public class General {
    String name;

    public General(String name){
        this.name = name;
    }
    public void iniciarJuego(Map <UnidadCombate, int []> unidades){
        for(Map.Entry<UnidadCombate, int[]> entry : unidades.entrySet()){
            UnidadCombate u = entry.getKey();
            int [] pos = entry.getValue();
            u.moverse( pos[0],pos[1] );
        }
    };
}

