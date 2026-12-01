class powerseries2 {

    int x, n;

    // Parameterized constructor
    powerseries2(int a, int b) {
        x = a;
        n = b;
    }

    void display() {
        double sum = 0;

        for (int i = 1; i <= n; i++) {
            double term = 1.0 / Math.pow(x, i);

            System.out.print("1/" + x + "^" + i);

            if (i < n) {
                System.out.print(" + ");
            }

            sum = sum + term;
        }

        System.out.println("\nSum = " + sum);
    }

    public static void main(String[] args) {

        powerseries2 s1 = new powerseries2(2, 4);

        s1.display();
    }
}
