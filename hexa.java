import java.util.Scanner;

class hexa {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get two hexadecimal numbers
        System.out.print("Enter first hexadecimal number: ");
        String h1 = sc.next();

        System.out.print("Enter second hexadecimal number: ");
        String h2 = sc.next();

        // Convert first hexadecimal number to decimal
        int n1 = 0;

        for (int i = 0; i < h1.length(); i++) {

            char ch = h1.charAt(i);
            int digit;

            if (ch >= '0' && ch <= '9') {
                digit = ch - '0';
            } else if (ch >= 'A' && ch <= 'F') {
                digit = ch - 'A' + 10;
            } else if (ch >= 'a' && ch <= 'f') {
                digit = ch - 'a' + 10;
            } else {
                System.out.println("Invalid hexadecimal number");
                return;
            }

            n1 = n1 * 16 + digit;
        }

        // Convert second hexadecimal number to decimal
        int n2 = 0;

        for (int i = 0; i < h2.length(); i++) {

            char ch = h2.charAt(i);
            int digit;

            if (ch >= '0' && ch <= '9') {
                digit = ch - '0';
            } else if (ch >= 'A' && ch <= 'F') {
                digit = ch - 'A' + 10;
            } else if (ch >= 'a' && ch <= 'f') {
                digit = ch - 'a' + 10;
            } else {
                System.out.println("Invalid hexadecimal number");
                return;
            }

            n2 = n2 * 16 + digit;
        }

        // Subtract both decimal values
        int result = n1 - n2;

        // Print decimal result
        System.out.println("Decimal result: " + result);

        sc.close();
    }
}
