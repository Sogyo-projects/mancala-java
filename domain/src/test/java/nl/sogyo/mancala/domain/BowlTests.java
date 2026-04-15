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
    Player owner;

    ArrayList<Pit> bowls = new ArrayList<>();

    @BeforeEach
    public void Initialization() {
        rootbowl = new Bowl();
        kalaha = (Kalaha) rootbowl.getNeighbour(6);
        owner = rootbowl.getOwner();

        bowls.add(rootbowl);

        for (int i = 1; i < 14; i++) {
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
        Assertions.assertEquals(4, rootbowl.getAmount());
    }

    @Test
    public void testRootbowlHasPlayerOwner() {
        Assertions.assertInstanceOf(Player.class, owner);
    }

    @Test
    public void testRootbowlHasNeighbour() {
        Assertions.assertInstanceOf(Bowl.class, rootbowl.getNeighbour(1));
    }

    @ParameterizedTest
    @ValueSource(ints = {0,1,2,3,4})
    public void testRootbowlHasFiveNeighboursOfTypeBowl(int count) {
        Pit currentNeighbour = bowls.get(count+1);

        Assertions.assertInstanceOf(Bowl.class, currentNeighbour);
    }

    @Test
    public void testSixthNeighbourIsAKalaha() {
        Pit currentNeighbour = bowls.get(6);

        Assertions.assertInstanceOf(Kalaha.class, currentNeighbour);
    }

    @ParameterizedTest
    @ValueSource(ints = {1,2,3,4,5,6})
    public void testFirstSixNeighboursOfRootbowlHaveSameOwnerAsRootbowl(int count) {
        Player currentNeighbourOwner;
        Pit currentNeighbour = rootbowl.getNeighbour(count);
        currentNeighbourOwner = currentNeighbour.getOwner();

        Assertions.assertSame(owner,currentNeighbourOwner);
    }

    @ParameterizedTest
    @ValueSource(ints = {7,8,9,10,11,12})
    public void testNeighboursSevenUntilTwelveAreOfTypeBowl(int count) {
        Pit testedNeighbour = bowls.get(count);

        Assertions.assertInstanceOf(Bowl.class, testedNeighbour);
    }

    @Test
    public void testThirteenthNeighbourIsOfTypeKalaha() {
        Pit testedNeighbour = bowls.get(13);

        Assertions.assertInstanceOf(Kalaha.class, testedNeighbour);
    }

    @ParameterizedTest
    @ValueSource(ints = {8,9,10,11,12,13})
    public void testNeighboursNumberSevenUntilThirteenHaveTheSameOwner(int count) {
        Player seventhNeighbourOwner = bowls.get(7).getOwner();

        Pit currentNeighbour = bowls.get(count);
        Player currentNeighbourOwner = currentNeighbour.getOwner();

        Assertions.assertSame(seventhNeighbourOwner,currentNeighbourOwner);
    }

    @ParameterizedTest
    @ValueSource(ints = {7,8,9,10,11,12,13})
    public void testNeighboursNumberSevenUntilThirteenAllHaveADifferentOwnerThanRootbowl(int count) {
        Pit currentNeighbour = bowls.get(count);
        Player currentNeighbourOwner = currentNeighbour.getOwner();

        Assertions.assertNotSame(owner,currentNeighbourOwner);
    }

    @ParameterizedTest
    @ValueSource(ints = {0,1,2,3,4,5,7,8,9,10,11,12})
    public void testBowlsOneUpToSixAndEightUpToThirteenGetAmountEachReturnFourAfterRootbowlCreation(int count) {
        Pit currentNeighbour = bowls.get(count);
        int currentNeighbourAmount = currentNeighbour.getAmount();

        assert(4 == currentNeighbourAmount);
    }

    @ParameterizedTest
    @ValueSource(ints = {0,1,2,3,4,5,7,8,9,10,11,12})
    public void testBowlAmountIsZeroAfterPlaying(int count) throws InvalidPitnumberException {
        if (count > 6) {
            rootbowl.getOwner().switchTurn();
        }
        rootbowl.play(count);
        assert(rootbowl.getNeighbour(count).getAmount() == 0);
    }

    @ParameterizedTest
    @ValueSource(ints = {0,1,2,3,4,5,7,8,9,10,11,12})
    public void testNeighbourReceivedAStoneAfterPlaying(int count) throws InvalidPitnumberException {
        Pit nextBowl = rootbowl.getNeighbour(count + 1);
        int initialAmount = nextBowl.getAmount();
        if (count > 6) { // when other board side is reached, need to switch turns first
            rootbowl.getOwner().switchTurn();
        }

        rootbowl.play(count);

        Assertions.assertEquals((initialAmount + 1), nextBowl.getAmount());
    }

    @Test
    public void testStoneAmountsAfterSpecificPlayOrderDirectlyPlayedAfterCreationOfBowls() throws InvalidPitnumberException {
        int[] expectedResults = {0,0,6,0,7,6,2,5,5,5,4,4,4,0};

        rootbowl.play(0);
        bowls.get(8).getOwner().switchTurn();
        rootbowl.play(1);
        rootbowl.play(3);
        int[] results = getBoardState(rootbowl);

        assert(Arrays.equals(expectedResults, results));
    }

    @Test
    public void testPlayOnEmptyPitDoesNotChangeGameState() throws InvalidPitnumberException {
        int[] expectedBoardState = {4,4,0,5,5,5,1,4,4,4,4,4,4,0};

        rootbowl.play(2);
        boolean hasTurn = owner.getHasTurn();
        rootbowl.play(2);
        boolean stillHasTurn = owner.getHasTurn();

        int[] boardState = getBoardState(rootbowl);

        Assertions.assertAll(
                () -> Assertions.assertArrayEquals(expectedBoardState, boardState),
                () -> Assertions.assertEquals(hasTurn, stillHasTurn));
    }

    @Test
    public void testKalahaOfOpponentIsSkippedDuringPlayersPlay() throws InvalidPitnumberException {
        Kalaha kalahaOpponent = (Kalaha) bowls.get(13);

        rootbowl.play(0);
        rootbowl.play(1);
        rootbowl.play(2);
        rootbowl.play(3);
        rootbowl.play(4);
        rootbowl.play(5);

        Assertions.assertEquals(0, kalahaOpponent.getAmount());
    }

    @Test
    public void testDontInitiateCaptureWhenBowlIsNotOwnedByCurrentPlayer() throws InvalidPitnumberException {
        Bowl eleventhNeighbour = (Bowl) bowls.get(11);

        rootbowl.play(1);
        rootbowl.play(9);
        rootbowl.play(10);

        int bowlAmount = rootbowl.getNeighbour(1).getAmount();
        int bowlExpectedAmount = 1;

        int opposingBowlAmount = eleventhNeighbour.getAmount();
        int opposingBowlExpectedAmount = 6;

        assert(bowlExpectedAmount == bowlAmount);
        assert(opposingBowlExpectedAmount == opposingBowlAmount);
    }

    @Test
    public void testAnOpposingEmptyBowlCanNotBeCaptured() throws InvalidPitnumberException {
        Bowl fifthNeighbour = (Bowl) bowls.get(5);

        rootbowl.play(5);
        rootbowl.play(7);
        rootbowl.play(1);

        assert(kalaha.getAmount() == 1 && fifthNeighbour.getAmount() == 1);
    }

    @Test
    public void testCaptureScenarioOne() { // Bowl and opposing bowl must be empty and kalaha received their stones
        int count = 0;
        Bowl captureInitializerBowl = (Bowl) rootbowl.getNeighbour(count);
        Bowl capturedPit = (Bowl) rootbowl.getNeighbour(12-count);
        int[][] Scenario = captureScenarios(count);
        int expectedAmountKalaha = Scenario[1][0];  //captureScenarios(count);

        Arrays.stream(Scenario[0]).forEach(n -> {
            try {
                rootbowl.play(n);
            } catch (InvalidPitnumberException e) {
                throw new RuntimeException(e);
            }
        });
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
        Arrays.stream(Scenario[0]).forEach(n -> {
            try {
                rootbowl.play(n);
            } catch (InvalidPitnumberException e) {
                throw new RuntimeException(e);
            }
        });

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
        Arrays.stream(Scenario[0]).forEach(n -> {
            try {
                rootbowl.play(n);
            } catch (InvalidPitnumberException e) {
                throw new RuntimeException(e);
            }
        });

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
        Arrays.stream(Scenario[0]).forEach(n -> {
            try {
                rootbowl.play(n);
            } catch (InvalidPitnumberException e) {
                throw new RuntimeException(e);
            }
        });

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
        Arrays.stream(Scenario[0]).forEach(n -> {
            try {
                rootbowl.play(n);
            } catch (InvalidPitnumberException e) {
                throw new RuntimeException(e);
            }
        });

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
        Arrays.stream(Scenario[0]).forEach(n -> {
            try {
                rootbowl.play(n);
            } catch (InvalidPitnumberException e) {
                throw new RuntimeException(e);
            }
        });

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
    public void testGameEndCheckReturnsFalseWhenNoSideIsEmpty(int count) throws InvalidPitnumberException {
        boolean gameIsOver;

        gameIsOver = rootbowl.play(count);

        assert(!gameIsOver);
    }

    @Test
    public void testGameEndCheckReturnsTrueWhenOpponentSideIsEmpty() throws InvalidPitnumberException {
        Arrays.stream(endCheckScenarioOpponent).forEach(n -> {
            try {
                rootbowl.play(n);
            } catch (InvalidPitnumberException e) {
                throw new RuntimeException(e);
            }
        });
        boolean check = rootbowl.play(7);

        assert check;
    }
    private final int[] endCheckScenarioOpponent = {2,5,12,2,8,11,2,7,0,2,12,0,10,4,12,10,0,7,5,8,3,11,0,8,4,7,2,10,3,9,3,10,0,12,0,11,0,12};

    @Test
    public void testPlayerSideIsEmptiedAfterOpponentsSideWasEmpty() throws InvalidPitnumberException {
        Arrays.stream(endCheckScenarioOpponent).forEach(n -> {
            try {
                rootbowl.play(n);
            } catch (InvalidPitnumberException e) {
                throw new RuntimeException(e);
            }
        });
        rootbowl.play(7);

        boolean emptySide = true;

        for (int a = 0; a < 6; a++) {
            if (bowls.get(a).getAmount() != 0) {
                emptySide = false;
                break;
            }
        }

        assert emptySide;
    }

    @Test
    public void testPlayersKalahaReceivedStonesAfterHisSideEmptied() throws InvalidPitnumberException {
        Arrays.stream(endCheckScenarioOpponent).forEach(n -> {
            try {
                rootbowl.play(n);
            } catch (InvalidPitnumberException e) {
                throw new RuntimeException(e);
            }
        });
        int[] boardState = getBoardState(rootbowl);
        int kalahaInitialAmount = boardState[6];
        int toBeSummedAmount =  boardState[0] + boardState[1] + boardState[2] + boardState[3] + boardState[5]; // exclude 4 since it will be captured in the next (last) turn

        rootbowl.play(7);

        int kalahaFinalAmount = bowls.get(6).getAmount();
        Assertions.assertEquals((toBeSummedAmount + kalahaInitialAmount), kalahaFinalAmount);
    }

    @Test
    public void testKalahasTogetherContain48StonesAfterPlayerCleanup() throws InvalidPitnumberException {
        Arrays.stream(endCheckScenarioOpponent).forEach(n -> {
            try {
                rootbowl.play(n);
            } catch (InvalidPitnumberException e) {
                throw new RuntimeException(e);
            }
        });
        rootbowl.play(7);

        int sumKalahas = getBoardState(rootbowl)[6] + getBoardState(rootbowl)[13];
        Assertions.assertEquals(48, sumKalahas);
    }

    @Test
    public void testGameEndCheckReturnsTrueWhenPlayerSideIsEmpty() throws InvalidPitnumberException {
        Arrays.stream(endCheckScenarioPlayer).forEach(n -> {
            try {
                rootbowl.play(n);
            } catch (InvalidPitnumberException e) {
                throw new RuntimeException(e);
            }
        });
        boolean check = rootbowl.play(2);

        assert check;
    }
    private final int[] endCheckScenarioPlayer = {2,5,8,7,4,10,5,3,9,5,4,5,0,5,2,10,4,5,3,5,1,8,5,4,5,3,7};

    @Test
    public void testOpponentSideIsEmptiedAfterPlayersSideWasEmpty() throws InvalidPitnumberException {
        Arrays.stream(endCheckScenarioPlayer).forEach(n -> {
            try {
                rootbowl.play(n);
            } catch (InvalidPitnumberException e) {
                throw new RuntimeException(e);
            }
        });
        rootbowl.play(2);

        boolean emptySide = true;

        for (int a = 7; a < 13; a++) {
            if (bowls.get(a).getAmount() != 0) {
                emptySide = false;
                break;
            }
        }

        assert emptySide;
    }

    @Test
    public void testOpponentsKalahaReceivedStonesAfterHisSideWasEmptied() throws InvalidPitnumberException {
        Arrays.stream(endCheckScenarioPlayer).forEach(n -> {
            try {
                rootbowl.play(n);
            } catch (InvalidPitnumberException e) {
                throw new RuntimeException(e);
            }
        });
        int[] boardState = getBoardState(rootbowl);
        int kalahaInitialAmount = boardState[13];
        int toBeSummedAmount =  boardState[7] + boardState[8] + boardState[10] + boardState[11] + boardState[12]; // exclude 9 since it will be captured in the next (last) turn

        rootbowl.play(2);

        int kalahaFinalAmount = bowls.get(13).getAmount();
        Assertions.assertEquals((toBeSummedAmount + kalahaInitialAmount), kalahaFinalAmount);
    }

    @Test
    public void testKalahasTogetherContain48StonesAfterOpponentCleanup() throws InvalidPitnumberException {
        Arrays.stream(endCheckScenarioPlayer).forEach(n -> {
            try {
                rootbowl.play(n);
            } catch (InvalidPitnumberException e) {
                throw new RuntimeException(e);
            }
        });
        rootbowl.play(2);

        int sumKalahas = getBoardState(rootbowl)[6] + getBoardState(rootbowl)[13];
        Assertions.assertEquals(48, sumKalahas);
    }
    
    @Test
    public void testCanCreateCustomBoard(){
        int[] customBoard = {0,1,2,3,4,5,6,7,8,9,10,11,12,13};
        
        Bowl customBoardEntryBowl = new Bowl(customBoard);

        int[] customBoardLayout = getBoardState(customBoardEntryBowl);
        assert(Arrays.equals(customBoard, customBoardLayout));
    }

    @Test
    public void testInvalidPlayInputThrowsInvalidPitnumberException() {
        Assertions.assertThrows(InvalidPitnumberException.class, () -> rootbowl.play(20));
    }

    // Auxiliary functions
    private int[] getBoardState(Bowl bowl) {
        return new int[]{bowl.getNeighbour(0).getAmount(),
                bowl.getNeighbour(1).getAmount(),
                bowl.getNeighbour(2).getAmount(),
                bowl.getNeighbour(3).getAmount(),
                bowl.getNeighbour(4).getAmount(),
                bowl.getNeighbour(5).getAmount(),
                bowl.getNeighbour(6).getAmount(),
                bowl.getNeighbour(7).getAmount(),
                bowl.getNeighbour(8).getAmount(),
                bowl.getNeighbour(9).getAmount(),
                bowl.getNeighbour(10).getAmount(),
                bowl.getNeighbour(11).getAmount(),
                bowl.getNeighbour(12).getAmount(),
                bowl.getNeighbour(13).getAmount()
        };
    }
}
