package nl.sogyo.mancala.domain;

public class BowlNotOwnedException extends Exception{
    public BowlNotOwnedException(String message) {
        super(message);
    }
}
