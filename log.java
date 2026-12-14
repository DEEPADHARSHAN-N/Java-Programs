
import java.util.Arrays;

public class log {

    public static double[] extractWindow(double[] samples, int start, int end) {

        // Validate start and end
        if (start < 0 || start > end) {
            throw new IllegalArgumentException("Invalid range");
        }

        // Extract elements and pad missing positions with 0.0
        return Arrays.copyOfRange(samples, start, end);
    }

    public static void main(String[] args) {

        double[] samples = {10.5, 20.5, 30.5, 40.5};

        double[] result = extractWindow(samples, 1, 6);

        System.out.println(Arrays.toString(result));
    }
}

