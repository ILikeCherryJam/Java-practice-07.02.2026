import java.util.ArrayList;

public class Task6 {
    public static void main() {
        ArrayList<String> names = new ArrayList<>();
        names.add("Larry");
        names.add("Christopher");
        names.add("Bob");
        String longestName = "";

        for (String name : names) {
            if (name.length() > longestName.length()) {
                longestName = name;
            }
        }
        System.out.println(longestName);
    }
}
