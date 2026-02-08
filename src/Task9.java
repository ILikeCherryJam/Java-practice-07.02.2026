import java.util.ArrayList;

public class Task9 {
    public static void main() {
        ArrayList<String> users = new ArrayList<>();
        users.add("Larry");
        users.add("Dima");
        users.add("Chorus");
        users.add("Adil");
        users.add("Christopher");
        users.add("Bob");

        ArrayList<String> blacklist = new ArrayList<>();
        blacklist.add("Chorus");
        blacklist.add("Dima");
        blacklist.add("Adil");

        System.out.println(users);
        users.removeAll(blacklist);
        System.out.println(users);
    }
}
