import java.util.Random;
import java.util.Scanner;

class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println(" Welcome to the Number Guessing Game!");
        System.out.print("How many rounds would you like to play? ");
        int rounds = sc.nextInt();

        int totalScore = 0; 

        for (int round = 1; round <= rounds; round++) {
            int numberToGuess = rand.nextInt(100) + 1; 
            int maxAttempts = 5; 
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\n🔹 Round " + round + " begins!");
            System.out.println("I have chosen a number between 1 and 100. You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int userGuess = sc.nextInt();
                attempts++;

                if (userGuess < numberToGuess) {
                    System.out.println("Too low!");
                } else if (userGuess > numberToGuess) {
                    System.out.println("Too high!");
                } else {
                    System.out.println(" Correct! You guessed it in " + attempts + " attempts.");
                    guessedCorrectly = true;
                    break;
                }
            }

            
            if (guessedCorrectly) {
                int points = (maxAttempts - attempts + 1) * 10; 
                System.out.println(" You earned " + points + " points this round.");
                totalScore += points;
            } else {
                System.out.println(" You ran out of attempts! The correct number was: " + numberToGuess);
            }

            System.out.println(" Current Total Score: " + totalScore);
        }

        System.out.println("\n Game Over!");
        System.out.println("Your Final Score after " + rounds + " rounds: " + totalScore);

        sc.close();
    }
}

