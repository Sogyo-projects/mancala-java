package nl.sogyo.mancala.domain;

public abstract class Pit {
    final Player owner;
    int amount;
    Pit neighbour;

    Pit(Player owner) {
        this.owner = owner;
    }

    abstract void pass(int stones, Player player);           // passes stones, returns end turn boolean

    abstract boolean checkGameIsOver(Pit checkStarter, Player player);

    abstract void cleanUp(int stones, Pit cleanStarter);//, Player owner);

    void addStone() {
        this.amount += 1;
    }

    int getAmount() {
        return this.amount;
    }

    Player getOwner() {
        return this.owner;
    }

    Pit getNeighbour(int count) {
        if (count >= 1) {
            return neighbour.getNeighbour(count - 1);
        } else {
            return this;
        }
    }

    Pit getOppositePit() {
        return neighbour.getOppositePit().getNeighbour(1);
    }

    Pit getNextKalaha() {
        return this.neighbour.getNextKalaha();
    }

    Pit getLastPit(int count, Player owner) {
        if (count > 0) {
            return this.neighbour.getLastPit(count - 1, owner);
        } else {
            return this;
        }
    }
}
