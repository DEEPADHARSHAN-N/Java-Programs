
import java.util.Arrays;
import java.util.List;

public class fixed {

    public static List<String> resetShiftRoster(
            String[] roster, String defaultRole) {

        // Fill every position with default role
        Arrays.fill(roster, defaultRole);

        // Return fixed-size list backed by original array
        return Arrays.asList(roster);
    }

    public static void main(String[] args) {

        String[] roster = {"Manager", "Developer", "Tester"};

        List<String> list = resetShiftRoster(roster, "OPEN");

        System.out.println(list);

        // Modify existing element
        list.set(1, "Admin");

        System.out.println(Arrays.toString(roster));

        // Try adding new element
        try {
            list.add("Worker");
        }
        catch (UnsupportedOperationException e) {
            System.out.println("Cannot add new elements");
        }
    }
}
