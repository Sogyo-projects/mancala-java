package nl.sogyo.mancala.domain;

import nl.sogyo.mancala.domain.exceptions.BowlIsEmptyException;
import nl.sogyo.mancala.domain.exceptions.BowlNotOwnedException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class KalahaTests {
    Bowl rootbowl;
    Kalaha kalaha;
    int amount;
    Player owner;
    Bowl neighbour;
    Pit currentNeighbour;

    @BeforeEach
    public void initialization() {
        rootbowl = new Bowl();
        kalaha = (Kalaha) rootbowl.getNeighbour(6);
        amount = kalaha.getAmount();
        owner = kalaha.getOwner();
        neighbour = (Bowl) kalaha.getNeighbour(1);
    }

    @Test
    public void testKalahaCanBeCreated() {
        Assertions.assertDoesNotThrow(() -> new Kalaha(rootbowl, owner));
    }

    @Test
    public void testCreatedKalahalIsOfClassKahala() {
        Assertions.assertInstanceOf(Kalaha.class, kalaha);
    }

    @Test
    public void testKalahaCanReturnAmount() {
        Assertions.assertDoesNotThrow(() -> kalaha.getAmount());
    }

    @Test
    public void testKalahaAmountReturnsZeroAfterCreation() {
        Assertions.assertEquals(0,amount);
    }

    @ParameterizedTest
    @ValueSource (ints = {1,2,3,4,5,6})
    public void testKalahaHasSixNeighboursOfTypeBowl(int count) {
        currentNeighbour = kalaha.getNeighbour(count);

        Assertions.assertInstanceOf(Bowl.class, currentNeighbour);
    }

    @Test
    public void testSeventhNeighbourIsAKalaha() {
        currentNeighbour = kalaha.getNeighbour(7);

        Assertions.assertInstanceOf(Kalaha.class, currentNeighbour);
    }

    @Test
    public void testSeventhNeighboursNeighbourIsRootbowl() {
        currentNeighbour = kalaha.getNeighbour(8);

        Assertions.assertSame(rootbowl, currentNeighbour);
    }

    @Test
    public void testKalahaReceivesStonesAfterCapture() throws BowlIsEmptyException, BowlNotOwnedException {

        rootbowl.play(4);
        rootbowl.play(7);
        rootbowl.play(0);

        assert(kalaha.getAmount() == 8);
    }
}
