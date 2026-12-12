public class ArraySum {
    public static void main(String[] args) {
        int[] values = {10, 25, 15, 30, 20};
        int sum = 0;

        for (int v : values) {
            sum += v;
        }

        System.out.println("Sum of array values: " + sum);
    }
}
