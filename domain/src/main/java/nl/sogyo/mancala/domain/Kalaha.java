package nl.sogyo.mancala.domain;

public class Kalaha extends Pit {

    protected Kalaha(int neighboursToGo, Bowl rootbowl, Player owner) {
        super(owner, 0);

        if (neighboursToGo == 8) { this.neighbour = new Bowl(neighboursToGo - 1, rootbowl, owner.getOpponent());}
        else {
            this.neighbour = rootbowl;
        }
    }

    protected Kalaha(int neighboursToGo, Bowl rootbowl, Player owner, int[] customBoard) {
        super(owner, customBoard[14 - neighboursToGo]);

        if (neighboursToGo == 8) { this.neighbour = new Bowl(neighboursToGo - 1, rootbowl, owner.getOpponent(), customBoard);}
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

    public boolean checkGameIsOver(Bowl checkStarter, Player player) {
        return this.neighbour.checkGameIsOver(checkStarter, player);
    }

    @Override
    protected int cleanUp(int stones, Bowl cleanStarter, Player owner) {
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
}
