import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {

        List<String> listaConDuplicati = new ArrayList<>(
                List.of("Mela", "Banana", "Mela", "Arancia", "Banana", "Pira"));

        System.out.println("Lista originale: " + listaConDuplicati);

        List<String> listaSenzaDuplicati = new ArrayList<>(new LinkedHashSet<>(listaConDuplicati));

        System.out.println("Lista senza duplicati: " + listaSenzaDuplicati);
    }
}
