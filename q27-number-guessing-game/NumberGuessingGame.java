import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int secretNumber = 37;
        int guess = 0;

        while (guess != secretNumber) {
            System.out.print("Guess the secret number: ");
            guess = scanner.nextInt();

            if (guess > secretNumber) {
                System.out.println("Too high.");
            } else if (guess < secretNumber) {
                System.out.println("Too low.");
            } else {
                System.out.println("You got it!");
            }
        }

        scanner.close();
    }
}import java.util.Scanner;
