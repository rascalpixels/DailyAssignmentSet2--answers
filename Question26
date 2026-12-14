import java.util.Scanner;

public class Question26 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int mark;

        do {
            System.out.print("Enter a mark (0 - 100): ");
            mark = scanner.nextInt();

            if (mark < 0 || mark > 100) {
                System.out.println("Invalid mark. Please enter a value between 0 and 100.");
            }
        } while (mark < 0 || mark > 100);

        System.out.println("Valid mark entered: " + mark);
        scanner.close();
    }
}
