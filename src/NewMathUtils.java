public class NewMathUtils {
    /**
     * Returns the greater of two integers.
     *
     * @param a the first integer
     * @param b the second integer
     * @return the maximum value between {@code a} and {@code b
     */
    public static int max(int a, int b) {
        if (a > b) return a;
        return b;
    }
    /**
     * Divides one integer by another.
     *
     * @param a the dividend
     * @param b the divisor
     * @return the result of {@code a / b}
     * @throws IllegalArgumentException if {@code b == 0}
     */
    public static int divide(int a, int b) {
        if (b== 0) {
            throw new IllegalArgumentException("Divider must not be zero");
        }
        return a / b;
    }
}
