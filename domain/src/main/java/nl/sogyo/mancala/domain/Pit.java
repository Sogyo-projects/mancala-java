package nl.sogyo.mancala.domain;

public abstract class Pit {
    private final Player owner;
    private int amount;
    protected Pit neighbour;

    Pit(Player owner, int amount) {
        this.owner = owner;
        this.amount = amount;
    }

    abstract boolean pass(int stones, Player player);           // passes stones, returns end turn boolean
    abstract int capture(int counter);
    abstract boolean checkGameIsOver(Bowl checkStarter, Player player);
    //abstract int cleanUp(int stones, Bowl cleanStarter, Player owner);

    protected int cleanUp(int stones, Bowl cleanStarter, Player owner) {
        if (!this.equals(cleanStarter)) {
            if (!this.getOwner().equals(owner)) {
                return neighbour.cleanUp(stones, cleanStarter, owner);
            } else {
                return neighbour.cleanUp(stones + this.emptyStones(), cleanStarter, owner);
            }
        }

        return stones;
    }

    protected int emptyStones() {
        int temp = this.amount;
        this.amount = 0;
        return temp;
    }
    protected void addStone() {
        this.amount += 1;
    }

    protected int getAmount() { return this.amount; }
    protected Player getOwner() { return this.owner; }
    protected Pit getNeighbour(int count) {
        if (count >= 1) {
            return neighbour.getNeighbour(count - 1);
        } else {
            return this;
        }
    }
}
