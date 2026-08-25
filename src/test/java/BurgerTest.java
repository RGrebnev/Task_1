import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class BurgerTest {

    Burger burger;

    @Mock
    Bun bunMock;

    @Mock
    Ingredient ingredientSauceMock;

    @Mock
    Ingredient ingredientFillingMock;

    @BeforeEach
    void setUp(){
        burger = new Burger();
    }

    @Test
    void testSetBuns() {
        burger.setBuns(bunMock);
        assertSame(bunMock, burger.bun);
    }

    @Test
    void testAddIngredient() {
        burger.addIngredient(ingredientSauceMock);
        assertEquals(1, burger.ingredients.size());
        assertSame(ingredientSauceMock, burger.ingredients.get(0));
    }

    @Test
    void testRemoveIngredient() {
        burger.addIngredient(ingredientSauceMock);
        burger.removeIngredient(0);
        assertTrue(burger.ingredients.isEmpty());
    }

    @Test
    void testRemoveIngredient_indexOutOfBounds() {
        assertThrows(IndexOutOfBoundsException.class, () -> {
                    burger.removeIngredient(0);
                }
        );
    }

    @Test
    void testMoveIngredient() {
        burger.addIngredient(ingredientSauceMock);
        burger.addIngredient(ingredientFillingMock);
        burger.moveIngredient(0, 1);
        assertSame(ingredientFillingMock, burger.ingredients.get(0));
        assertSame(ingredientSauceMock, burger.ingredients.get(1));
    }

    @Test
    void testMoveIngredient_indexOutOfBounds() {
        burger.addIngredient(ingredientSauceMock);
        burger.addIngredient(ingredientFillingMock);
        assertThrows(IndexOutOfBoundsException.class, () -> {
            burger.moveIngredient(2, 1);
            }
        );
    }

}
