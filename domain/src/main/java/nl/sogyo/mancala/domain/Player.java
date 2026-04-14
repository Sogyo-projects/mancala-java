package nl.sogyo.mancala.domain;

public class Player {
    private final Player opponent;
    private boolean hasTurn;
    public int score;

    Player() {
        this.opponent = new Player(this);
        this.hasTurn = true;
    }

    Player(Player opponent) {
        this.opponent = opponent;
    }

    void switchTurn() {
        if (hasTurn || !opponent.getHasTurn()) { // can only use this method to end your turn, or take turn when the opponent just ended his turn
            hasTurn = !hasTurn;

            if (!opponent.getHasTurn()) {
                opponent.switchTurn();
            }
        }

    }

    Player getOpponent() {
        return this.opponent;
    }

    boolean getHasTurn() {
        return hasTurn;
    }

    public void receiveScore(int score) {
        this.score = score;
    }
}