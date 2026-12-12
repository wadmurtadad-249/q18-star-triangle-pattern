import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int total = 0;

        System.out.print("Enter a number (0 to stop): ");
        int number = input.nextInt();

        while (number != 0) {
            total += number;
            System.out.print("Enter a number (0 to stop): ");
            number = input.nextInt();
        }

        System.out.println("Total sum: " + total);
        input.close();
    }
}
