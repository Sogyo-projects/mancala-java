package nl.sogyo.mancala.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class BowlTests {
    Bowl rootbowl;
    iPit neighbour;
    iPit currentNeighbour;
    int amount;

    @BeforeEach
    public void rootbowlInitialization() {
        rootbowl = new Bowl();
        neighbour = rootbowl.getNeighbour(1);
        amount = rootbowl.getAmount();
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
        Assertions.assertEquals(4,amount);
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
}
