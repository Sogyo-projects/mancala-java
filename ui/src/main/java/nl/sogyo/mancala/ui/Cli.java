package nl.sogyo.mancala.ui;

import nl.sogyo.mancala.domain.exceptions.BowlIsEmptyException;
import nl.sogyo.mancala.domain.exceptions.BowlNotOwnedException;
import nl.sogyo.mancala.domain.exceptions.InvalidPitNumberException;
import nl.sogyo.mancala.domain.Mancala;

import java.util.Arrays;
import java.util.Scanner;

public class Cli {
    static Scanner scanner = new Scanner(System.in);
    static int activePlayer = 1;

    public static void main(String[] args) {
        Mancala game = new Mancala();
        int[] boardState = game.getBoardState();

        printBoard(boardState);

        while (true) {
            if (!Arrays.equals(boardState, game.getBoardState())) {
                boardState = game.getBoardState();
                printBoard(boardState);
            }

            if (game.checkGameIsOver()) {
                game.cleanUp();
                break;
            }

            askInput();
            String input = gatherInput();
            try {
                int playedBowl = Integer.parseInt(input);
            }
            catch (NumberFormatException e) {
                System.out.println("NumberFormatException: invalid input. Please provide a number between 1-6.");
                continue;
            }

            try {
                game.play(Integer.parseInt(input));
            }
            catch (BowlIsEmptyException e) {
                System.out.println("BowlIsEmptyException: you can't play an empty bowl.");
                continue;
            } catch (BowlNotOwnedException e) {
                System.out.println("BowlNotOwnedException: you can't play your opponents bowl.");
            } catch (InvalidPitNumberException e) {
                System.out.println("InvalidPitNumberException: please provide a number between 1 and 6.");
            }

            if (game.getActivePlayer() != activePlayer) {
                activePlayer = game.getActivePlayer();
            }
        }

    }

    private static void printBoard(int[] boardState) {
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

    private static void askInput() {
        System.out.printf("It's player %d's turn. Provide input for play (1-6): ", activePlayer);
    }

    private static String gatherInput() {
        return (scanner.nextLine());
    }
}
