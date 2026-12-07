public class wipro4 {

    public static void main(String[] args) {

        int limit = 20;

        for (int m = 2; m * m <= limit; m++) {

            for (int n = 1; n < m; n++) {

                int a = m * m - n * n;
                int b = 2 * m * n;
                int c = m * m + n * n;

                if (c <= limit) {
                    System.out.println(a + " " + b + " " + c);
                }
            }
        }
    }
}