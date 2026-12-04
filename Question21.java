import java.util.Scanner;

public class Question21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int num = scanner.nextInt();

        if (num < 0) {
            System.out.println("Please enter a positive number.");
        } else {
            while (num >= 0) {
                System.out.println(num);
                num--;
            }
        }

        scanner.close();
    }
}
