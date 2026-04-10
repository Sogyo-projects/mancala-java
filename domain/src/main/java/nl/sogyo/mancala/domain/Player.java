package nl.sogyo.mancala.domain;

public class Player {
    Player opponent;
    private boolean hasTurn;

    Player() {
        this.opponent = new Player(this);
        this.hasTurn = true;
    }

    Player(Player opponent) {
        this.opponent = opponent;
    }

    boolean getHasTurn() {
        return hasTurn;
    }

    void switchTurn() {
        hasTurn = !hasTurn;

        if (opponent.getHasTurn() == hasTurn) {
            opponent.switchTurn();
        }
    }

}
