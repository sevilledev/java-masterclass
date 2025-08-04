public class PlayingCat {

    public static boolean isCatPlaying(boolean isSummer, int temperature) {
        if (25 <= temperature && temperature <= 35) return true;
        return isSummer && (25 <= temperature && temperature <= 45);
    }
}