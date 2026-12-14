
import java.util.Arrays;

public class bulk {

    public static double[] computeDailyBalances(
            double initialCapital, double[] factors) {

        // Copy factors to avoid modifying original array
        double[] balances = Arrays.copyOf(factors, factors.length);

        // Calculate cumulative multiplication
        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        // Multiply each result by initial capital
        Arrays.setAll(balances, i -> balances[i] * initialCapital);

        // Validate that all balances are finite
        boolean valid = Arrays.stream(balances)
                              .allMatch(Double::isFinite);

        if (!valid) {
            throw new ArithmeticException("Invalid balance");
        }

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 1000;

        double[] factors = {1.01, 0.99, 1.02};

        double[] result = computeDailyBalances(initialCapital, factors);

        System.out.println(Arrays.toString(result));
    }
}
