public class Main {
    public static void main(String[] args) {
        Product p1 = new Product();
        p1.name = "Notebook";
        p1.price = 2.50;

        Product p2 = new Product();
        p2.name = "Pen";
        p2.price = 1.20;

        Product p3 = new Product();
        p3.name = "Backpack";
        p3.price = 35.00;

        Product[] products = {p1, p2, p3};

        for (Product item : products) {
            System.out.println(item.name + " - " + item.price);
        }
    }
}
