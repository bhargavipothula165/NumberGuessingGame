package NumberGuessingGame;

	import java.util.Random;
	import java.util.Scanner;

	public class NumberGuessingGame {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        Random random = new Random();

	        int round = 0;
	        int totalWins = 0;
	        String playAgain;

	        System.out.println("WELCOME TO NUMBER GUESSING GAME!");

	        do {

	            round++;

	            System.out.println("\nSelect Difficulty Level:");
	            System.out.println("1. Easy");
	            System.out.println("2. Medium");
	            System.out.println("3. Hard");

	            int level;

	            while (true) {
	                level = readInt(sc, "Enter your choice (1-3): ");

	                if (level >= 1 && level <= 3) {
	                    break;
	                }

	                System.out.println("Invalid choice! Select 1, 2 or 3.");
	            }

	            int maxNumber = 100;
	            int maxAttempts = 7;

	            switch (level) {

	                case 1:
	                    maxNumber = 50;
	                    maxAttempts = 10;
	                    break;

	                case 2:
	                    maxNumber = 100;
	                    maxAttempts = 7;
	                    break;

	                case 3:
	                    maxNumber = 200;
	                    maxAttempts = 5;
	                    break;
	            }

	            int secretNumber = random.nextInt(maxNumber) + 1;

	            int attempts = 0;
	            boolean isGuessed = false;

	            System.out.println("\nRound: " + round);

	            System.out.println("Guess a number between 1 and "
	                    + maxNumber);

	            while (attempts < maxAttempts) {

	                System.out.println("\nAttempts remaining: "
	                        + (maxAttempts - attempts));

	                int guess = readInt(sc, "Enter your guess: ");

	                if (guess < 1 || guess > maxNumber) {
	                    System.out.println("Enter a number between 1 and "
	                            + maxNumber);
	                    continue;
	                }

	                attempts++;

	                if (guess == secretNumber) {

	                    System.out.println("Correct!");
	                    System.out.println("Congratulations! You Won!");

	                    isGuessed = true;
	                    totalWins++;

	                    break;

	                } else if (guess > secretNumber) {

	                    System.out.println("Too High!");

	                } else {

	                    System.out.println("Too Low!");
	                }
	            }

	            if (isGuessed) {

	                System.out.println("Round " + round
	                        + " - guessed in " + attempts + " attempts");

	            } else {

	                System.out.println("\nYou Lost!");

	                System.out.println("Correct number was: "
	                        + secretNumber);

	                System.out.println("Round " + round
	                        + " - lost after " + attempts + " attempts");
	            }

	            System.out.println("\nTotal Rounds: " + round);
	            System.out.println("Total Wins: " + totalWins);
	            System.out.println("Total Losses: " + (round - totalWins));

	            while (true) {

	                System.out.print("\nDo you want to play again? (yes/no): ");

	                playAgain = sc.nextLine().trim();

	                if (playAgain.equalsIgnoreCase("yes")
	                        || playAgain.equalsIgnoreCase("no")) {
	                    break;
	                }

	                System.out.println("Please enter yes or no.");
	            }

	        } while (playAgain.equalsIgnoreCase("yes"));

	        System.out.println("\nThank you for playing!");

	        sc.close();
	    }

	    private static int readInt(Scanner sc, String message) {

	        while (true) {

	            System.out.print(message);

	            String input = sc.nextLine().trim();

	            try {

	                return Integer.parseInt(input);

	            } catch (NumberFormatException e) {

	                System.out.println("Invalid input! Enter a valid integer.");
	            }
	        }
	    }
	}

