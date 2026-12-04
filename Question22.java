import java.util.Scanner;

public class Question22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;

        System.out.print("Enter a number (0 to stop): ");
        int num = scanner.nextInt();

        while (num != 0) {
            sum += num;
            System.out.print("Enter a number (0 to stop): ");
            num = scanner.nextInt();
        }

        System.out.println("Total sum: " + sum);

        scanner.close();
    }
}
