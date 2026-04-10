package nl.sogyo.mancala.domain;

public class Kalaha implements iPit {
    private int amount;
    private final Bowl neighbour;

    Kalaha(int neighboursToGo, Bowl rootbowl) {
        this.amount = 0;
        if (neighboursToGo == 8) { this.neighbour = new Bowl(neighboursToGo - 1, rootbowl);}
        else {
            this.neighbour = rootbowl;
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
