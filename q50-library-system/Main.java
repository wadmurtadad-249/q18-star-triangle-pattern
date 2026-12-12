public class Main {
    public static void main(String[] args) {
        Book[] library = {
            new Book("Intro to Java"),
            new Book("Data Structures"),
            new Book("Computer Networks")
        };

        System.out.println("Before borrowing:");
        for (Book b : library) {
            System.out.println(b.getTitle() + " - Available: " + b.isAvailable());
        }

        library[1].borrowBook();

        System.out.println("After borrowing:");
        for (Book b : library) {
            System.out.println(b.getTitle() + " - Available: " + b.isAvailable());
        }
    }
}
