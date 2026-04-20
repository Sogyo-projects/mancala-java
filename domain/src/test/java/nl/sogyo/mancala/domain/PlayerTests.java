package nl.sogyo.mancala.domain;

import nl.sogyo.mancala.domain.exceptions.BowlIsEmptyException;
import nl.sogyo.mancala.domain.exceptions.BowlNotOwnedException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.Arrays;

public class PlayerTests {
    Player player;
    Player opponent;

    Bowl rootbowl;
    ArrayList<Pit> bowls = new ArrayList<>();

    @BeforeEach
    public void playerInitialization() {
        rootbowl = new Bowl();

        player = rootbowl.getOwner();
        opponent = player.getOpponent();

        bowls.add(rootbowl);

        for (int i = 1; i < 14; i++) {
            bowls.add(rootbowl.getNeighbour(i));
        }
    }

    @Test
    public void testPlayerObjectCanBeCreated() {
        Assertions.assertDoesNotThrow(() -> new Player());
    }

    @Test
    public void testPlayerObjectHasOpponent() {
        Assertions.assertSame(player, opponent.getOpponent());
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
    public void testPlayerHasScoreZeroAfterCreation() {
        int score = player.getScore();

        assert(score == 0);
    }

    @Test
    public void testOpponentHasScoreZeroAfterCreation() {
        int score = player.getOpponent().getScore();

        assert(score == 0);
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

    @Test
    public void testPlayerThatDoesNotHaveTurnCanNotInitiateSwitchTurns() {
        boolean opponentHadTurn = player.getOpponent().getHasTurn();
        boolean playerHadTurn = player.getHasTurn();

        player.getOpponent().switchTurn();

        Assertions.assertAll(
                () -> Assertions.assertEquals(opponentHadTurn, player.getOpponent().getHasTurn()),
                () -> Assertions.assertEquals(playerHadTurn, player.getHasTurn()));
    }

    @ParameterizedTest
    @ValueSource(ints = {0,1,2,3,4,5,6})
    public void testPlayerTurnEndsBasedOnLastStoneLandingInBowl(int count) throws BowlIsEmptyException, BowlNotOwnedException {
        int[][] turnEndScenario = turnEndScenarios(count);
        boolean expectedTurnEnd = (turnEndScenario[1][0] == 1);

        for(int a : turnEndScenario[0]) {
            rootbowl.play(a);
        }

        assert(expectedTurnEnd != player.getHasTurn());
    }

    private int[][] turnEndScenarios(int count) {       // plays turn end scenario based on in which bowl the last stone is supposed to end for 'player'. Returns whether turn should end.
        return switch (count) {
            case 0 -> new int[][]{{2, 0, 12, 1, 8, 4, 8, 2, 7, 8, 5}, {1}};             // array contains move list and turn end int (1 = true and vice versa)
            case 1 -> new int[][]{{2, 0, 12, 1, 8, 4, 8, 2, 7, 8, 3, 8, 5}, {1}};
            case 2 -> new int[][]{{2, 0, 12, 2, 11, 0}, {1}};
            case 3 -> new int[][]{{0, 12, 5, 11, 3, 10, 0}, {1}};
            case 4 -> new int[][]{{0}, {1}};
            case 5 -> new int[][]{{1}, {1}};
            case 6 -> new int[][]{{2}, {0}};
            default -> new int[][]{{}, {}};
        };

    }

    @ParameterizedTest
    @ValueSource(ints = {2,3,4,5})
    public void testPlayerReceivesScoreAfterStonesPassThroughKalaha(int playedBowl) throws BowlIsEmptyException, BowlNotOwnedException {
        int initialScore = player.getScore();

        rootbowl.play(playedBowl);

        int finalScore = player.getScore();
        int finalKalahaAmount = bowls.get(6).getAmount();
        Assertions.assertAll(
                () -> Assertions.assertNotEquals(finalScore, initialScore),
                () -> Assertions.assertEquals(finalScore, finalKalahaAmount));
    }

    @ParameterizedTest
    @ValueSource(ints = {9,10,11,12})
    public void testOpponentReceivesScoreAfterStonesPassThroughKalaha(int playedBowl) throws BowlIsEmptyException, BowlNotOwnedException {
        int initialScore = opponent.getScore();
        player.switchTurn();

        rootbowl.play(playedBowl);

        int finalScore = opponent.getScore();
        int finalKalahaAmount = bowls.get(13).getAmount();
        Assertions.assertAll(
                () -> Assertions.assertNotEquals(finalScore, initialScore),
                () -> Assertions.assertEquals(finalScore, finalKalahaAmount));
    }

    @ParameterizedTest
    @ValueSource(ints = {0,1})
    public void testPlayerAndOpponentHaveCorrectScoresAfterTwoGameEndScenarios(int count) {
        Arrays.stream(endCheckScenarios[count]).forEach(n -> {
            try {
                rootbowl.play(n);
            } catch (BowlIsEmptyException | BowlNotOwnedException e) {
                throw new RuntimeException(e);
            }
        });

        if (rootbowl.checkGameIsOver()) { rootbowl.initiateCleanUp(); }

        int playerEndScore = player.getScore();
        int playerKalahaAmount = bowls.get(6).getAmount();
        int opponentEndScore = opponent.getScore();
        int opponentKalahaAmount = bowls.get(13).getAmount();

        Assertions.assertAll(
                () -> Assertions.assertEquals(playerKalahaAmount, playerEndScore),
                () -> Assertions.assertEquals(opponentKalahaAmount, opponentEndScore),
                () -> Assertions.assertEquals(48, playerEndScore+opponentEndScore));
    }
    private final int[][] endCheckScenarios = {{2,5,8,7,4,10,5,3,9,5,4,5,0,5,2,10,4,5,3,5,1,8,5,4,5,3,7,2,10}, {2,5,12,2,8,11,2,7,0,2,12,0,10,4,12,10,0,7,5,8,3,11,0,8,4,7,2,10,3,9,3,10,0,12,0,11,0,12,7,2}};
}
