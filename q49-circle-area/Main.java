public class Main {
    public static void main(String[] args) {
        Circle c1 = new Circle(5.0);
        Circle c2 = new Circle(7.5);

        System.out.println("Circle 1 radius: " + c1.getRadius() + ", area: " + c1.calculateArea());
        System.out.println("Circle 2 radius: " + c2.getRadius() + ", area: " + c2.calculateArea());
    }
}
