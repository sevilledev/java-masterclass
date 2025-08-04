import java.util.Scanner;

public class InputCalculator {

    public static void inputThenPrintSumAndAverage() {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int count = 0;

        while(true) {
            String nextOne = sc.nextLine();

            try {
                int num = Integer.parseInt(nextOne);
                sum += num;
                count++;
            } catch (NumberFormatException nfe) {
                break;
            }
        }

        System.out.println("SUM = " + sum + " AVG = " + Math.round((double) sum / count));
    }
}