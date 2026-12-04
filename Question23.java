import java.util.Scanner;

public class Question23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        while (!password.equals("Java123")) {
            System.out.println("Incorrect password. Try again.");
            System.out.print("Enter password: ");
            password = scanner.nextLine();
        }

        System.out.println("Access granted!");

        scanner.close();
    }
}
