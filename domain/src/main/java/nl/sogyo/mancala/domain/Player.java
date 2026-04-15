package nl.sogyo.mancala.domain;

public class Player {
    private final Player opponent;
    private boolean hasTurn;
    private int score;

    Player() {
        this.opponent = new Player(this);
        this.hasTurn = true;
    }

    Player(Player opponent) {
        this.opponent = opponent;
    }

    protected void switchTurn() {
        if (hasTurn || !opponent.getHasTurn()) { // can only use this method to end your turn, or take turn when the opponent just ended his turn
            hasTurn = !hasTurn;

            if (!opponent.getHasTurn()) {
                opponent.switchTurn();
            }
        }
    }

    protected void receiveScore(int score) {
        this.score = score;
    }

    protected Player getOpponent() { return this.opponent;}
    protected boolean getHasTurn() {
        return hasTurn;
    }
    public int getScore() {return this.score;}
}