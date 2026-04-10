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
        if (count > 1) {
            return neighbour.getNeighbour(count - 1);
        } else {
            return neighbour;
        }
    }

    public void play() {
        neighbour.pass(amount);
        amount = 0;
    }

    public void pass(int stones) {
        amount += 1;

        if (stones > 1) {
            neighbour.pass(stones - 1);
        }
    }
}
