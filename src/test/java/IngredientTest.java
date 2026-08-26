import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTest {

    @Test
    void testGetPrice() {
        float expectedPrice = 100.1f;

        Ingredient ingredient = new Ingredient(IngredientType.FILLING, "name", expectedPrice);

        assertEquals(expectedPrice, ingredient.getPrice());
    }

    @Test
    void testGetName() {
        String expectedName = "Ингридиент";

        Ingredient ingredient = new Ingredient(IngredientType.FILLING, expectedName, 100.0f);

        assertEquals(expectedName, ingredient.getName());
    }

    @ParameterizedTest
    @EnumSource(IngredientType.class)
    void testGetType(IngredientType type) {
        IngredientType expectedType = type;

        Ingredient ingredient = new Ingredient(expectedType, "name", 100.0f);

        assertEquals(expectedType, ingredient.getType());
    }
}
