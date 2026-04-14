package nl.sogyo.mancala.domain;

public interface iPit {

    int getAmount();
    Player getOwner();
    iPit getNeighbour(int count);
    boolean pass(int stones, Player player);           // passes stones, returns end turn boolean
    int capture(int counter);
    boolean checkGameIsOver(Bowl checkStarter, Player player);
    void cleanUp(int stones, Bowl cleanStarter);
}
