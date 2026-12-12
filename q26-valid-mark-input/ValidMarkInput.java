import java.util.Scanner;

public class ValidMarkInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mark;

        do {
            System.out.print("Enter a mark between 0 and 100: ");
            mark = sc.nextInt();
            if (mark < 0 || mark > 100) {
                System.out.println("Invalid mark. Please try again.");
            }
        } while (mark < 0 || mark > 100);

        System.out.println("Valid mark recorded: " + mark);
        sc.close();
    }
}
