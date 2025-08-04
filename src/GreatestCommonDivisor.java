public class GreatestCommonDivisor {

    public static int getGreatestCommonDivisor(int a, int b) {
        if (a < 10 || b < 10) return -1;

        int divisor = (a > b) ? b : a;

        while (a % divisor != 0 || b % divisor != 0) {
            divisor -= 1;
        }

        return divisor;
    }
}