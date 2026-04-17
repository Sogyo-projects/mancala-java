package nl.sogyo.mancala.domain;

public class Kalaha extends Pit {

    Kalaha(Bowl rootbowl, Player owner) {
        this(rootbowl, owner, new int[]{4,4,4,4,4,4,0,4,4,4,4,4,4,0});
    }

    Kalaha(Bowl rootbowl, Player owner, int[] customBoard) {
        super(owner);

        this.amount = owner.equals(rootbowl.owner) ? customBoard[6] : customBoard[13];
        if (owner == rootbowl.owner) {
            this.neighbour = new Bowl(7, rootbowl, this.owner.getOpponent(), customBoard); }
        else {
            this.neighbour = rootbowl;
        }
    }

    void pass(int stones, Player player) {
        if (this.owner.equals(player)) {

            this.addStone();

            if (stones > 1) {
                neighbour.pass(stones - 1, player);
                return;
            }
        } else {
            neighbour.pass(stones, player);
        }
    }

    boolean checkGameIsOver(Pit checkStarter, Player player) {
        if (this.equals(checkStarter)) {
            return true;
        } else {
            return this.neighbour.checkGameIsOver(checkStarter, player);
        }
    }

    void cleanUp(int stones, Pit cleanStarter) {
        this.addStones(stones);

        if(!this.equals(cleanStarter)) {
            neighbour.cleanUp(0, cleanStarter);
        }
    }

    @Override
    protected void addStone() {
        amount++;
        this.owner.receiveScore(this.amount);
    }

    public void addStones(int stones) {
        for (int i = 0; i < stones; i++) {
            this.addStone();
        }
    }

    @Override
    Pit getOppositePit() {
        return this;
    }

    @Override
    Pit getNextKalaha() {
        return this;
    }

    @Override
    Pit getLastPit(int count, Player owner) {
        if (!this.owner.equals(owner)) {
            return this.neighbour.getLastPit(count, owner);
        } else {
            if (count > 0) {
                return this.neighbour.getLastPit(count - 1, owner);
            } else {
                return this;
            }
        }
    }
}
