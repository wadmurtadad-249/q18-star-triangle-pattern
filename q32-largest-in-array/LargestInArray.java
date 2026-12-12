public class LargestInArray {
    public static void main(String[] args) {
        int[] nums = {14, 62, 29, 85, 41, 73};
        int largest = nums[0];

        for (int n : nums) {
            if (n > largest) {
                largest = n;
            }
        }

        System.out.println("Largest value: " + largest);
    }
}
