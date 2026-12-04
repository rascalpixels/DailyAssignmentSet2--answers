import java.util.Scanner;

public class Question24 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int num = scanner.nextInt();

        if (num <= 0) {
            System.out.println("Please enter a positive integer greater than 0.");
        } else {
            int original = num;
            int digits = 0;

            while (num > 0) {
                num /= 10;
                digits++;
            }

            System.out.println(original + " has " + digits + " digits.");
        }

        scanner.close();
    }
}
