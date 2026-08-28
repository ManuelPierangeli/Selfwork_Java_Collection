import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        List<Person> persons = new ArrayList<>(
                List.of(
                        new Person("Manuel", "Pierangeli", 29),
                        new Person("Luca", "Bianchi", 21),
                        new Person("Mario", "Verdi", 18),
                        new Person("Mirko", "Mirketti", 43),
                        new Person("Adamo", "Santissimo", 33)));

        Scanner scanner = new Scanner(System.in);

        System.out.println("Lista delle persone attuali.");

        for (Person p : persons) {
            System.out.println("- " + p.getName() + " " + p.getSurname() + " (" + p.getAge() + " anni)");
        }
        System.out.println("Digita il nome della persona da modificare:");

        String input = scanner.nextLine().trim();
        boolean trovato = false;

        // Usiamo il for-each che preferisci
        for (Person p : persons) {
            if (p.getName().equals(input)) {
                trovato = true;
                System.out.println("Persona trovata! Inserisci i nuovi dati.");

                System.out.println("Inserisci il nuovo nome:");
                p.setName(scanner.nextLine());

                System.out.println("Inserisci il nuovo cognome:");
                p.setSurname(scanner.nextLine());

                System.out.println("Inserisci la nuova età:");
                p.setAge(scanner.nextInt());
                scanner.nextLine();

                System.out.println("Persona aggiornata con successo!");
                break;
            }
        }

        if (!trovato) {
            System.out.println("La persona non è presente nell'elenco.");
        } else {
            System.out.println("LISTA PERSONE AGGIORNATA");
            for (Person p : persons) {
                System.out.println("- " + p.getName() + " " + p.getSurname() + " (" + p.getAge() + " anni)");
            }
        }

        scanner.close();
    }
}