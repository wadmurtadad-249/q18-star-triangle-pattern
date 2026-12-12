import java.util.Scanner;

public class DigitCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int original = sc.nextInt();

        int temp = original;
        int digits = 0;

        while (temp > 0) {
            temp = temp / 10;
            digits++;
        }

        System.out.println(original + " has " + digits + " digits.");
        sc.close();
    }
}
