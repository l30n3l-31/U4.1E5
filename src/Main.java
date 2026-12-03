import java.util.ArrayList;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.List;
public class Main {
    static void main() {

        Map<UnidadCombate, int[]> unidad = new LinkedHashMap();
        unidad.put(new Aerea(234,132,7), new int[]{342,533});
        unidad.put(new Infanteria(235,32,7), new int[]{422,546});
        unidad.put(new Caballeria(200,201,9), new int[]{211,230});

        General general = new General("Julio");

        general.iniciarJuego(unidad);
    }
}
