public class NumberPalindrome {

    public static boolean isPalindrome(int num) {
        int num1 = num;
        int num2 = 0;

        while (num != 0) {
            num2 = num2 * 10 + num % 10;
            num /= 10;
        }

        System.out.println(num1 + " reversed is " + num2);
        return num1 == num2;
    }
}