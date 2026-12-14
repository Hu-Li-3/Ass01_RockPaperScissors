import java.util.Scanner;

public class RPS {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int player1Wins = 0;
        int player2Wins = 0;
        int ties = 0;
        int round = 0;

        String playAgain;

        do {
            round++;

            System.out.println("\n=== Round " + round + " ===");

            // Player 1 input
            System.out.print("Player 1, enter Rock, Paper, or Scissors / rps: ");
            String player1 = in.nextLine();

            // Validate Player 1 input
            while (!isValidChoice(player1)) {
                System.out.println("Invalid choice! Please try again.");
                System.out.print("Player 1, enter Rock, Paper, or Scissors / rps: ");
                player1 = in.nextLine();
            }

            // Player 2 input
            System.out.print("Player 2, enter Rock, Paper, or Scissors / rps: ");
            String player2 = in.nextLine();

            // Validate Player 2 input
            while (!isValidChoice(player2)) {
                System.out.println("Invalid choice! Please try again.");
                System.out.print("Player 2, enter Rock, Paper, or Scissors / rps: ");
                player2 = in.nextLine();
            }

            // Normalize choices
            player1 = normalizeChoice(player1);
            player2 = normalizeChoice(player2);

            // Tie
            if (player1.equals(player2)) {

                System.out.println("It's a tie!");
                ties++;

            }

            // Player 1 wins
            else if ((player1.equals("r") && player2.equals("s")) ||
                    (player1.equals("p") && player2.equals("r")) ||
                    (player1.equals("s") && player2.equals("p"))) {

                // Display winning phrase
                displayWinningPhrase(player1, player2);

                System.out.println("Player 1 wins this round!");
                player1Wins++;

            }

            // Player 2 wins
            else {

                // Display winning phrase
                displayWinningPhrase(player1, player2);

                System.out.println("Player 2 wins this round!");
                player2Wins++;

            }

            // Scoreboard
            System.out.println("\n--- Scoreboard ---");
            System.out.println("Rounds Played: " + round);
            System.out.println("Player 1 Wins: " + player1Wins);
            System.out.println("Player 2 Wins: " + player2Wins);
            System.out.println("Ties: " + ties);

            // Play again
            System.out.print("\nPlay again? [Y/N]: ");
            playAgain = in.nextLine();

            // Validate play again input
            while (!playAgain.equalsIgnoreCase("Y") &&
                    !playAgain.equalsIgnoreCase("N")) {

                System.out.println("Invalid choice! Enter Y or N.");
                System.out.print("Play again? [Y/N]: ");
                playAgain = in.nextLine();
            }

        } while (playAgain.equalsIgnoreCase("Y"));

        // Final Results
        System.out.println("\n=== Final Results ===");
        System.out.println("Rounds Played: " + round);
        System.out.println("Player 1 Wins: " + player1Wins);
        System.out.println("Player 2 Wins: " + player2Wins);
        System.out.println("Ties: " + ties);

        if (player1Wins > player2Wins) {
            System.out.println("Overall Winner: Player 1!");
        }
        else if (player2Wins > player1Wins) {
            System.out.println("Overall Winner: Player 2!");
        }
        else {
            System.out.println("Overall Result: It's a tie!");
        }

        System.out.println("Thanks for playing!");

        in.close();
    }

    // Validates the player's choice
    public static boolean isValidChoice(String choice) {

        return choice.equalsIgnoreCase("rock") ||
                choice.equalsIgnoreCase("r") ||
                choice.equalsIgnoreCase("paper") ||
                choice.equalsIgnoreCase("p") ||
                choice.equalsIgnoreCase("scissors") ||
                choice.equalsIgnoreCase("s");
    }

    // Converts full words into single letters
    public static String normalizeChoice(String choice) {

        if (choice.equalsIgnoreCase("rock")) {
            return "r";
        }
        else if (choice.equalsIgnoreCase("paper")) {
            return "p";
        }
        else if (choice.equalsIgnoreCase("scissors")) {
            return "s";
        }

        return choice.toLowerCase();
    }

    // Displays the winning phrase
    public static void displayWinningPhrase(String player1, String player2) {

        if ((player1.equals("r") && player2.equals("s")) ||
                (player1.equals("s") && player2.equals("r"))) {

            System.out.println("Rock breaks Scissors!");

        }
        else if ((player1.equals("p") && player2.equals("r")) ||
                (player1.equals("r") && player2.equals("p"))) {

            System.out.println("Paper covers Rock!");

        }
        else if ((player1.equals("s") && player2.equals("p")) ||
                (player1.equals("p") && player2.equals("s"))) {

            System.out.println("Scissors cuts Paper!");

        }
    }
}