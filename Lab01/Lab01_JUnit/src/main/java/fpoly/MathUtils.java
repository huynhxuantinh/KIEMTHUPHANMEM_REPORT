package fpoly;

public class MathUtils {
    public boolean isPrime(int n) {
        if (n < 2) return false;
        for (int divisor = 2; divisor <= n / divisor; divisor++) {
            if (n % divisor == 0) return false;
        }
        return true;
    }

    public int max(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }
}
