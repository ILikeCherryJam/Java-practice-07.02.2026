import java.util.ArrayList;

public class Task5 {
    public static void main() {
        ArrayList<String> roles = new ArrayList<>();
        roles.add("admin");
        roles.add("guest");
        roles.add("user");
        roles.add("user");
        roles.add("guest");
        roles.add("client");
        roles.add("admin");
        roles.add("user");
        System.out.println(roles);

        for (int i = 0; i < roles.size(); i++) {
            if (roles.get(i).equals("user")) {
                roles.set(i, "client");
            }
            System.out.println(roles.get(i));
        }
    }
}
