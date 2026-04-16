package nl.sogyo.mancala.domain;

public class BowlIsEmptyException extends Exception {
    public BowlIsEmptyException(String message) {
        super(message);
    }
}
