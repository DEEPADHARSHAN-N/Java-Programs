
public class Permissions {

    static final int ENTER = 1;
    static final int LOCK = 2;
    static final int GUEST = 4;
    static final int FREEZE = 8;

    // Grant a permission
    static int grant(int current, int flag) {
        return current | flag;
    }

    // Revoke a permission
    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    // Check whether a permission exists
    static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    // Toggle a permission
    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    // Display permissions as text
    static String describe(int current) {

        String result = "";

        if (has(current, ENTER)) {
            result += "ENTER";
        }

        if (has(current, LOCK)) {
            if (!result.isEmpty()) {
                result += "|";
            }
            result += "LOCK";
        }

        if (has(current, GUEST)) {
            if (!result.isEmpty()) {
                result += "|";
            }
            result += "GUEST";
        }

        if (has(current, FREEZE)) {
            if (!result.isEmpty()) {
                result += "|";
            }
            result += "FREEZE";
        }

        if (result.isEmpty()) {
            return "NONE";
        }

        return result;
    }

    public static void main(String[] args) {

        int permissions = 0;

        // Grant ENTER
        permissions = grant(permissions, ENTER);
        System.out.println(describe(permissions));

        // Grant GUEST
        permissions = grant(permissions, GUEST);
        System.out.println(describe(permissions));

        // Toggle LOCK
        permissions = toggle(permissions, LOCK);
        System.out.println(describe(permissions));

        // Revoke ENTER
        permissions = revoke(permissions, ENTER);
        System.out.println(describe(permissions));
    }
}
