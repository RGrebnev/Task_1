import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BurgerParameterizedTest {
    Burger burger;

    @Mock
    Bun bunMock;

    @Mock
    Ingredient ingredientMock;

    @BeforeEach
    void setUp(){
        burger = new Burger();
    }

    @ParameterizedTest
    @CsvSource({
            "10.0, 10.0, 30.0",
            "0.0, 50.0, 50.0",
            "50.0,  0.0, 100.0",
            "1.11, 100.11, 102.33"
    })
    void testGetPrice(float bunPrice, float ingredientPrice, float expectedPrice) {
        when(bunMock.getPrice()).thenReturn(bunPrice);
        when(ingredientMock.getPrice()).thenReturn(ingredientPrice);
        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock);

        float actualPrice = burger.getPrice();

        assertEquals(expectedPrice, actualPrice, 0.001f);
    }

    @ParameterizedTest
    @CsvSource({
            "булочка с кунжутом, 2.2, майонез, SAUCE, 3.4",
            "обычная булка, 0.1, котлета, FILLING, 18.2"
    })
    void testGetReceiptWithOneIngredient(String bunName,
                                         float bunPrice,
                                         String ingredientName,
                                         IngredientType ingredientType,
                                         float ingredientPrice) {
        when(bunMock.getName()).thenReturn(bunName);
        when(bunMock.getPrice()).thenReturn(bunPrice);
        when(ingredientMock.getPrice()).thenReturn(ingredientPrice);
        when(ingredientMock.getType()).thenReturn(ingredientType);
        when(ingredientMock.getName()).thenReturn(ingredientName);
        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock);

        String receipt = burger.getReceipt();
        int countOfBuns = itemsCount(receipt, bunName);

        assertTrue(receipt.contains("(==== " + bunName + " ====)"));
        assertEquals(2, countOfBuns);
        assertTrue(receipt.contains(ingredientName));
        assertTrue(receipt.contains(String.format("Price: %f", burger.getPrice())));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 3, 10})
    void testGetReceipt_withDifferentCountOfIngredients(
            int ingredientCount) {
        String ingrName = "Ингридиент номер ";
        String bunName = "Булочка";
        when(bunMock.getName()).thenReturn(bunName);
        burger.setBuns(bunMock);
        for (int i = 0; i < ingredientCount; i++) {
            Ingredient ingrMock = mock(Ingredient.class);
            when(ingrMock.getName()).thenReturn(ingrName + (i + 1));
            IngredientType ingredientType = i%2 == 0 ? IngredientType.FILLING : IngredientType.SAUCE;
            when(ingrMock.getType()).thenReturn(ingredientType);
            burger.addIngredient(ingrMock);
        }

        String receipt = burger.getReceipt();
        int actualIngredientCount = itemsCount(receipt, ingrName);
        int countOfBuns = itemsCount(receipt, bunName);

        assertEquals(ingredientCount, actualIngredientCount);
        assertEquals(2, countOfBuns);
    }

    static int itemsCount(String text, String substring) {
        int count = 0;
        int index = 0;

        while ((index = text.indexOf(substring, index)) != -1) {
            count++;
            index += substring.length();
        }

        return count;
    }
}
