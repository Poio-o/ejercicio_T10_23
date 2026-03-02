
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class App {
    public static void main(String[] args) throws Exception {
        int capturasNum = (int) (Math.random() * 16);
        HashMap<String, Integer> piezaPuntos = new HashMap<>();
        piezaPuntos.put("Dama", 9);
        piezaPuntos.put("Torre", 5);
        piezaPuntos.put("Alfil", 3);
        piezaPuntos.put("Caballo", 2);
        piezaPuntos.put("Peón", 1);

        ArrayList<String> piezas = new ArrayList<>();
        piezas.add("Dama");
        for (int i = 0; i < 2; i++) {
            piezas.add("Torre");
            piezas.add("Alfil");
            piezas.add("Caballo");
        }
        for (int i = 0; i < 8; i++) {
            piezas.add("Peón");
        }
        Collections.shuffle(piezas);

        ArrayList<String> capturasList = new ArrayList<>();
        for (int i = 0; i < capturasNum; i++) {
            capturasList.add(piezas.get(i));
        }

        int peonesTotales = 0;

        for (String captura : capturasList) {
            peonesTotales += piezaPuntos.get(captura);
        }

        System.out.println("Fichas capturadas por el jugador:");
        for (String captura : capturasList) {
            System.out.printf("%s (%s peones)%n", captura, piezaPuntos.get(captura));
        }

        System.out.printf("Puntos totales: %s peones.", peonesTotales);

    }
}
