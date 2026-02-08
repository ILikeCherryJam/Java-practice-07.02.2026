import java.util.ArrayList;

public class Task7 {
    public static void main() {
        ArrayList<String> names = new ArrayList<>();
        names.add("Larry");
        names.add("Larry");
        names.add("Matt");
        names.add("Larry");
        names.add("Christopher");
        names.add("Larry");
        names.add("Larry");
        names.add("Larry");
        names.add("Bob");

        ArrayList<String> namesCopy = new ArrayList<>();
        for (String name : names) {
            if (!namesCopy.contains(name)) {
                namesCopy.add(name);
            }
        }
        System.out.println(namesCopy);
    }
}
