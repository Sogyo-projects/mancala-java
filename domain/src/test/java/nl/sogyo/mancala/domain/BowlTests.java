package nl.sogyo.mancala.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class BowlTests {
    Bowl bowl;
    iPit neighbour;

    @BeforeEach
    public void bowlInitialization() {
        bowl = new Bowl();
        neighbour = bowl.getNeighbour();
    }

    @Test
    public void testBowlCanBeCreated() {
        Assertions.assertDoesNotThrow(() -> new Bowl());
    }

    @Test
    public void testCreatedBowlIsOfClassBowl() {
        Assertions.assertInstanceOf(Bowl.class, bowl);
    }

    @Test
    public void testBowlCanReturnAmount() {
        Assertions.assertDoesNotThrow(() -> bowl.getAmount());
    }

    @Test
    public void testBowlAmountReturnsFourAfterCreation() {
        int amount = bowl.getAmount();

        Assertions.assertEquals(4,amount);
    }

    @ParameterizedTest
    @ValueSource(ints = {1,2,3,4,5})
    public void testBowlHasFiveNeighbours(int count) {
        iPit currentNeighbour = bowl.getNeighbour();

        for (int i = 0; i < count; i++) {
            currentNeighbour = currentNeighbour.getNeighbour();
        }

        Assertions.assertInstanceOf(iPit.class, currentNeighbour);
    }
}
