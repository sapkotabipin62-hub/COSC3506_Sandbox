public class AdvancedCalculator {

    // ---------------- POWER ----------------
    public double power(double base, int exponent) {

        // FIX: prevent invalid case (0 raised to negative exponent)
        if (base == 0 && exponent < 0) {
            throw new IllegalArgumentException("0 cannot have negative exponent");
        }

        return Math.pow(base, exponent);
    }

    // ---------------- SQUARE ROOT ----------------
    public double squareRoot(double n) {

        // FIX: prevent square root of negative number
        if (n < 0) {
            throw new IllegalArgumentException("Cannot take square root of negative number");
        }

        return Math.sqrt(n);
    }

    // ---------------- IS PRIME ----------------
    public boolean isPrime(int n) {

        // FIX: handle numbers less than or equal to 1
        if (n <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    // ---------------- FACTORIAL ----------------
    public long factorial(int n) {

        // FIX: prevent negative factorial
        if (n < 0) {
            throw new IllegalArgumentException("Negative factorial not allowed");
        }

        long result = 1;

        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }
}
