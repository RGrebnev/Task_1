import org.junit.jupiter.api.Test;
import praktikum.Bun;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BunTest {

    @Test
    void testGetPrice() {
        float expectedPrice = 100.1f;

        Bun bun = new Bun("name", expectedPrice);

        assertEquals(expectedPrice, bun.getPrice());
    }

    @Test
    void testGetName() {
        String expectedName = "name";

        Bun bun = new Bun(expectedName, 100.1f);

        assertEquals(expectedName, bun.getName());
    }
}
