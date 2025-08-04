public class Main {
    public static void main(String[] args) {
//        int highScore = calculateHighScorePosition(1500);
//        displayHighScorePosition("Alice", highScore);
//
//        highScore = calculateHighScorePosition(1000);
//        displayHighScorePosition("Bob", highScore);
//
//        highScore = calculateHighScorePosition(500);
//        displayHighScorePosition("Charlie", highScore);
//
//        highScore = calculateHighScorePosition(25);
//        displayHighScorePosition("Dave", highScore);

        NumberPalindrome.isPalindrome(121);
    }

    public static void displayHighScorePosition(String name, int position) {
        System.out.println(name + " managed to get into position " + position + " on the high score list.");
    }

    public static int calculateHighScorePosition(int score) {
        int pos = 4;

        if (score >= 1000) {
            pos = 1;
        } else if (score >= 500) {
            pos = 2;
        } else if (score >= 100) {
            pos = 3;
        }

        return pos;
    }
}
