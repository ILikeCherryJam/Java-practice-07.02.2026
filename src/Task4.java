import java.util.ArrayList;

public class Task4 {

    public static void main() {
        ArrayList<String> names = new ArrayList<>();
        names.add("Larry");
        names.add("Barry");
        names.add("Victoria");
        names.add("Christopher");
        names.add("Sergey");
        names.add("Bob");
        names.add("Rob");
        System.out.println(names);

        for (String name : names) {
            if (name.length() > 5) {
                System.out.println(name);
            }
        }
    }
}
