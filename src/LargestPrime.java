public class LargestPrime {

    public static int getLargestPrime(int num) {
        if (num <= 1) return -1;

        int largestPrime = -1;


        for (int i = 2; i * i <= num; i++) {
            if (num % i != 0) continue;

            largestPrime = i;

            while (num % i == 0) {
                num /= i;
            }
        }

        return Math.max(num, largestPrime);
    }
}