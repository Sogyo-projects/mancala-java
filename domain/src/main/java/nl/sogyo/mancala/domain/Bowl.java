package nl.sogyo.mancala.domain;

public class Bowl extends Pit {

    public Bowl() {
        this(new int[]{4,4,4,4,4,4,0,4,4,4,4,4,4,0});           // delegate to other custom arg constructor
    }

    public Bowl(int[] customBoard) {
        super(new Player());

        this.neighbour = new Bowl(6, this, this.owner, customBoard);
        this.amount = customBoard[0];
    }

    Bowl(int neighboursToGo, Bowl rootbowl, Player owner, int[] customBoard) {
        super(owner);

        this.amount = owner.equals(rootbowl.owner) ? customBoard[7 - neighboursToGo] : customBoard[14 - neighboursToGo];

        if (neighboursToGo != 2) {
            this.neighbour = new Bowl(neighboursToGo - 1, rootbowl, owner, customBoard);
        } else {
            this.neighbour = new Kalaha(rootbowl, owner, customBoard);
        }
    }

    public void play(int count) throws BowlIsEmptyException, BowlNotOwnedException {
        ((Bowl) this.getNeighbour(count)).play();
    }

    private void play() throws BowlNotOwnedException, BowlIsEmptyException {

        if (!this.owner.getHasTurn()) {
            throw new BowlNotOwnedException("Invalid pit number. Please play your own pits only.");
        } else if (!(this.amount > 0)) {
            throw new BowlIsEmptyException("Invalid pit number. Bowl is empty.");
        } else {

            neighbour.pass(this.amount, this.owner);
            this.evaluateMove();
            this.emptyStones();
        }
    }

    public void pass(int stones, Player player) {
        this.addStone();

        if (stones > 1) {
            neighbour.pass(stones - 1, player);
        }
    }

    public void evaluateMove() {
        Pit lastPit = this.getLastPit(this.amount, this.owner);

        if (lastPit instanceof Bowl) {
            if (((Bowl) lastPit).checkCapture(this.owner)) {
                ((Bowl) lastPit).capture();
            }

            this.owner.switchTurn();
        } else if (!lastPit.owner.equals(this.owner)) {
            this.owner.switchTurn();
        }
    }

    private boolean checkCapture(Player owner) {
        Bowl oppositePit = (Bowl) this.getOppositePit();

        return this.amount == 1 && this.owner.equals(owner) && oppositePit.getAmount() != 0;
    }

    private void capture() {
        Bowl oppositePit = (Bowl) this.getOppositePit();

        int capturedAmount = oppositePit.getAmount();
        oppositePit.emptyStones();

        capturedAmount++;
        this.emptyStones();

        this.getNextKalaha().addStones(capturedAmount);
    }

    boolean checkGameIsOver() {
        return this.getNeighbour(1).checkGameIsOver(this, this.owner) || this.getNeighbour(1).checkGameIsOver(this, this.owner.getOpponent());
    }

    boolean checkGameIsOver(Pit checkStarter, Player player) {
        if (this.equals(checkStarter)) {
            return true;
        } else {
            if (this.amount != 0 && this.owner.equals(player)) {
                return false;
            } else {
                return neighbour.checkGameIsOver(checkStarter, player);
            }
        }
    }

    public void initiateCleanUp() {
        Kalaha nextKalaha = getNextKalaha();

        nextKalaha.getNeighbour(1).cleanUp(0, nextKalaha);
    }

    public void cleanUp(int stones, Pit cleanStarter) {
        int tempAmount = this.amount;
        this.emptyStones();

        neighbour.cleanUp(tempAmount + stones, cleanStarter);
    }

    public void emptyStones() {
        this.amount = 0;
    }

    Kalaha getNextKalaha() {
        if (neighbour instanceof Kalaha) {
            return (Kalaha) neighbour;
        } else {
            return ((Bowl) neighbour).getNextKalaha();
        }
    }
}

