package nl.sogyo.mancala.domain;

public class Bowl implements iPit{
    private int amount;
    private final iPit neighbour;

    Bowl() {
        this.amount = 4;
        this.neighbour = new Bowl(5);
    }

    Bowl(int neighboursToGo) {
        if (neighboursToGo > 0) {
            this.neighbour = new Bowl(neighboursToGo-1);
        }
        else {
            this.neighbour = this;
        }
    }

    public int getAmount() {
        return this.amount;
    }

    public iPit getNeighbour() {
        return this.neighbour;
    }
}
