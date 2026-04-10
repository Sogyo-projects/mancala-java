package nl.sogyo.mancala.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlayerTests {
    Player player;
    Player opponent;

    @BeforeEach
    public void playerInitialization() {
        player = new Player();
        opponent = player.getOpponent();
    }

    @Test
    public void testPlayerObjectCanBeCreated() {
        Assertions.assertDoesNotThrow(() -> new Player());
    }

    @Test
    public void testPlayerObjectHasOpponent() {
        Assertions.assertEquals(player, opponent.getOpponent());
    }

    @Test
    public void testPlayerCanReturnHasTurn() {

        Assertions.assertDoesNotThrow(() -> player.getHasTurn());
    }

    @Test
    public void testPlayerHasTurnAfterCreation() {
        boolean hasTurn = player.getHasTurn();

        assert(hasTurn);
    }

    @Test
    public void testOnlyOnePlayerHasTurnAfterCreation() {
        boolean playerOneHasTurn = player.getHasTurn();
        boolean playerTwoHasTurn = opponent.getHasTurn();

        assert(playerOneHasTurn != playerTwoHasTurn);
    }

    @Test
    public void testPlayerCanSwitchTurns() {
        boolean playerOneHasTurn = player.getHasTurn();

        player.switchTurn();
        boolean playerOneStillHasTurn = player.getHasTurn();

        assert(playerOneHasTurn != playerOneStillHasTurn);
    }

    @Test
    public void testOnlyOnePlayerHasTurnAfterSwitchingTurn() {
        boolean playerOneHasTurn = player.getHasTurn();
        boolean playerTwoHasTurn = opponent.getHasTurn();

        player.switchTurn();
        boolean playerOneStillHasTurn = player.getHasTurn();
        boolean playerTwoStillHasTurn = opponent.getHasTurn();
        
        assert (playerOneStillHasTurn != playerTwoStillHasTurn);
    }

}
