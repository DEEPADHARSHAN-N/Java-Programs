
import java.util.Scanner;

public class wipro1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int ar[] = new int[n];

        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        int pairs = 0;

        for (int i = 0; i < n; i++) {
            if (ar[i] == -1) {
                continue;
            }

            for (int j = i + 1; j < n; j++) {
                if (ar[i] == ar[j]) {
                    pairs++;
                    ar[j] = -1;
                    break;
                }
            }

            ar[i] = -1;
        }

        System.out.println(pairs);

        sc.close();
    }
}
