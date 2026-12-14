public class Question45 {
    public static void main(String[] args) {
        Product[] products = {
            new Product("Laptop", 999.99),
            new Product("Mouse", 25.50),
            new Product("Keyboard", 75.00)
        };

        for (Product p : products) {
            System.out.printf("%s: $%.2f%n", p.name, p.price);
        }
    }
}
