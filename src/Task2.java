import java.util.ArrayList;

public class Task2 {

    static void main() {
        ArrayList<String> roles = new ArrayList<>();
        roles.add("user");
        roles.add("user");
        roles.add("aboba");
        roles.add("user");
        roles.add("user");
        roles.add("guest");
        roles.add("user");
        roles.add("admin");
        int count = 0;

        System.out.println(roles);
        for (String role : roles) {
            if (role.equals("user")) {
                count++;
            }
        }
        System.out.println(count);
    }
}
