import java.util.Scanner;

public class Question28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double price;
        double total = 0.0;

        System.out.println("Enter item prices (enter -1 to stop):");

        do {
            System.out.print("Price: ");
            price = scanner.nextDouble();

            if (price != -1) {
                total += price;
            }
        } while (price != -1);

        System.out.printf("Total price: %.2f%n", total);
        scanner.close();
    }
}
