package nl.sogyo.mancala.domain.exceptions;

public class BowlNotOwnedException extends Exception{
    public BowlNotOwnedException(String message) {
        super(message);
    }
}
