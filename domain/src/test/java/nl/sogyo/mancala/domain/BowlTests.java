package nl.sogyo.mancala.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.Arrays;

public class BowlTests {
    Bowl rootbowl;
    Kalaha kalaha;

    int startAmount;
    Player owner;

    Bowl neighbour;
    ArrayList<iPit> neighbours = new ArrayList<>();

    @BeforeEach
    public void rootbowlInitialization() {
        rootbowl = new Bowl();
        kalaha = (Kalaha) rootbowl.getNeighbour(6);
        neighbour = (Bowl) rootbowl.getNeighbour(1);
        startAmount = rootbowl.getAmount();
        owner = rootbowl.getOwner();

        for (int i = 1; i < 14; i++) {
            neighbours.add(rootbowl.getNeighbour(i));
        }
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

    @Test
    public void testRootbowlHasNeighbour() {
        Assertions.assertInstanceOf(iPit.class, neighbour);
    }

    @ParameterizedTest
    @ValueSource(ints = {0,1,2,3,4,5})
    public void testFirstSixNeighboursOfRootbowlHaveSameOwner(int count) {
        Player currentNeighbourOwner;
        iPit currentNeighbour = neighbours.get(count);//rootbowl.getNeighbour(count);
        currentNeighbourOwner = currentNeighbour.getOwner();

        Assertions.assertSame(owner,currentNeighbourOwner);
    }

    @ParameterizedTest
    @ValueSource(ints = {6,7,8,9,10,11,12})
    public void testNeighboursNumberSevenUntilThirteenHaveTheSameOwner(int count) {
        Player seventhNeighbourOwner = neighbours.get(6).getOwner();

        iPit currentNeighbour = neighbours.get(count);
        Player currentNeighbourOwner = currentNeighbour.getOwner();

        Assertions.assertSame(seventhNeighbourOwner,currentNeighbourOwner);
    }

    @ParameterizedTest
    @ValueSource(ints = {6,7,8,9,10,11,12})
    public void testNeighboursNumberSevenUntilThirteenAllHaveADifferentOwnerThanRootbowl(int count) {
        iPit currentNeighbour = neighbours.get(count);
        Player currentNeighbourOwner = currentNeighbour.getOwner();

        Assertions.assertNotSame(owner,currentNeighbourOwner);
    }

    @ParameterizedTest
    @ValueSource(ints = {0,1,2,3,4})
    public void testRootbowlHasFiveNeighboursOfTypeBowl(int count) {
        iPit currentNeighbour = neighbours.get(count);

        Assertions.assertInstanceOf(Bowl.class, currentNeighbour);
    }

    @ParameterizedTest
    @ValueSource(ints = {0,1,2,3,4,6,7,8,9,10,11})
    public void testRootbowlNeighboursOneUpToSixAndSevenUpToThirteenGetAmountEachReturnFourAfterRootbowlCreation(int count) {
        int currentNeighbourAmount;
        iPit currentNeighbour = neighbours.get(count);
        currentNeighbourAmount = currentNeighbour.getAmount();

        assert(4 == currentNeighbourAmount);
    }

    @Test
    public void testSixthNeighbourIsAKalaha() {
        iPit currentNeighbour = neighbours.get(5);

        Assertions.assertInstanceOf(Kalaha.class, currentNeighbour);
    }

    @ParameterizedTest
    @ValueSource(ints = {0,1,2,3,4,5,7,8,9,10,11,12})
    public void testBowlAmountIsZeroAfterPlaying(int count) {
        Bowl currentBowl;

        if (count == 0) {
            currentBowl = rootbowl;
        } else {
            currentBowl = (Bowl) neighbours.get(count - 1);
        }

        if (count > 6) {
            rootbowl.getOwner().switchTurn();
        }
        currentBowl.play();
        assert(currentBowl.getAmount() == 0);
    }

    @ParameterizedTest
    @ValueSource(ints = {0,1,2,3,4,5,7,8,9,10,11,12})
    public void testNeighbourReceivedAStoneAfterPlaying(int count) {
        Bowl currentBowl;
        iPit nextBowl;
        int initialAmount;

        if (count == 0) {
            currentBowl = rootbowl;
        } else {
            currentBowl = (Bowl) neighbours.get(count - 1);
        }
        nextBowl = currentBowl.getNeighbour(1);
        initialAmount = nextBowl.getAmount();

        if (count > 6) {
            rootbowl.getOwner().switchTurn();
        }
        currentBowl.play();

        Assertions.assertEquals((initialAmount + 1), nextBowl.getAmount());
    }

    @Test
    public void testStoneAmountsAfterSpecificPlayOrderDirectlyPlayedAfterCreationOfBowls() {

        rootbowl.play();
        neighbours.get(7).getOwner().switchTurn();
        neighbour.play();
        Bowl thirdNeighbour = (Bowl) neighbours.get(2);
        thirdNeighbour.play();

        int[] expectedResults = {0,0,6,0,7,6,2,5,5,5,4,4,4,0};
        int[] results = {rootbowl.getAmount(),
                neighbours.get(0).getAmount(),
                neighbours.get(1).getAmount(),
                neighbours.get(2).getAmount(),
                neighbours.get(3).getAmount(),
                neighbours.get(4).getAmount(),
                neighbours.get(5).getAmount(),
                neighbours.get(6).getAmount(),
                neighbours.get(7).getAmount(),
                neighbours.get(8).getAmount(),
                neighbours.get(9).getAmount(),
                neighbours.get(10).getAmount(),
                neighbours.get(11).getAmount(),
                neighbours.get(12).getAmount()
        };

        assert(Arrays.equals(expectedResults, results));
    }

    @Test
    public void testKalahaOfOpponentIsSkippedDuringPlayersPlay() {
        Kalaha kalahaOpponent = (Kalaha) neighbours.get(12);

        Bowl secondNeighbour = (Bowl) neighbours.get(1);
        Bowl thirdNeighbour = (Bowl) neighbours.get(2);
        Bowl fourthNeighbour = (Bowl) neighbours.get(3);
        Bowl fifthNeighbour = (Bowl) neighbours.get(4);

        rootbowl.play();
        neighbour.play();
        secondNeighbour.play();
        thirdNeighbour.play();
        fourthNeighbour.play();
        fifthNeighbour.play();

        Assertions.assertEquals(0, kalahaOpponent.getAmount());
    }

    @Test
    public void testDontInitiateCaptureWhenBowlIsNotOwnedByCurrentPlayer() {
        Bowl ninthNeighbour = (Bowl) neighbours.get(8);
        Bowl tenthNeighbour = (Bowl) neighbours.get(9);
        Bowl eleventhNeighbour = (Bowl) neighbours.get(10);

        neighbour.play();
        ninthNeighbour.play();
        tenthNeighbour.play();

        int bowlAmount = neighbour.getAmount();
        int bowlExpectedAmount = 1;

        int opposingBowlAmount = eleventhNeighbour.getAmount();
        int opposingBowlExpectedAmount = 6;

        assert(bowlExpectedAmount == bowlAmount);
        assert(opposingBowlExpectedAmount == opposingBowlAmount);
    }

    @Test
    public void testAnOpposingEmptyBowlCanNotBeCaptured() {
        Bowl fifthNeighbour = (Bowl) neighbours.get(4);
        Bowl seventhNeighbour = (Bowl) neighbours.get(6);

        fifthNeighbour.play();
        seventhNeighbour.play();
        neighbour.play();

        assert(kalaha.getAmount() == 1 && fifthNeighbour.getAmount() == 1);
    }

    @Test
    public void testCaptureScenarioOne() { // Bowl and opposing bowl must be empty and kalaha received their stones
        int count = 0;

        Bowl captureInitializerBowl = (Bowl) rootbowl.getNeighbour(count);
        Bowl capturedPit = (Bowl) rootbowl.getNeighbour(12-count);

        int expectedAmountKalaha = captureScenarios(count);

        int finalAmountOne = captureInitializerBowl.getAmount();
        int finalAmountTwo = capturedPit.getAmount();
        int finalAmountKalaha = kalaha.getAmount();

        Assertions.assertAll(() -> Assertions.assertEquals(0,finalAmountOne),
                () -> Assertions.assertEquals(0,finalAmountTwo),
                () -> Assertions.assertEquals(expectedAmountKalaha,finalAmountKalaha));
    }

    @Test
    public void testCaptureScenarioTwo() { // Bowl and opposing bowl must be empty and kalaha received their stones
        int count = 1;

        Bowl captureInitializerBowl = (Bowl) rootbowl.getNeighbour(count);
        Bowl capturedPit = (Bowl) rootbowl.getNeighbour(12-count);

        int expectedAmountKalaha = captureScenarios(count);

        int finalAmountOne = captureInitializerBowl.getAmount();
        int finalAmountTwo = capturedPit.getAmount();
        int finalAmountKalaha = kalaha.getAmount();

        Assertions.assertAll(() -> Assertions.assertEquals(0,finalAmountOne),
                () -> Assertions.assertEquals(0,finalAmountTwo),
                () -> Assertions.assertEquals(expectedAmountKalaha,finalAmountKalaha));
    }

    @Test
    public void testCaptureScenarioThree() { // Bowl and opposing bowl must be empty and kalaha received their stones
        int count = 2;

        Bowl captureInitializerBowl = (Bowl) rootbowl.getNeighbour(count);
        Bowl capturedPit = (Bowl) rootbowl.getNeighbour(12-count);

        int expectedAmountKalaha = captureScenarios(count);

        int finalAmountOne = captureInitializerBowl.getAmount();
        int finalAmountTwo = capturedPit.getAmount();
        int finalAmountKalaha = kalaha.getAmount();

        Assertions.assertAll(() -> Assertions.assertEquals(0,finalAmountOne),
                () -> Assertions.assertEquals(0,finalAmountTwo),
                () -> Assertions.assertEquals(expectedAmountKalaha,finalAmountKalaha));
    }

    @Test
    public void testCaptureScenarioFour() { // Bowl and opposing bowl must be empty and kalaha received their stones
        int count = 3;

        Bowl captureInitializerBowl = (Bowl) rootbowl.getNeighbour(count);
        Bowl capturedPit = (Bowl) rootbowl.getNeighbour(12-count);

        int expectedAmountKalaha = captureScenarios(count);

        int finalAmountOne = captureInitializerBowl.getAmount();
        int finalAmountTwo = capturedPit.getAmount();
        int finalAmountKalaha = kalaha.getAmount();

        Assertions.assertAll(() -> Assertions.assertEquals(0,finalAmountOne),
                () -> Assertions.assertEquals(0,finalAmountTwo),
                () -> Assertions.assertEquals(expectedAmountKalaha,finalAmountKalaha));
    }

    @Test
    public void testCaptureScenarioFive() { // Bowl and opposing bowl must be empty and kalaha received their stones
        int count = 4;

        Bowl captureInitializerBowl = (Bowl) rootbowl.getNeighbour(count);
        Bowl capturedPit = (Bowl) rootbowl.getNeighbour(12-count);

        int expectedAmountKalaha = captureScenarios(count);

        int finalAmountOne = captureInitializerBowl.getAmount();
        int finalAmountTwo = capturedPit.getAmount();
        int finalAmountKalaha = kalaha.getAmount();

        Assertions.assertAll(() -> Assertions.assertEquals(0,finalAmountOne),
                () -> Assertions.assertEquals(0,finalAmountTwo),
                () -> Assertions.assertEquals(expectedAmountKalaha,finalAmountKalaha));
    }

    @Test
    public void testCaptureScenarioSix() { // Bowl and opposing bowl must be empty and kalaha received their stones
        int count = 5;

        Bowl captureInitializerBowl = (Bowl) rootbowl.getNeighbour(count);
        Bowl capturedPit = (Bowl) rootbowl.getNeighbour(12-count);

        int expectedAmountKalaha = captureScenarios(count);

        int finalAmountOne = captureInitializerBowl.getAmount();
        int finalAmountTwo = capturedPit.getAmount();
        int finalAmountKalaha = kalaha.getAmount();

        Assertions.assertAll(() -> Assertions.assertEquals(0,finalAmountOne),
                () -> Assertions.assertEquals(0,finalAmountTwo),
                () -> Assertions.assertEquals(expectedAmountKalaha,finalAmountKalaha));
    }

    private int captureScenarios(int count) {       // plays capture scenario for each of the six pits based on input. returns expected kalaha amount
        int kalahaAmount = 99;

        switch(count) {
            case 0:
                ((Bowl) neighbours.get(1)).play();
                rootbowl.play();
                ((Bowl) neighbours.get(11)).play();
                neighbour.play();
                ((Bowl) neighbours.get(7)).play();
                ((Bowl) neighbours.get(3)).play();
                ((Bowl) neighbours.get(7)).play();
                ((Bowl) neighbours.get(1)).play();
                ((Bowl) neighbours.get(6)).play();
                ((Bowl) neighbours.get(7)).play();
                ((Bowl) neighbours.get(4)).play();
                kalahaAmount = 7;
                break;
            case 1:
                ((Bowl) neighbours.get(1)).play();
                rootbowl.play();
                ((Bowl) neighbours.get(11)).play();
                neighbour.play();
                ((Bowl) neighbours.get(7)).play();
                ((Bowl) neighbours.get(3)).play();
                ((Bowl) neighbours.get(7)).play();
                ((Bowl) neighbours.get(1)).play();
                ((Bowl) neighbours.get(6)).play();
                ((Bowl) neighbours.get(7)).play();
                ((Bowl) neighbours.get(2)).play();
                ((Bowl) neighbours.get(7)).play();
                ((Bowl) neighbours.get(4)).play();
                kalahaAmount = 15;
                break;
            case 2:
                ((Bowl) neighbours.get(1)).play();
                rootbowl.play();
                ((Bowl) neighbours.get(11)).play();
                ((Bowl) neighbours.get(1)).play();
                ((Bowl) neighbours.get(10)).play();
                rootbowl.play();
                kalahaAmount = 6;
                break;
            case 3:
                rootbowl.play();
                ((Bowl) neighbours.get(11)).play();
                ((Bowl) neighbours.get(4)).play();
                ((Bowl) neighbours.get(10)).play();
                ((Bowl) neighbours.get(2)).play();
                ((Bowl) neighbours.get(9)).play();
                rootbowl.play();
                kalahaAmount = 8;
                break;
            case 4:
                ((Bowl) neighbours.get(3)).play();
                ((Bowl) neighbours.get(6)).play();
                rootbowl.play();
                kalahaAmount = 8;
                break;
            case 5:
                ((Bowl) neighbours.get(4)).play();
                ((Bowl) neighbours.get(9)).play();
                ((Bowl) neighbours.get(0)).play();
                kalahaAmount = 7;
                break;
        }

        return kalahaAmount;
    }
}
