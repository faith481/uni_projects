// Full hybrid code (Console + GUI)
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Random;
import java.util.Scanner;

public class HybridAnimalGuessingGame extends Application {

    private static String secretAnimal;
    private static int attemptsLeft = 5;

// GUI components we need to reset
    private Label attemptsLabel;
    private Label resultLabel;
    private TextField guessField;
    private Button guessButton;

    public static void main(String[] args) {
        String[] animals = {"cat", "dog", "lion", "tiger", "elephant"};
        Random random = new Random();
        secretAnimal = animals[random.nextInt(animals.length)];

        Scanner scanner = new Scanner(System.in);
        System.out.println("🐾 Welcome to the Hybrid Animal Guessing Game!");
        System.out.println("You have " + attemptsLeft + " attempts. Type 'gui' to switch to graphical mode.");
        System.out.println("Possible animals: cat, dog, lion, tiger, elephant");

        while (attemptsLeft > 0) {
            System.out.print("Enter your guess: ");
            String userGuess = scanner.nextLine().toLowerCase();

            if (userGuess.equals("gui")) {
                scanner.close();
                launch(args);
                return;
            }

            if (userGuess.equals(secretAnimal)) {
                System.out.println("🎉 Correct! You guessed the animal.");
                scanner.close();
                return;
            } else {
                attemptsLeft--;
                if (attemptsLeft > 0) {
                    System.out.println("❌ Wrong guess. Attempts left: " + attemptsLeft);
                } else {
                    System.out.println("Game Over! The correct animal was: " + secretAnimal);
                    System.out.println("Launching GUI version...");
                }
            }
        }

        // launch gui after console ends
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        // labels and inputs
        Label titleLabel = new Label("🐾 Animal Guessing Game (GUI)");
        Label attemptsLabel = new Label("Attempts left: " + attemptsLeft);
        Label resultLabel = new Label();
        TextField guessField = new TextField();
        guessField.setPromptText("Enter animal name");

// button action
    Button guessButton = new Button("Guess");

        guessButton.setOnAction(e -> {
            String guess = guessField.getText().toLowerCase();

            if (attemptsLeft > 0) {
                if (guess.equals(secretAnimal)) {
                    resultLabel.setText("🎉 Correct! You guessed the animal.");
                    guessButton.setDisable(true);
                    showGameOverDialog(true);
                } else {
                    attemptsLeft--;
                    attemptsLabel.setText("Attempts left: " + attemptsLeft);
                    resultLabel.setText("❌ Wrong guess. Try again.");

                    if (attemptsLeft == 0) {
                        resultLabel.setText("Game Over! The animal was: " + secretAnimal);
                        guessButton.setDisable(true);
                        showGameOverDialog(false);
                    }
                }
            }
            guessField.clear();
        });

        VBox root = new VBox(10);
        root.setPadding(new Insets(15));
        root.getChildren().addAll(
                titleLabel,
                attemptsLabel,
                guessField,
                guessButton,
                resultLabel
        );

        Scene scene = new Scene(root, 350, 250);
        stage.setTitle("Hybrid Animal Guessing Game");
        stage.setScene(scene);
        stage.show();
    }
// Show alert for play again / exit
    private void showGameOverDialog(boolean won) {
        String title = won ? "Congratulations!" : "Game Over!";
        String message = won ? "You guessed the animal! Play again?" :
                               "You ran out of attempts! The correct animal was: " + secretAnimal + "\nPlay again?";

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        ButtonType yesButton = new ButtonType("Yes");
        ButtonType noButton = new ButtonType("No");
        alert.getButtonTypes().setAll(yesButton, noButton);

        alert.showAndWait().ifPresent(type -> {
            if (type == yesButton) {
                resetGame();
            } else {
                System.exit(0);
            }
        });
    }

    // Reset game for GUI play again
    private void resetGame() {
        String[] animals = {"cat", "dog", "lion", "tiger", "elephant"};
        Random random = new Random();
        secretAnimal = animals[random.nextInt(animals.length)];
        attemptsLeft = 5;

        // Reset GUI components
        attemptsLabel.setText("Attempts left: " + attemptsLeft);
        resultLabel.setText("");
        guessField.clear();
        guessButton.setDisable(false);
    }
}
