import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int secret = new Random().nextInt(100) + 1; // 1 to 100
        int attempts = 0;
        int guess = 0;

        System.out.println("Guess a number from 1 to 100");

        while (guess != secret) {
            System.out.print("Your guess: ");
            if (!input.hasNextInt()) {
                if (!input.hasNext()) break; // no more input
                System.out.println("Please type a number.");
                input.next();
                continue;
            }
            guess = input.nextInt();
            attempts++;

            if (guess < secret) {
                System.out.println("Too low!");
            } else if (guess > secret) {
                System.out.println("Too high!");
            } else {
                System.out.println("Correct! Attempts: " + attempts);
            }
        }
        input.close();
    }
}
