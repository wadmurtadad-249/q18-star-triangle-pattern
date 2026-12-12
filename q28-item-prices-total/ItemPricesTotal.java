import java.util.Scanner;

public class ItemPricesTotal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double price;
        double total = 0;

        do {
            System.out.print("Enter item price (-1 to finish): ");
            price = input.nextDouble();
            if (price != -1) {
                total += price;
            }
        } while (price != -1);

        System.out.println("Total price: " + total);
        input.close();
    }
}
