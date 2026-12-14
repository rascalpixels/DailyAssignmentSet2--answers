public class Question50 {
    public static void main(String[] args) {
        Book[] library = {
            new Book("Clean Code"),
            new Book("Effective Java"),
            new Book("Design Patterns")
        };

        System.out.println("--- Before Borrowing ---");
        for (Book b : library) {
            System.out.println(b.getTitle() + " - Available: " + b.isAvailable());
        }

        System.out.println();
        library[1].borrowBook();

        System.out.println("\n--- After Borrowing ---");
        for (Book b : library) {
            System.out.println(b.getTitle() + " - Available: " + b.isAvailable());
        }
    }
}
