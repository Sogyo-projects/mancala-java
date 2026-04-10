package nl.sogyo.mancala.domain;

public interface iPit {

    int getAmount();
    Player getOwner();
    iPit getNeighbour(int count);
    void pass(int stones);
}
