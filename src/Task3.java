import java.util.ArrayList;

public class Task3 {
    public static void main() {
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(2);
        nums.add(3);
        nums.add(4);

        ArrayList<String> names = new ArrayList<>();
        names.add("Larry");
        names.add("Bob");

        ArrayList<Object> dump = new ArrayList<>();
        dump.addAll(nums);
        dump.addAll(names);
        System.out.println(dump);
        for (Object obj : dump) {
            if (obj instanceof Integer num) {
                System.out.println(num);
            } else if (obj instanceof String name) {
                System.out.println(name);
            }
        }
    }
}
