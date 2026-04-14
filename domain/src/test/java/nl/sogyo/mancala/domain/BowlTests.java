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
    ArrayList<iPit> bowls = new ArrayList<>();

    @BeforeEach
    public void rootbowlInitialization() {
        rootbowl = new Bowl();
        kalaha = (Kalaha) rootbowl.getNeighbour(6);
        neighbour = (Bowl) rootbowl.getNeighbour(1);
        startAmount = rootbowl.getAmount();
        owner = rootbowl.getOwner();

        bowls.add(rootbowl);

        for (int i = 1; i < 14; i++) {
            neighbours.add(rootbowl.getNeighbour(i));
            bowls.add(rootbowl.getNeighbour(i));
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
        int[][] Scenario = captureScenarios(count);
        int expectedAmountKalaha = Scenario[1][0];  //captureScenarios(count);

        Arrays.stream(Scenario[0]).forEach(n -> ((Bowl) bowls.get(n)).play());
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

        int[][] Scenario = captureScenarios(count);
        int expectedAmountKalaha = Scenario[1][0];
        Arrays.stream(Scenario[0]).forEach(n -> ((Bowl) bowls.get(n)).play());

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

        int[][] Scenario = captureScenarios(count);
        int expectedAmountKalaha = Scenario[1][0];
        Arrays.stream(Scenario[0]).forEach(n -> ((Bowl) bowls.get(n)).play());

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

        int[][] Scenario = captureScenarios(count);
        int expectedAmountKalaha = Scenario[1][0];
        Arrays.stream(Scenario[0]).forEach(n -> ((Bowl) bowls.get(n)).play());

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

        int[][] Scenario = captureScenarios(count);
        int expectedAmountKalaha = Scenario[1][0];
        Arrays.stream(Scenario[0]).forEach(n -> ((Bowl) bowls.get(n)).play());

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

        int[][] Scenario = captureScenarios(count);
        int expectedAmountKalaha = Scenario[1][0];
        Arrays.stream(Scenario[0]).forEach(n -> ((Bowl) bowls.get(n)).play());

        int finalAmountOne = captureInitializerBowl.getAmount();
        int finalAmountTwo = capturedPit.getAmount();
        int finalAmountKalaha = kalaha.getAmount();

        Assertions.assertAll(() -> Assertions.assertEquals(0,finalAmountOne),
                () -> Assertions.assertEquals(0,finalAmountTwo),
                () -> Assertions.assertEquals(expectedAmountKalaha,finalAmountKalaha));
    }

    private int[][] captureScenarios(int count) {       // plays capture scenario for each of the six pits based on input. returns expected kalaha amount
        return switch (count) {
            case 0 -> new int[][]{{2, 0, 12, 1, 8, 4, 8, 2, 7, 8, 5}, {7}};
            case 1 -> new int[][]{{2, 0, 12, 1, 8, 4, 8, 2, 7, 8, 3, 8, 5}, {15}};
            case 2 -> new int[][]{{2, 0, 12, 2, 11, 0}, {6}};
            case 3 -> new int[][]{{0, 12, 5, 11, 3, 10, 0}, {8}};
            case 4 -> new int[][]{{4, 7, 0}, {8}};
            case 5 -> new int[][]{{5, 10, 1}, {7}};
            default -> new int[][]{{}, {}};
        };
    }

    @ParameterizedTest
    @ValueSource(ints = {0,1,2,3,4,5})
    public void testGameEndCheckReturnsFalseWhenNoSideIsEmpty(int count) {
        boolean gameIsOver;

        gameIsOver = ((Bowl) rootbowl.getNeighbour(count)).play();

        assert(!gameIsOver);
    }

    @Test
    public void testGameEndCheckReturnsTrueWhenOpponentSideIsEmpty() {
        Arrays.stream(endCheckScenarioOpponent).forEach(n -> ((Bowl) bowls.get(n)).play());
        boolean check = (((Bowl) bowls.get(7)).play());

        assert check;
    }
    private final int[] endCheckScenarioOpponent = {2,5,12,2,8,11,2,7,0,2,12,0,10,4,12,10,0,7,5,8,3,11,0,8,4,7,2,10,3,9,3,10,0,12,0,11,0,12};

    @Test
    public void testPlayerSideIsEmptiedAfterOpponentsSideWasEmpty() {
        Arrays.stream(endCheckScenarioOpponent).forEach(n -> ((Bowl) bowls.get(n)).play());
        ((Bowl) bowls.get(7)).play();

        boolean emptySide = true;

        for (int a = 0; a < 6; a++) {
            if (bowls.get(a).getAmount() != 0) {
                emptySide = false;
            }
        }

        assert emptySide;
    }

    @Test
    public void testGameEndCheckReturnsTrueWhenPlayerSideIsEmpty() {
        Arrays.stream(endCheckScenarioPlayer).forEach(n -> ((Bowl) bowls.get(n)).play());
        boolean check = (((Bowl) bowls.get(2)).play());

        assert check;
    }
    private final int[] endCheckScenarioPlayer = {2,5,8,7,4,10,5,3,9,5,4,5,0,5,2,10,4,5,3,5,1,8,5,4,5,3,7};

    @Test
    public void testOpponentSideIsEmptiedAfterPlayersSideWasEmpty() {
        Arrays.stream(endCheckScenarioPlayer).forEach(n -> ((Bowl) bowls.get(n)).play());
        ((Bowl) bowls.get(2)).play();

        boolean emptySide = true;

        for (int a = 7; a < 13; a++) {
            if (bowls.get(a).getAmount() != 0) {
                emptySide = false;
            }
        }

        assert emptySide;
    }
}
