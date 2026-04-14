package nl.sogyo.mancala.domain;

public class Bowl implements iPit{
    private int amount;
    private final Player owner;
    private final iPit neighbour;

    Bowl() {
        this.amount = 4;
        this.owner = new Player();
        this.neighbour = new Bowl(13, this, owner);
    }

    Bowl(int neighboursToGo, Bowl rootbowl, Player owner) {
        this.amount = 4;
        this.owner = owner;
        if (neighboursToGo == 9 || neighboursToGo == 2) {
            this.neighbour = new Kalaha(neighboursToGo - 1, rootbowl, owner);
        }
        else {
            this.neighbour = new Bowl(neighboursToGo - 1, rootbowl, owner);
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
        }
        else {      // case count == 0;
            return this;
        }
    }

    public void play() {
        if (owner.getHasTurn() && amount > 0) {
            boolean endTurn = neighbour.pass(amount, owner);
            amount = 0;

            if (endTurn) {
                owner.switchTurn();
            }
        }
    }

    public boolean pass(int stones, Player player) { // Takes stones. checks for capture. Returns whether turn ends.
        if (stones >= 1) {
            amount += 1;
            if (amount == 1 && stones == 1 && player == owner) {
                initiateCapture();
            }
            return neighbour.pass(stones - 1, player);
        }

        return true;
    }

    private void initiateCapture() {
        int capture = neighbour.capture(1);

        if (capture == -1) {
        } else {
            amount = 0;
        }
    }

    public int capture(int counter){
        if (counter != 0) {
            return neighbour.capture(counter + 1);
        } else if (amount == 0) {
            return -1;
        } else {
            int temp_Amount = amount; // stones amount buffer
            amount = 0;

            return temp_Amount;
        }
    }
}
