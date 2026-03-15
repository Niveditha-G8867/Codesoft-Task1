import java.util.Random;
import java.util.Scanner;

public class GuessGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        String choice;

        do {
            int targetNumber = random.nextInt(100) + 1; 
            int userGuess;
            int tryCount = 0;
            int limit = 5;

            System.out.println("Guess a number between 1 and 100");
            System.out.println("You get " + limit + " chances.");

            while (tryCount < limit) {

                System.out.print("Enter your number: ");
                userGuess = sc.nextInt();
                tryCount++;

                if (userGuess == targetNumber) {
                    System.out.println("Right guess! You found it in " + tryCount + " tries.");
                    totalScore++;
                    break;
                } 
                else if (userGuess < targetNumber) {
                    System.out.println("Your guess is too small!");
                } 
                else {
                    System.out.println("Your guess is too big!");
                }

                if (tryCount == limit) {
                    System.out.println("No attempts left! The correct number was: " + targetNumber);
                }
            }

            System.out.println("Score so far: " + totalScore);

            System.out.print("Play again? (yes/no): ");
            choice = sc.next();

        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("Game finished. Final Score: " + totalScore);
        sc.close();
    }
}
