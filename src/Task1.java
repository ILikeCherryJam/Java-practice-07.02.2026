import java.util.ArrayList;

public class Task1 {
    static void main() {
        ArrayList<String> names = new ArrayList<>();
        names.add("Larry");
        names.add("Barry");
        names.add("Terry");
        names.add("Rob");
        names.add("Bob");
        names.add("John");
        names.add("Christopher");
        System.out.println(names);

        names.removeIf(name -> name.length() < 4);

        System.out.println(names);
    }
}
