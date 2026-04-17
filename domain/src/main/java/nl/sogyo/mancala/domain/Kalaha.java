package nl.sogyo.mancala.domain;

public class Kalaha extends Pit {

    protected Kalaha(Bowl rootbowl, Player owner) {
        super(owner);

        this.amount = 0;
        if (this.getOwner().equals(rootbowl.getOwner())) {
            this.neighbour = new Bowl(7, rootbowl, this.getOwner().getOpponent());
        }
        else {
            this.neighbour = rootbowl;
        }
    }

    protected Kalaha(Bowl rootbowl, Player owner, int[] customBoard) {
        super(owner);

        this.amount = owner.equals(rootbowl.getOwner()) ? customBoard[6] : customBoard[13];
        if (owner == rootbowl.getOwner()) {
            this.neighbour = new Bowl(7, rootbowl, this.getOwner().getOpponent(), customBoard); }
        else {
            this.neighbour = rootbowl;
        }
    }

    public boolean pass(int stones, Player player) {
        if (this.getOwner().equals(player)) {

            if (stones >= 1) {
                this.addStone();

                if (stones == 1) {
                    return false;
                }

                return neighbour.pass(stones - 1, player);
            }
            return true;        // Case stones == 0 or negative, but should not happen
        }

        return neighbour.pass(stones, player);
    }

    public int capture(int counter) {
        int capturedAmount;

        counter *= -1; counter++;

        capturedAmount = neighbour.capture(counter);

        if (capturedAmount != -1) {
            this.addStones(1 + capturedAmount);

            return 0;
        }

        return capturedAmount;
    }

    public boolean checkGameIsOver(Pit checkStarter, Player player) {
        return this.neighbour.checkGameIsOver(checkStarter, player);
    }

    @Override
    protected int cleanUp(int stones, Pit cleanStarter, Player owner) {
        if(this.getOwner().equals(owner)) {
            int totalBoardStones = neighbour.cleanUp(stones, cleanStarter, owner);
            this.addStones(totalBoardStones);
            return 0;
        }
        return neighbour.cleanUp(stones, cleanStarter, owner);
    }

    @Override
    protected void addStone() {
        super.addStone();
        this.getOwner().receiveScore(this.getAmount());
    }

    private void addStones(int stones) {
        for (int i = 0; i < stones; i++) {
            this.addStone();
        }
    }

    @Override
    protected Pit getOppositePit() {
        return this;
    }
}
