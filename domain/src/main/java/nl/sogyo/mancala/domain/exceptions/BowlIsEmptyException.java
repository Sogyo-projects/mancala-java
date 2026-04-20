package nl.sogyo.mancala.domain.exceptions;

public class BowlIsEmptyException extends Exception {
    public BowlIsEmptyException(String message) {
        super(message);
    }
}
