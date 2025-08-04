public class NumberToWords {

    public static void numberToWords(int num) {
        if (num < 0) System.out.println("Invalid Value");
        if (num == 0) System.out.println("Zero");

        int reversedNum = reverse(num);
        int zeroCount = getDigitCount(num) - getDigitCount(reversedNum);

        StringBuilder word = new StringBuilder();

        while (reversedNum > 0) {
            int digit = reversedNum % 10;

            String digitName = switch (digit) {
                case 0 -> "Zero";
                case 1 -> "One";
                case 2 -> "Two";
                case 3 -> "Three";
                case 4 -> "Four";
                case 5 -> "Five";
                case 6 -> "Six";
                case 7 -> "Seven";
                case 8 -> "Eight";
                case 9 -> "Nine";
                default -> throw new IllegalArgumentException("Invalid digit: " + digit);
            };

            word.append(digitName).append(" ");
            reversedNum /= 10;
        }

        for(int i = 0; i < zeroCount; i++) {
            word.append("Zero").append(" ");
        }

        System.out.println(word);
    }

    public static int reverse(int num) {
        int reversed = 0;
        while (num != 0) {
            reversed = reversed * 10 + num % 10;
            num /= 10;
        }

        return reversed;
    }

    public static int getDigitCount(int num) {
        if (num < 0) return -1;
        if (num == 0) return 1;

        int count = 0;

        while(num != 0) {
            count++;
            num /= 10;
        }

        return count;
    }
}