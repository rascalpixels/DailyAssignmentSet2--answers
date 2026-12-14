import java.util.Scanner;

public class Question27 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int secretNumber = 42;
        int guess;

        System.out.println("Guess the secret number!");

        do {
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            if (guess > secretNumber) {
                System.out.println("Too high! Try again.");
            } else if (guess < secretNumber) {
                System.out.println("Too low! Try again.");
            }
        } while (guess != secretNumber);

        System.out.println("Congratulations! You guessed the secret number: " + secretNumber);
        scanner.close();
    }
}
