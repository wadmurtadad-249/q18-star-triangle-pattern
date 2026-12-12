import java.util.Scanner;

public class CountdownToZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int num = sc.nextInt();

        while (num >= 0) {
            System.out.println(num);
            num--;
        }

        sc.close();
    }
}
