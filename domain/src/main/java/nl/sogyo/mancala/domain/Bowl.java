package nl.sogyo.mancala.domain;

public class Bowl extends Pit {

    public Bowl() {
        super(new Player(), 4);

        this.neighbour = new Bowl(13, this, this.getOwner());
    }

    protected Bowl(int neighboursToGo, Bowl rootbowl, Player owner) {
        super(owner, 4);

        if (neighboursToGo == 9 || neighboursToGo == 2) {
            this.neighbour = new Kalaha(neighboursToGo - 1, rootbowl, owner);
        } else {
            this.neighbour = new Bowl(neighboursToGo - 1, rootbowl, owner);
        }
    }

    public Bowl(int[] customBoard) {
        super(new Player(), customBoard[0]);

        this.neighbour = new Bowl(13, this, this.getOwner(), customBoard);
    }

    protected Bowl(int neighboursToGo, Bowl rootbowl, Player owner, int[] customBoard) {
        super(owner, customBoard[14 - neighboursToGo]);

        if (neighboursToGo == 9 || neighboursToGo == 2) {
            this.neighbour = new Kalaha(neighboursToGo - 1, rootbowl, owner, customBoard);
        } else {
            this.neighbour = new Bowl(neighboursToGo - 1, rootbowl, owner, customBoard);
        }
    }

    /**
     * Plays the corresponding pit of the player that has the turn. Arguments must be between 1-6.
     *
     * @param pitNumber Number of the to be played pit
     * @return boolean gameIsOver
     */
    public boolean play(int pitNumber) throws InvalidPitNumberException, BowlIsEmptyException, BowlNotOwnedException {

        if (pitNumber > -1 && pitNumber < 14) {
            return ((Bowl) getNeighbour(pitNumber)).play();
        } else {
            throw new InvalidPitNumberException("Invalid pit number. Provide a pit number between 0 and 13.");
        }

    }

    private boolean play() throws BowlNotOwnedException, BowlIsEmptyException { // Plays stones in pit if possible. Checks if game ends and cleans up if so. Returns whether game ended.
        boolean gameIsOver;
        if (!this.getOwner().getHasTurn()) {
            throw new BowlNotOwnedException("Invalid pit number. Please play your own pits only.");
        } else if (!(this.getAmount() > 0)) {
            throw new BowlIsEmptyException("Invalid pit number. Bowl is empty.");
        } else {
            boolean endTurn = neighbour.pass(this.emptyStones(), this.getOwner());

            gameIsOver = (neighbour.checkGameIsOver(this, this.getOwner()) || neighbour.checkGameIsOver(this, this.getOwner().getOpponent()));

            if (gameIsOver) {
                this.initiateCleanUp();
                return true;
            }

            if (endTurn) {
                this.getOwner().switchTurn();
            }
            return false;
        }
    }

    /**
     * Takes stones, gets one, passes stones to neighbor. Checks for capture.
     * @param stones To be passed stones
     * @param player Owner of initially played bowl
     * @return boolean turnEnds
     */
    public boolean pass(int stones, Player player) {
        if (stones >= 1) {
            this.addStone();

            if (this.getAmount() == 1 && stones == 1 && this.getOwner().equals(player)) {
                this.initiateCapture();
            }
            return neighbour.pass(stones - 1, player);
        }
        return true;
    }

    private void initiateCapture() {
        int capturedAmount = neighbour.capture(1);

        if (capturedAmount != -1) {
            this.emptyStones();
        }
    }

    public int capture(int counter) {
        if (counter != 0) {
            return neighbour.capture(counter + 1);
        } else if (this.getAmount() == 0) {
            return -1;
        } else {
            int temp_Amount = this.getAmount(); // stones amount buffer
            this.emptyStones();

            return temp_Amount;
        }
    }

    public boolean checkGameIsOver(Bowl checkStarter, Player player) {
        if (this.getAmount() != 0 && this.getOwner().equals(player)) {
            return false;

        } else {
            if (this.equals(checkStarter)) {
                return true;
            }

            return neighbour.checkGameIsOver(checkStarter, player);
        }
    }

    public void initiateCleanUp() {
        neighbour.cleanUp(this.emptyStones(), this, this.getOwner());
        neighbour.cleanUp(0, this, this.getOwner().getOpponent());
    }
}

