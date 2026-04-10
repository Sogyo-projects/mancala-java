package nl.sogyo.mancala.domain;

public class Bowl implements iPit{
    private int amount;
    private final iPit neighbour;

    Bowl() {
        this.amount = 4;
        this.neighbour = new Bowl(13, this);
    }

    Bowl(int neighboursToGo, Bowl rootbowl) {
        this.amount = 4;
        if (neighboursToGo == 9 || neighboursToGo == 2) {
            this.neighbour = new Kalaha(neighboursToGo - 1, rootbowl);
        }
        else {
            this.neighbour = new Bowl(neighboursToGo - 1, rootbowl);
        }
    }

    public int getAmount() {
        return this.amount;
    }

    public iPit getNeighbour(int count) {
        if (count > 1) {
            return neighbour.getNeighbour(count - 1);
        } else {
            return neighbour;
        }
    }
}
