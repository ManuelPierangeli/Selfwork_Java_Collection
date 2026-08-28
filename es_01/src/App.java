import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {

        List<Person> person = new ArrayList<>(
                List.of(
                        new Person("Manuel", "Pierangeli", 29),
                        new Person("Luca", "Bianchi", 21),
                        new Person("Mario", "Verdi", 18),
                        new Person("Mirko", "Mirketti", 43),
                        new Person("Adamo", "Santissimo", 33)));

        List<Person> person2 = new ArrayList<>();

        for (Person p : person) {
            if (p.getAge() > 25) {
                person2.add(new Person(p.getName(), p.getSurname(), p.getAge()));
            }
        }

        Iterator<Person> it = person2.iterator();

        while (it.hasNext()) {
            Person p = it.next();
            System.out.println("Seconda lista con soli i maggiori di 25 anni.");
            System.out.println(p.getName() + " " + p.getSurname() + " " + p.getAge());
        }

    }
}
