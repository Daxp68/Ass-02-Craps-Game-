// CrapsGame.java
// Ass_02 Craps Game
import java.util.Random;
import java.util.Scanner;

public class CrapsGame {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();
        String playAgain;

        System.out.println("Welcome to the Craps Game!");

        do {
            int die1 = rnd.nextInt(6) + 1;
            int die2 = rnd.nextInt(6) + 1;
            int sum = die1 + die2;

            System.out.println("\nInitial Roll:");
            System.out.println("Die 1: " + die1 + "  Die 2: " + die2 + "  Sum: " + sum);

            // Check initial roll
            if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("Craps! You crapped out and lost.");
            } else if (sum == 7 || sum == 11) {
                System.out.println("Natural! You win!");
            } else {
                int point = sum;
                System.out.println("The point is now " + point + ". Roll again to try to make your point.");

                boolean continueRolling = true;
                while (continueRolling) {
                    die1 = rnd.nextInt(6) + 1;
                    die2 = rnd.nextInt(6) + 1;
                    sum = die1 + die2;

                    System.out.println("\nRolling...");
                    System.out.println("Die 1: " + die1 + "  Die 2: " + die2 + "  Sum: " + sum);

                    if (sum == point) {
                        System.out.println("You made your point! You win!");
                        continueRolling = false;
                    } else if (sum == 7) {
                        System.out.println("Seven rolled! You lose.");
                        continueRolling = false;
                    } else {
                        System.out.println("Trying for point...");
                    }
                }
            }

            System.out.print("\nDo you want to play again? (y to continue): ");
            playAgain = in.nextLine().trim().toLowerCase();
        } while (playAgain.equals("y"));

        System.out.println("\nThanks for playing Craps. Goodbye!");
        in.close();
    }
}
