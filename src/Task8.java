import java.util.ArrayList;

public class Task8 {
    public static void main() {
        ArrayList<String> actions = new ArrayList<>();
        actions.add("click");
        actions.add("click");
        actions.add("open Steam");
        actions.add("close Steam");
        actions.add("click");
        actions.add("click");
        actions.add("click");
        actions.add("open tab");
        actions.add("close tab");
        printLastActions(actions, 7);

    }

    public static void printLastActions(ArrayList<String> actions, int limit) {
        for (int i = 0; i < limit; i++) {
            System.out.println(actions.get(i));
        }
    }
}
