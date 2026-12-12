import java.util.Scanner;

public class PasswordChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String entered = "";

        while (!entered.equals("Java123")) {
            System.out.print("Enter password: ");
            entered = scanner.nextLine();
            if (!entered.equals("Java123")) {
                System.out.println("Wrong password, try again.");
            }
        }

        System.out.println("Access granted.");
        scanner.close();
    }
}
