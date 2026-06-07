import java.util.Random;
import java.util.Scanner;

public class NUMBERGAME {
    public static void main(String[] args) {
        Random random = new Random();
        int target = random.nextInt(100) + 1; // 1 to 100
        Scanner scanner = new Scanner(System.in);

        System.out.println("Guess the number between 1 and 100.");

        while (true) {
            System.out.print("Enter your guess: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid integer.");
                scanner.next();
                continue;
            }

            int guess = scanner.nextInt();
            if (guess < 1 || guess > 100) {
                System.out.println("Guess must be between 1 and 100.");
                continue;
            }

            if (guess < target) {
                System.out.println("Too low. Try again.");
            } else if (guess > target) {
                System.out.println("Too high. Try again.");
            } else {
                System.out.println("Correct! You guessed the number.");
                break;
            }
        }

        scanner.close();
    }
}
