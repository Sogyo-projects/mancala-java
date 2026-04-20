package nl.sogyo.mancala.ui.cli;

import nl.sogyo.mancala.domain.Mancala;
import nl.sogyo.mancala.domain.exceptions.BowlIsEmptyException;
import nl.sogyo.mancala.domain.exceptions.BowlNotOwnedException;
import nl.sogyo.mancala.domain.exceptions.InvalidPitNumberException;

import java.util.Arrays;
import java.util.Scanner;

public class Launcher {

    public static void main(String[] args) {
        Client client = new Client();

        client.menu();
    }
}

class Client {
    Scanner scanner = new Scanner(System.in);
    int activePlayer = 1;
    Mancala game;

    void menu() {
        this.printMenu();
        this.askMenuInput();

        int menuInput = validateIntegerInput(gatherInput());
        menuInput = validateMenuInput(menuInput);

        switch (menuInput) {
            case 1:
                this.start();
                break;
            case 2:
                System.exit(0);
                break;
        }
    }

    void start() {
        game = new Mancala();

        int[] boardState = game.getBoardState();

        this.printGameStartMessage();
        this.printBoard(boardState);

        this.runGame(boardState);

        int[] scores = this.getScores();
        this.printResults(scores);

        this.menu();
    }

    private void runGame(int[] boardState) {
        while (true) {
            if (game.checkGameIsOver()) {
                game.cleanUp();
                break;
            }

            if (hasBoardStateUpdated(boardState)) {
                boardState = game.getBoardState();
                printBoard(boardState);
            }

            askGameInput();
            int input = validateIntegerInput(gatherInput());


            try {
                game.play(input);
            }
            catch (BowlIsEmptyException e) {
                System.out.println("BowlIsEmptyException: you can't play an empty bowl.");
                continue;
            } catch (BowlNotOwnedException e) {
                System.out.println("BowlNotOwnedException: you can't play your opponents bowl.");
                continue;
            } catch (InvalidPitNumberException e) {
                System.out.println("InvalidPitNumberException: please provide a number between 1 and 6.");
                continue;
            }

            this.updateActivePlayer();
        }
    }

    private void updateActivePlayer() {
        if (game.getActivePlayer() != activePlayer) {
            activePlayer = game.getActivePlayer();
        }
    }

    private boolean hasBoardStateUpdated(int[] boardState) {
        return (!Arrays.equals(boardState, game.getBoardState()));
    }

    private void printBoard(int[] boardState) {
        System.out.println();
        System.out.print("    ");
        for (int i = 12; i > 7; i--) {
            System.out.printf("%5d    |", boardState[i]);
        }
        System.out.printf("%5d", boardState[7]);
        System.out.print("    ");

        System.out.println();

        System.out.printf("%4d %60d", boardState[13], boardState[6]);

        System.out.println();

        System.out.print("    ");
        for (int i = 0; i < 5; i++) {
            System.out.printf("%5d    |", boardState[i]);
        }
        System.out.printf("%5d", boardState[5]);
        System.out.println();
        System.out.println();
    }
    private void printGameStartMessage() {
        System.out.println("The game will start.");
    }
    private void printMenu() {
        System.out.println((" "));
        System.out.println("Welcome to CLI Mancala. Menu options: ");
        System.out.println("     1. Start new game");
        System.out.println("     2. Exit");
        System.out.println((" "));
    }

    private void askGameInput() {
        System.out.printf("It's player %d's turn. Provide input for play (1-6): ", activePlayer);
    }
    private void askMenuInput() {
        System.out.print("Please choose an option: ");
    }

    private String gatherInput() {
        return (scanner.nextLine());
    }
    private int validateIntegerInput(String message) {
        try {
            return Integer.parseInt(message);
        } catch (NumberFormatException e) {
            System.out.println("Registered input is not an integer.");
            return validateIntegerInput(gatherInput());
        }
    }
    private int validateMenuInput(int input) {
        if (input == 1 || input == 2) {
            return input;
        } else{
            System.out.println("That option is not part of the menu.");
            askMenuInput();
            return validateMenuInput(validateIntegerInput(gatherInput()));
        }
    }

    private int[] getScores() {
        return game.getScores();
    }
    private void printResults(int[] scores) {
        System.out.println(" ");

        if (scores[0] > scores[1]) {
            System.out.println("Congratulations player one, you won!");
        } else if (scores[1] > scores[0]) {
            System.out.println("Congratulations player two, you won!");
        } else {
            System.out.println("Game ended in a draw.");
        }

        System.out.printf("     Player one score: %d \n", scores[0]);
        System.out.printf("     Player two score: %d \n", scores[1]);

        System.out.println(" ");
        System.out.println("- Press a button to continue - ");
        gatherInput();
    }
}
