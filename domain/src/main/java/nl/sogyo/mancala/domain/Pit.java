package nl.sogyo.mancala.domain;

public abstract class Pit {
    final Player owner;
    int amount;
    Pit neighbour;

    Pit(Player owner) {
        this.owner = owner;
    }

    abstract void pass(int stones);

    abstract boolean checkGameIsOver(Kalaha checkStarter);//, Player player);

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
}
