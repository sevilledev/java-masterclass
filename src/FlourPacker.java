public class FlourPacker {

    public static boolean canPack(int bigCount, int smallCount, int goal) {
        if (bigCount < 0 || smallCount < 0 || goal < 0) return false;

        int totalBigWeight = bigCount * 5;

        if (totalBigWeight >= goal) {
            int remaining = goal % 5;
            return smallCount >= remaining;
        } else return smallCount >= goal - totalBigWeight;
    }
}