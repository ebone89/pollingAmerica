package americanPoll;

import java.util.Scanner;

class AmericanPoll {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int[] votes = new int[10];
        char runAgain;

        // Do/While loop - allows the user to run the poll multiple times
        do {
            // Display the poll question and choices
            System.out.println("\n========================================");
            System.out.println("   AMERICAN ISSUES POLL");
            System.out.println("========================================");
            System.out.println("What is the most important issue facing");
            System.out.println("America today?\n");
            System.out.println("  1. Economy / Jobs");
            System.out.println("  2. Healthcare");
            System.out.println("  3. Education");
            System.out.println("  4. Immigration");
            System.out.println("  5. National Security / Defense");
            System.out.println("  6. Climate / Environment");
            System.out.println("========================================\n");

            // For loop - collects 10 votes from the user
            for (int i = 0; i < votes.length; i++) {
                int choice = 0;

                // Input validation - only accept 1 through 6
                while (choice < 1 || choice > 6) {
                    System.out.print("Voter " + (i + 1) + ", enter your choice (1-6): ");
                    choice = scanner.nextInt();

                    if (choice < 1 || choice > 6) {
                        System.out.println("Invalid choice. Please enter a number between 1 and 6.");
                    }
                }
                votes[i] = choice;
            }

            // Tally the votes for each issue
            int[] tally = new int[6];
            for (int vote : votes) {
                tally[vote - 1]++;
            }

            // Issue labels
            String[] issues = {
                    "Economy / Jobs           ",
                    "Healthcare               ",
                    "Education                ",
                    "Immigration              ",
                    "National Security / Def. ",
                    "Climate / Environment    "
            };

            // Display results using a while loop
            System.out.println("\n========================================");
            System.out.println("   POLL RESULTS");
            System.out.println("========================================\n");

            int index = 0;
            int maxVotes = 0;
            int winnerIndex = 0;

            // While loop - outputs the results to the screen
            while (index < tally.length) {
                System.out.print(issues[index]);

// Fixed-width vote label so the | lines up
                System.out.printf(" (%2d votes) | ", tally[index]);

// Stars always come last
                int stars = 0;
                while (stars < tally[index]) {
                    System.out.print("*");
                    stars++;
                }

                System.out.println();


                // Track the winner
                if (tally[index] > maxVotes) {
                    maxVotes = tally[index];
                    winnerIndex = index;
                }
                index++;
            }

            System.out.println("\n========================================");
            System.out.println("WINNER: " + issues[winnerIndex].trim() + " with " + maxVotes + " votes!");
            System.out.println("========================================");

            // Ask if the user wants to run the poll again
            System.out.print("\nWould you like to run another poll? (y/n): ");
            runAgain = scanner.next().charAt(0);

        } while (runAgain == 'y' || runAgain == 'Y');

        System.out.println("\nThank you for participating in the poll!");
        scanner.close();
    }
}
