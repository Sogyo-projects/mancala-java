package nl.sogyo.mancala.domain;

public class Bowl implements iPit{
    private int amount;
    private final Player owner;
    private final iPit neighbour;

    public Bowl() {
        this.amount = 4;
        this.owner = new Player();
        this.neighbour = new Bowl(13, this, owner);
    }

    protected Bowl(int neighboursToGo, Bowl rootbowl, Player owner) {
        this.amount = 4;
        this.owner = owner;
        if (neighboursToGo == 9 || neighboursToGo == 2) {
            this.neighbour = new Kalaha(neighboursToGo - 1, rootbowl, owner);
        }
        else {
            this.neighbour = new Bowl(neighboursToGo - 1, rootbowl, owner);
        }
    }

    public boolean play(int pitNumber) {
        return ((Bowl) getNeighbour(pitNumber)).play();
    }

    private boolean play() {
        boolean gameIsOver;

        if (owner.getHasTurn() && amount > 0) {
            boolean endTurn = neighbour.pass(amount, owner);
            amount = 0;

            gameIsOver = (this.neighbour.checkGameIsOver(this, owner) ||
                    this.neighbour.checkGameIsOver(this, owner.getOpponent()));

            if (gameIsOver) {
                this.initiateCleanUp();
                return true;
            }

            if (endTurn) {
                owner.switchTurn();
            }
            return false;
        }
        return false;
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
        int capturedAmount = neighbour.capture(1);

        if (capturedAmount != -1) {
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

    public boolean checkGameIsOver(Bowl checkStarter, Player player){
        if (this.amount != 0 && this.owner.equals(player)) {
            return false;
        } else {
            if (this.equals(checkStarter)) {
                return true;
            }

            return this.neighbour.checkGameIsOver(checkStarter, player);
        }
    }

    public void initiateCleanUp() {
        neighbour.cleanUp(this.amount, this);
        amount = 0;
    }

    public void cleanUp(int stones, Bowl cleanStarter) {
        if (!this.equals(cleanStarter)) {
            neighbour.cleanUp(stones + this.amount, cleanStarter);
            amount = 0;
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

}
