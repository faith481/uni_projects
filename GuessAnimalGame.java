import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class GuessAnimalGame {

    // List of animals
    private static final String[] ANIMALS = {
        "lion", "tiger", "elephant", "giraffe",
        "zebra", "monkey", "dog", "cat",
        "horse", "goat", "sheep"
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain;

        System.out.println("========================= Welcome to the Animal Guessing Game =========================");

        do {
            playGame(scanner);
            playAgain = askToPlayAgain(scanner);
        } while (playAgain);

        System.out.println("Thanks for playing!");
        scanner.close();
    }

    // Main game logic
    public static void playGame(Scanner scanner) {
        String computerAnimal = getRandomAnimal();
        int numberOfGuesses = 0;
        boolean guessedCorrectly = false;

        System.out.println("\nIn 2015, Jos Wildlife Park, Nigeria\nAn animal escaped but was later recaptured");
        System.out.println("Can you Try to guess the animal that escaped!\n");

        while (!guessedCorrectly) {
            String userGuess = getUserGuess(scanner);
            numberOfGuesses++;

            if (userGuess.equalsIgnoreCase(computerAnimal)) {
                System.out.println("🎉 Correct! You guessed the animal.");
                System.out.println("Total guesses: " + numberOfGuesses);
                guessedCorrectly = true;
            } else {
                System.out.println("❌ Wrong guess. Try again.");

                // Hint after 3 wrong guesses
                if (numberOfGuesses == 3) {
                    System.out.println("💡 Hint: The animal starts with letter '" 
                        + computerAnimal.charAt(0) + "'");
                }
            }
        }
    }

    // Random animal selection
    public static String getRandomAnimal() {
        int index = ThreadLocalRandom.current().nextInt(ANIMALS.length);
        return ANIMALS[index];
    }

    // Get user input safely
    public static String getUserGuess(Scanner scanner) {
        System.out.print("Enter animal name: ");
        return scanner.next().toLowerCase();
    }

    // Ask to play again
    public static boolean askToPlayAgain(Scanner scanner) {
        while (true) {
            System.out.print("\nDo you want to play again? (yes/no): ");
            String response = scanner.next().toLowerCase();

            if (response.equals("yes") || response.equals("y")) {
                return true;
            } else if (response.equals("no") || response.equals("n")) {
                return false;
            } else {
                System.out.println("Please enter yes or no.");
            }
        }
    }
}
