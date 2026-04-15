package nl.sogyo.mancala.domain;

public class Kalaha implements iPit {
    private int amount;
    private final Player owner;
    private final Bowl neighbour;

    Kalaha(int neighboursToGo, Bowl rootbowl, Player owner) {
        this.amount = 0;
        this.owner = owner;
        if (neighboursToGo == 8) { this.neighbour = new Bowl(neighboursToGo - 1, rootbowl, owner.getOpponent());}
        else {
            this.neighbour = rootbowl;
        }
    }

    public int getAmount() {
        return this.amount;
    }

    public Player getOwner() {
        return this.owner;
    }

    public iPit getNeighbour(int count) {
        if (count >= 1) {
            return neighbour.getNeighbour(count - 1);
        } else {
            return this;
        }
    }

    public boolean pass(int stones, Player player) {
        if (owner.equals(player)) {

            if (stones >= 1) {
                amount += 1;
                owner.receiveScore(amount);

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
            amount += (1 + capturedAmount);
            owner.receiveScore(amount);
            return 0;
        }

        return capturedAmount;
    }

    public boolean checkGameIsOver(Bowl checkStarter, Player player) {
        return this.neighbour.checkGameIsOver(checkStarter, player);
    }

    public void cleanUp(int stones, Bowl cleanStarter) {
        amount += stones;
        owner.receiveScore(amount);

        neighbour.cleanUp(0, cleanStarter);
    }
}
