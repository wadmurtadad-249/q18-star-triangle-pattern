public class CountAboveFifty {
    public static void main(String[] args) {
        int[] scores = {32, 55, 78, 49, 91, 50, 64};
        int count = 0;

        for (int score : scores) {
            if (score > 50) {
                count++;
            }
        }

        System.out.println("Values greater than 50: " + count);
    }
}
