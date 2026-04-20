package nl.sogyo.mancala.domain;

import nl.sogyo.mancala.domain.exceptions.BowlIsEmptyException;
import nl.sogyo.mancala.domain.exceptions.BowlNotOwnedException;
import nl.sogyo.mancala.domain.exceptions.InvalidPitNumberException;

public class Mancala {
    Bowl rootbowl;

    public Mancala() {
        this(new int[]{4, 4, 4, 4, 4, 4, 0, 4, 4, 4, 4, 4, 4, 0});
    }

    public Mancala(int[] customBoard) {
        rootbowl = new Bowl(customBoard);
    }

    public void play(int count) throws BowlIsEmptyException, BowlNotOwnedException, InvalidPitNumberException {
        if (!(count > 0 && count < 7)) {
            throw new InvalidPitNumberException("Invalid pit number. Provide a number between 1 and 6.");
        }

        if (!rootbowl.getOwner().getHasTurn()) {
            count = count - 1 + 7;
        } else {
            count--;
        }

        rootbowl.play(count);

        if (this.checkGameIsOver()) {
            this.cleanUp();
        }
    }

    public boolean checkGameIsOver() {
        return rootbowl.checkGameIsOver();
    }

    private void cleanUp() {
        rootbowl.initiateCleanUp();
    }

    public void reset() {
        rootbowl = new Bowl();
    }

    public int getActivePlayer() {
        return rootbowl.owner.getHasTurn() ? 1 : 2;
    }

    public int[] getScores() {
        return new int[]{getBoardState()[6], getBoardState()[13]};
    }

    public int[] getBoardState() {
        return new int[]{
                rootbowl.getNeighbour(0).getAmount(),
                rootbowl.getNeighbour(1).getAmount(),
                rootbowl.getNeighbour(2).getAmount(),
                rootbowl.getNeighbour(3).getAmount(),
                rootbowl.getNeighbour(4).getAmount(),
                rootbowl.getNeighbour(5).getAmount(),
                rootbowl.getNeighbour(6).getAmount(),
                rootbowl.getNeighbour(7).getAmount(),
                rootbowl.getNeighbour(8).getAmount(),
                rootbowl.getNeighbour(9).getAmount(),
                rootbowl.getNeighbour(10).getAmount(),
                rootbowl.getNeighbour(11).getAmount(),
                rootbowl.getNeighbour(12).getAmount(),
                rootbowl.getNeighbour(13).getAmount()
        };
    }
}