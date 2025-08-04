public class PerfectNumber {

    public static boolean isPerfectNumber(int num) {
        if (num < 1) return false;

        int divisor = 1;
        int sumDivisors = 0;

        while (divisor <= num / 2) {
            if (num % divisor == 0) sumDivisors += divisor;
            divisor++;
        }

        return sumDivisors == num;
    }
}