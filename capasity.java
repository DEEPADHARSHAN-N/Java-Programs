
import java.util.Arrays;

class Event {

    String name;

    Event(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }
}

public class capasity {

    public static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException(
                "New capacity cannot be smaller");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] events = {
            new Event("Login"),
            new Event("Logout")
        };

        Event[] expanded = growQueue(events, 5);

        System.out.println(Arrays.toString(expanded));
    }
}
