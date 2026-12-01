
import java.util.Scanner;

class binary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get two binary numbers
        System.out.print("Enter first binary number: ");
        String b1 = sc.next();

        System.out.print("Enter second binary number: ");
        String b2 = sc.next();

        // Convert first binary number to decimal
        int n1 = 0;

        for (int i = 0; i < b1.length(); i++) {
            int digit = b1.charAt(i) - '0';
            n1 = n1 * 2 + digit;
        }

        // Convert second binary number to decimal
        int n2 = 0;

        for (int i = 0; i < b2.length(); i++) {
            int digit = b2.charAt(i) - '0';
            n2 = n2 * 2 + digit;
        }

        // Add both decimal numbers
        int sum = n1 + n2;

        // Convert decimal sum to octal
        String octal = "";

        while (sum > 0) {
            int remainder = sum % 8;
            octal = remainder + octal;
            sum = sum / 8;
        }

        // Handle zero result
        if (octal.equals("")) {
            octal = "0";
        }

        // Print final result
        System.out.println("Sum in octal: " + octal);

        sc.close();
    }
}

