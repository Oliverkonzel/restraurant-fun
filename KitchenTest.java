package RefactoringDesignPatterns.Assignment2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KitchenTest {

    @Test
    void testPrepareCreatesMealWithGivenName() {
        Kitchen kitchen = new Kitchen();
        Meal meal = kitchen.prepare("Salad");
        assertNotNull(meal);
        assertEquals("Salad", meal.getName());
    }
}
