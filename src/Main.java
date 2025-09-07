import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean playAgain = true;

        while (playAgain) {
            System.out.println("Welcome to 'Escape the Haunted House'!");
            System.out.println("It's a stormy night. You enter an old haunted house to escape the rain...");
            System.out.println("\nYou see two doors:");
            System.out.println("1. Go left into a dark hallway");
            System.out.println("2. Go right into a dusty library");
            System.out.print("Choose 1 or 2: ");
            int firstChoice = sc.nextInt();

            if (firstChoice == 1) {
                System.out.println("\nYou walk into the dark hallway...");
                System.out.println("You hear footsteps behind you!");
                System.out.println("1. Hide in a closet");
                System.out.println("2. Run upstairs");
                System.out.print("Choose 1 or 2: ");
                int hallwayChoice = sc.nextInt();

                if (hallwayChoice == 1) {
                    System.out.println("\nYou hide in the closet... but a ghost finds you!");
                    System.out.println("GAME OVER.");
                } else {
                    System.out.println("\nYou run upstairs and find an open window.");
                    System.out.println("You climb out and escape! YOU WIN!");
                }
            } else if (firstChoice == 2) {
                System.out.println("\nYou enter the dusty library...");
                System.out.println("A candle lights itself on the table!");
                System.out.println("1. Blow it out");
                System.out.println("2. Pick it up");
                System.out.print("Choose 1 or 2: ");
                int libraryChoice = sc.nextInt();

                if (libraryChoice == 1) {
                    System.out.println("\nYou blow out the candle. Suddenly the room locks!");
                    System.out.println("You are trapped forever. GAME OVER.");
                } else {
                    System.out.println("\nYou pick up the candle, and a secret passage opens!");
                    System.out.println("You find hidden treasure! YOU WIN!");
                }
            }

            // clear the leftover newline
            sc.nextLine();

            // Ask if player wants to replay
            System.out.print("\nDo you want to play again? (yes/no): ");
            String q = sc.nextLine();

            if (q.equalsIgnoreCase("no")) {
                playAgain = false;
                System.out.println("Thanks for playing!");
            }
        }

    }
}
