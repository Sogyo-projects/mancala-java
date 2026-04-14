package nl.sogyo.mancala.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;

public class PlayerTests {
    Player player;
    Player opponent;

    Bowl rootbowl;
    ArrayList<iPit> neighbours = new ArrayList<>();


    @BeforeEach
    public void playerInitialization() {
        rootbowl = new Bowl();

        player = rootbowl.getOwner();
        opponent = player.getOpponent();

        for (int i = 1; i < 14; i++) {
            neighbours.add(rootbowl.getNeighbour(i));
        }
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
        player.switchTurn();
        boolean playerOneStillHasTurn = player.getHasTurn();
        boolean playerTwoStillHasTurn = opponent.getHasTurn();
        
        assert (playerOneStillHasTurn != playerTwoStillHasTurn);
    }

    @ParameterizedTest
    @ValueSource(ints = {0,1,2,3,4,5,6})
    public void testPlayerTurnEndsBasedOnLastStoneLandingInBowl(int count) {
        boolean expectedTurnEnd = turnEndScenarios(count);

        assert(expectedTurnEnd != player.getHasTurn());
    }

    private boolean turnEndScenarios(int count) {       // plays turn end scenario based on in which bowl the last stone is supposed to end for 'player'. Returns whether turn should end.
        boolean turnShouldEnd = true;

        switch (count) {
            case 0:
                rootbowl.play(2);
                rootbowl.play(0);
                rootbowl.play(12);
                rootbowl.play(1);
                rootbowl.play(8);
                rootbowl.play(4);
                rootbowl.play(8);
                rootbowl.play(2);
                rootbowl.play(7);
                rootbowl.play(8);
                rootbowl.play(5);
                break;
            case 1:
                rootbowl.play(2);
                rootbowl.play(0);
                rootbowl.play(12);
                rootbowl.play(1);
                rootbowl.play(8);
                rootbowl.play(4);
                rootbowl.play(8);
                rootbowl.play(2);
                rootbowl.play(7);
                rootbowl.play(8);
                rootbowl.play(3);
                rootbowl.play(8);
                rootbowl.play(5);
                break;
            case 2:
                rootbowl.play(2);
                rootbowl.play(0);
                rootbowl.play(12);
                rootbowl.play(2);
                rootbowl.play(11);
                rootbowl.play(0);
                break;
            case 3:
                rootbowl.play(0);
                rootbowl.play(12);
                rootbowl.play(5);
                rootbowl.play(11);
                rootbowl.play(3);
                rootbowl.play(10);
                rootbowl.play(0);
                break;
            case 4:
                rootbowl.play(0);
                break;
            case 5:
                rootbowl.play(1);
                break;
            case 6:
                rootbowl.play(2);
                turnShouldEnd = false;
                break;
        }

        return turnShouldEnd;
    }
}
