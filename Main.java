import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Random rand = new Random();
            int secretNumber = rand.nextInt(10) + 1;
            
            int numberOfAttempts = 0;
            int maxTries = 5;
            boolean hasWon = false;

            System.out.println("I'm thinking of a number between 1 and 10. You have 5 tries!");

            while (numberOfAttempts < maxTries) {
                System.out.print("Enter your guess: ");
                int userInput = sc.nextInt();
                numberOfAttempts++;

                if (userInput == secretNumber) {
                    System.out.println("Congratulations! You guessed it in " + numberOfAttempts + " tries!");
                    hasWon = true;
                    break;
                } else if (userInput > secretNumber) {
                    System.out.println("Too high! Try again.");
                } else {
                    System.out.println("Too low! Try again.");
                }
                
                if (!hasWon) {
                    System.out.println("Attempts left: " + (maxTries - numberOfAttempts));
                }
            }

            if (!hasWon) {
                System.out.println("Game Over! The number was: " + secretNumber);
            }
        }
    }
}