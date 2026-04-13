package nl.sogyo.mancala.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Arrays;
import java.util.List;

public class BowlTests {
    Bowl rootbowl;
    Bowl neighbour;
    iPit currentNeighbour;
    int startAmount;
    Player owner;

    @BeforeEach
    public void rootbowlInitialization() {
        rootbowl = new Bowl();
        startAmount = rootbowl.getAmount();
        owner = rootbowl.getOwner();
        neighbour = (Bowl) rootbowl.getNeighbour(1);
    }

    @Test
    public void testBowlCanBeCreated() {
        Assertions.assertDoesNotThrow(() -> new Bowl());
    }

    @Test
    public void testRootbowlIsOfClassBowl() {
        Assertions.assertInstanceOf(Bowl.class, rootbowl);
    }

    @Test
    public void testRootbowlCanReturnAmount() {
        Assertions.assertDoesNotThrow(() -> rootbowl.getAmount());
    }

    @Test
    public void testRootbowlAmountReturnsFourAfterCreation() {
        Assertions.assertEquals(4, startAmount);
    }

    @Test
    public void testRootbowlHasPlayerOwner() {
        Assertions.assertInstanceOf(Player.class, owner);
    }

    @ParameterizedTest
    @ValueSource(ints = {1,2,3,4,5,6})
    public void testFirstSixNeighboursOfRootbowlHaveSameOwner(int count) {
        Player currentNeighbourOwner;
        currentNeighbour = rootbowl.getNeighbour(count);
        currentNeighbourOwner = currentNeighbour.getOwner();

        Assertions.assertEquals(owner,currentNeighbourOwner);
    }

    @ParameterizedTest
    @ValueSource(ints = {7,8,9,10,11,12,13})
    public void testNeighboursNumberSevenUntilThirteenHaveTheSameOwner(int count) {
        Player seventhNeighbourOwner = rootbowl.getNeighbour(7).getOwner();
        Player currentNeighbourOwner;
        currentNeighbour = rootbowl.getNeighbour(count);
        currentNeighbourOwner = currentNeighbour.getOwner();

        Assertions.assertEquals(seventhNeighbourOwner,currentNeighbourOwner);
    }

    @ParameterizedTest
    @ValueSource(ints = {7,8,9,10,11,12,13})
    public void testNeighboursNumberSevenUntilThirteenAllHaveADifferentOwnerThanRootbowl(int count) {
        Player currentNeighbourOwner;
        currentNeighbour = rootbowl.getNeighbour(count);
        currentNeighbourOwner = currentNeighbour.getOwner();

        Assertions.assertNotSame(owner,currentNeighbourOwner);
    }

    @ParameterizedTest
    @ValueSource(ints = {1,2,3,4,5})
    public void testRootbowlHasFiveNeighboursOfTypeBowl(int count) {
        currentNeighbour = rootbowl.getNeighbour(count);

        Assertions.assertInstanceOf(Bowl.class, currentNeighbour);
    }

    @ParameterizedTest
    @ValueSource(ints = {1,2,3,4,5})
    public void testRootbowlNeighboursGetAmountEachReturnFourAfterRootbowlCreation(int count) {
        int currentNeighbourAmount;
        currentNeighbour = rootbowl.getNeighbour(count);
        currentNeighbourAmount = currentNeighbour.getAmount();

        assert(4 == currentNeighbourAmount);
    }

    @Test
    public void testSixthNeighbourIsAKalaha() {
        currentNeighbour = rootbowl.getNeighbour(6);

        Assertions.assertInstanceOf(Kalaha.class, currentNeighbour);
    }

    @Test
    public void testBowlAmountIsZeroAfterPlaying() {
        rootbowl.play();

        assert(rootbowl.getAmount() == 0);
    }

    @Test
    public void testNeighbourReceivedAStoneAfterPlaying() {
        int initialAmount = neighbour.getAmount();

        rootbowl.play();

        int finalAmount = neighbour.getAmount();

        Assertions.assertEquals((initialAmount+1),finalAmount);
    }

    @ParameterizedTest
    @ValueSource(ints = {1,2,3,4})
    public void testFirstFourNeighboursAllReceivedAStoneAfterPlayingFourStones(int count) {
        currentNeighbour = rootbowl.getNeighbour(count);
        int initialAmount = currentNeighbour.getAmount();

        rootbowl.play();

        int finalAmount = currentNeighbour.getAmount();

        Assertions.assertEquals((initialAmount+1),finalAmount);
    }

    @Test
    public void testStoneAmountsAfterSpecificPlayOrderDirectlyPlayedAfterCreationOfBowls() {

        rootbowl.play();
        neighbour.play();
        Bowl thirdNeighbour = (Bowl) rootbowl.getNeighbour(3);
        thirdNeighbour.play();

        int[] expectedResults = {0,0,6,0,7,6,2,5,5,5,4,4,4,0};
        int[] results = {rootbowl.getAmount(),
                rootbowl.getNeighbour(1).getAmount(),
                rootbowl.getNeighbour(2).getAmount(),
                rootbowl.getNeighbour(3).getAmount(),
                rootbowl.getNeighbour(4).getAmount(),
                rootbowl.getNeighbour(5).getAmount(),
                rootbowl.getNeighbour(6).getAmount(),
                rootbowl.getNeighbour(7).getAmount(),
                rootbowl.getNeighbour(8).getAmount(),
                rootbowl.getNeighbour(9).getAmount(),
                rootbowl.getNeighbour(10).getAmount(),
                rootbowl.getNeighbour(11).getAmount(),
                rootbowl.getNeighbour(12).getAmount(),
                rootbowl.getNeighbour(13).getAmount(),
        };

        assert(Arrays.equals(expectedResults, results));
    }

    @Test
    public void testKalahaOfOpponentIsSkippedDuringPlayersPlay() {

        Bowl secondNeighbour = (Bowl) rootbowl.getNeighbour(2);
        Bowl thirdNeighbour = (Bowl) rootbowl.getNeighbour(3);
        Bowl fourthNeighbour = (Bowl) rootbowl.getNeighbour(4);
        Bowl fifthNeighbour = (Bowl) rootbowl.getNeighbour(5);

        rootbowl.play();
        neighbour.play();
        secondNeighbour.play();
        thirdNeighbour.play();
        fourthNeighbour.play();
        fifthNeighbour.play();

        int[] expectedResults = {1,0,0,0,0,0,5,8,8,7,7,6,6,0};
        int[] results = {rootbowl.getAmount(),
                neighbour.getAmount(),
                secondNeighbour.getAmount(),
                thirdNeighbour.getAmount(),
                fourthNeighbour.getAmount(),
                fifthNeighbour.getAmount(),
                rootbowl.getNeighbour(6).getAmount(),
                rootbowl.getNeighbour(7).getAmount(),
                rootbowl.getNeighbour(8).getAmount(),
                rootbowl.getNeighbour(9).getAmount(),
                rootbowl.getNeighbour(10).getAmount(),
                rootbowl.getNeighbour(11).getAmount(),
                rootbowl.getNeighbour(12).getAmount(),
                rootbowl.getNeighbour(13).getAmount(),
        };

        assert(Arrays.equals(expectedResults, results));
    }
}
