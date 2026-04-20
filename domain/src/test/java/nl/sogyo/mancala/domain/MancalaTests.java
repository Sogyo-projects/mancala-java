package nl.sogyo.mancala.domain;

import nl.sogyo.mancala.domain.exceptions.BowlIsEmptyException;
import nl.sogyo.mancala.domain.exceptions.BowlNotOwnedException;
import nl.sogyo.mancala.domain.exceptions.InvalidPitNumberException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Arrays;

public class MancalaTests {

    Mancala game;

    @BeforeEach
    public void initialization() {
        game = new Mancala();
    }

    @ParameterizedTest
    @ValueSource(ints = {-1,10,999})
    public void testInvalidNumberInPlayCallThrowsException(int count) {

        Assertions.assertThrows(InvalidPitNumberException.class, () -> game.play(count));
    }

    @Test
    public void testFacadeProperlyTranslatesPlayCallIfOpponentHasTurn() throws BowlIsEmptyException, BowlNotOwnedException, InvalidPitNumberException {
        int[] expectedState = new int[]{0,5,5,5,5,4,0,0,5,5,5,5,4,0};

        game.play(1);
        game.play(1);

        Assertions.assertArrayEquals(expectedState, game.getBoardState());
    }

    @Test
    public void testCheckWinReturnsFalseIfBoardNotEmpty() {
        boolean checkWin = game.checkGameIsOver();

        assert(!checkWin);
    }

    @ParameterizedTest
    @ValueSource(ints={0,1})
    public void testCheckWinReturnsTrueIfBoardEmpty(int count) {
        int[] scenario = endCheckScenarios[count];

        Arrays.stream(scenario).forEach(n -> {
            try {
                game.play(n);
            } catch (BowlIsEmptyException | InvalidPitNumberException | BowlNotOwnedException e) {
                throw new RuntimeException(e);
            }
        });

        assert(game.checkGameIsOver());
    }
    private final int[][] endCheckScenarios = {{3,6,2,1,5,4,6,4,3,6,5,6,1,6,3,4,5,6,4,6,2,2,6,5,6,4,1,3,4}, {3,6,6,3,2,5,3,1,1,3,6,1,4,5,6,4,1,1,6,2,4,5,1,2,5,1,3,4,4,3,4,4,1,6,1,5,1,6,1,3}};

    @Test
    public void testCleanUpCleansBoard() {
        int[] expectedState = new int[]{0,0,0,0,0,0,24,0,0,0,0,0,0,24};

        game.cleanUp();

        assert(Arrays.equals(expectedState, game.getBoardState()));

    }
    
    @Test
    public void testResetGivesNewBoard() {
        Bowl firstRootbowl = game.rootbowl;
        
        game.reset();
        Bowl finalRootbowl = game.rootbowl;
        
        Assertions.assertNotSame(firstRootbowl, finalRootbowl);
    }

    @Test
    public void testGetActiveAfterNoPlaysPlayerGivesPlayerOne() {
        assert(game.getActivePlayer() == 1);
    }

    @Test
    public void testGetActivePlayerAfterOnePlayGivesPlayerTwo() throws BowlIsEmptyException, BowlNotOwnedException, InvalidPitNumberException {
        game.play(1);

        assert(game.getActivePlayer() == 2);
    }
}
