import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class DecodeLabs_Java_P1 {
    private static final int SECRET_MIN = 1;
    private static final int SECRET_MAX = 100;
    private static final int MAX_ATTEMPTS_PER_ROUND = 10;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        displayWelcome();
        int totalScore = 0;
        String playAgain;
        do {
            if (playRound(scanner)) {
                totalScore++;
            }
            playAgain = askPlayAgain(scanner);
        } while (playAgain.equalsIgnoreCase("Y"));

        displayFinalScore(totalScore);

        scanner.close();
    }
    private static void displayWelcome() {
        System.out.println("========================================");
        System.out.println("  Welcome to the Number Guessing Game!");
        System.out.println("  Guess a number between " + SECRET_MIN + " and " + SECRET_MAX + ".");
        System.out.println("  You have up to " + MAX_ATTEMPTS_PER_ROUND + " attempts per round.");
        System.out.println("========================================");
        System.out.println();
    }
    private static void displayFinalScore(int totalScore) {
        System.out.println();
        System.out.println("========================================");
        System.out.println("  Session over!");
        System.out.println("  Final score (rounds won): " + totalScore);
        System.out.println("========================================");
    }
    private static String askPlayAgain(Scanner scanner) {
        System.out.print("Play Again? (Y/N): ");
        String answer = scanner.nextLine().trim();
        return answer;
    }

    // ----- Game round -----
    private static int readGuessLine(Scanner scanner) {
        String line = scanner.nextLine().trim();
        Scanner lineScanner = new Scanner(line);
        try {
            if (!lineScanner.hasNextInt()) {
                throw new InputMismatchException();
            }
            int guess = lineScanner.nextInt();
            if (lineScanner.hasNext()) {
                throw new InputMismatchException();
            }
            return guess;
        } finally {
            lineScanner.close();
        }
    }
    private static boolean playRound(Scanner scanner) {
        int secretNumber = generateSecretNumber();
        boolean win = false;
        int attemptsUsed = 0;
        while (!win && attemptsUsed < MAX_ATTEMPTS_PER_ROUND) {
            System.out.printf("Attempt %d/%d:%n", attemptsUsed + 1, MAX_ATTEMPTS_PER_ROUND);

            try {
                int guess = readGuessLine(scanner);

                attemptsUsed++;
                win = evaluateGuess(guess, secretNumber, attemptsUsed);
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
        if (!win) {
            System.out.println("Out of attempts! The number was: " + secretNumber);
        }
        System.out.println();
        return win;
    }
    private static int generateSecretNumber() {
        Random random = new Random();
        return random.nextInt(100) + 1;
    }

    /** @return true if the guess is correct */
    private static boolean evaluateGuess(int guess, int secretNumber, int attemptsUsed) {
        if (guess == secretNumber) {
            System.out.println("Correct! You guessed it!");
            return true;
        }

        if (guess > secretNumber) {
            System.out.println("Too High! Try again.");
        } else {
            System.out.println("Too Low! Try again.");
        }
        int remaining = MAX_ATTEMPTS_PER_ROUND - attemptsUsed;
        System.out.println("Remaining attempts: " + remaining);
        return false;
    }
}
